package web.actinium.nullflavor.v9;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169264_CI_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169318_CI_Verify_NF_Toggle_button_Reporter_UI_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_169264_CI_Verify_NF_Toggle_button_Event_Hospitalization_UI extends NoLoginWebTest {
     private IntakeComponentModel intakeModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169264_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-169264")})
    @Test(description = "CI | Event | Hospitalization | Verify \"null flavor\" toggle button on the UI",
            groups = {"ELEM-169264", "Actinium_Formal", "Actinium_v9"})
    public void ELEM_169264_Verify_NF_Toggle_button_UI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_169264_CI_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl()).trigger();
    }
}
