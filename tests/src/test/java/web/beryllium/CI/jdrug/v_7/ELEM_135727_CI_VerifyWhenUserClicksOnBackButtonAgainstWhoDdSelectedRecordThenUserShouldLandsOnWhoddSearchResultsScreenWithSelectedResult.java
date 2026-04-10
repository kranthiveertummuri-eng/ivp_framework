package web.beryllium.CI.jdrug.v_7;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import db.objects.JDrugSnowflake;
import db.objects.WhoDrugSnowflake;
import db.models.RefIdfDrugDictModel;
import db.models.VwRefWhodrugMpDetailsModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.jdrug.ELEM_135727_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_135727_CI_VerifyWhenUserClicksOnBackButtonAgainstWhoDdSelectedRecordThenUserShouldLandsOnWhoddSearchResultsScreenWithSelectedResult extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private VwRefWhodrugMpDetailsModel whoDrugMpDetailsModel;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135727_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        whoDrugMpDetailsModel = WhoDrugSnowflake.TRIAZOLAM_1328649.getProduct();

        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-135727")})
    @Test(groups = {"Beryllium", "ELEM-135727", "Japan", "Regression", "V7"},
            description = "CI/CP | JDrug Browser -> Verify when user clicks on Back button against WHO DD selected record then user should lands on WHODD Search results screen with selected result")
    public void ELEM_135727_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_135727_Impl(productNameAsReported, whoDrugMpDetailsModel)).trigger();
    }
}