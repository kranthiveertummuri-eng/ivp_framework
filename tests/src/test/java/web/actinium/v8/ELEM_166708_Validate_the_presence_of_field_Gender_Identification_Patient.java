package web.actinium.v8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.patient.VerifyGenderIdentificationValue_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.GenderIdentificationOnNewPatientPage_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Listeners(utils.TestListener.class)
public class ELEM_166708_Validate_the_presence_of_field_Gender_Identification_Patient extends NoLoginWebTest {
    List<String> genderIdentificationPickListValues =
            Stream.of(GenderIdentificationPicklist.values()).map(e->e.getValue()).collect(Collectors.toList());
    String genderIdentificationPickListValue = GenderIdentificationPicklist.VALUE_6.getValue();
    String PROTECTED = UIStrings.PROTECTED;
    private IntakeComponentModel intakeModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166708_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-166708")})
    @Test(description = " V8 | CI | Verify the presence of field Gender Identification ",
            groups = {"Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_166708_Validate_the_presence_of_field_Gender_Identification_Patient() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new GenderIdentificationOnNewPatientPage_Impl(genderIdentificationPickListValues)).trigger();
        add(new VerifyGenderIdentificationValue_Impl(UIStrings.CLICK_TO_VIEW,genderIdentificationPickListValue)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyGenderIdentificationValue_Impl(PROTECTED,PROTECTED)).trigger();
    }
}
