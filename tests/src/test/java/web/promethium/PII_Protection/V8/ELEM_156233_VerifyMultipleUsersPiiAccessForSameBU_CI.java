package web.promethium.PII_Protection.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_156233_VerifyMultipleUsersPiiAccessForSameBU_CI extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private PatientComponentModel patientModel, patientModelProtected, updatedPatientModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156233_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        patientModel = PatientComponentModel.builder()
                .initials("Mr")
                .firstName("John")
                .middleName("W")
                .lastName("Stanley")
                .streetAddress("Str Address")
                .city("City Name")
                .county("Patient County")
                .stateOrProvince("Alabama")
                .country(CountrySnowflake.US)
                .postalCode("110011")
                .phoneNumber("1122334455")
                .emailAddress("test@email.com")
                .dateOfBirth(DateHelper.getPastYearDateFormatDMY(20))
                .build();

        patientModelProtected = PatientComponentModel.builder()
                .initials("PROTECTED")
                .firstName("PROTECTED")
                .middleName("PROTECTED")
                .lastName("PROTECTED")
                .streetAddress("PROTECTED")
                .city("PROTECTED")
                .county("PROTECTED")
                .stateOrProvince("PROTECTED")
                .countryString("PROTECTED")
                .postalCode("PROTECTED")
                .phoneNumber("PROTECTED")
                .emailAddress("PROTECTED")
                .build();

        updatedPatientModel = patientModel.withFirstName("Wilson");
    }


    @TmsLinks({@TmsLink("ELEM-156233")})
    @Test(groups = {"ELEM-156233", "Promethium_Smoke", "Promethium_Formal", "English", "V8"},
            description = "Security | PII Protection (CI App) | Verify multiple users PII access for the same BU.")
    public void ELEM_156233_CI_Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        //Add Patient Details with Non PII Protected User and verify
        add(new FillPatientComponentFeature(patientModel)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientModel)).trigger();

        //Edit Patient details and verify Non PII Protected User is able to edit it
        add(new EditPatientComponentFeature(PatientComponentModel.builder().firstName("Wilson").build())).trigger();
        add(new VerifyPatientAllFieldsFeature(PatientComponentModel.builder().firstName("Wilson").build())).trigger();

        //Login with PII Protected User
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyPatientAllFieldsFeature(patientModelProtected)).trigger();

        //Login with Non PII Protected User - US Global Intake Read Only User
        add(new LoginAndSwitchApp_Impl(AppUser.GLOBAL_INTAKE_READ_ONLY_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyPatientAllFieldsFeature(updatedPatientModel)).trigger();
    }
}
