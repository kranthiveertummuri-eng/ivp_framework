package web.beryllium.CI.jdrug.v_7;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.jdrug.ELEM115882_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;


public class V7_Japan_CI_ELEM115882_ManualEncodingProductSGridVerifyPopulatedValuesInStandardGridColumnsForANewlySavedRecord extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClassInCI_V7_Japan_CI_ELEM115882() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-115882")})
    @Test(groups = {"Beryllium", "ELEM-115882", "Regression", "Smoke", "Formal", "Japan", "V7"},
            alwaysRun = true, description = "CI/CP | J Drug Browser | Manual Encoding | Product(s) grid -> Verify populated values in standard grid columns for a newly saved record")
    public void ELEM115882_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM115882_Impl()).trigger();
    }

}
