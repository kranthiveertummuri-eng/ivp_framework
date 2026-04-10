package web.promethium.PII_Protection.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;


@Listeners(utils.TestListener.class)
public class ELEM_156043_VerifyMultipleUsersPiiAccessForSameBUCP extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private PatientComponentModel patientModel, patientModelProtected, updatedPatientModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156313_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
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


    @TmsLinks({@TmsLink("ELEM-156043")})
    @Test(groups = {"ELEM-156043", "Promethium_Smoke", "Promethium_Formal", "English", "SmokeV8", "V8", "Promethium"},
            description = "Security | PII Protection | Verify multiple users PII access for the same BU.")
    public void ELEM_156043_CP_Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        caseModel.setCaseId(TestContext.getCaseId());

        //Add Patient Details with Non PII Protected User and verify
        add(new FillPatientComponentFeature(patientModel)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientModel)).trigger();



        //Edit Patient details and verify Non PII Protected User is able to edit it
        add(new EditPatientComponentFeature(PatientComponentModel.builder().firstName("Wilson").build())).trigger();
        add(new VerifyPatientAllFieldsFeature(PatientComponentModel.builder().firstName("Wilson").build())).trigger();

        //Login with PII Protected User
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).trigger();
        add(new VerifyPatientAllFieldsFeature(patientModelProtected)).trigger();

        //Login with Non PII US CP READ ONLY USER and Verify data should be visible
        add(new LoginAndSwitchApp_Impl(AppUser.US_CP_READ_ONLY_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).trigger();
        add(new VerifyPatientAllFieldsFeature(updatedPatientModel)).trigger();
    }
}
