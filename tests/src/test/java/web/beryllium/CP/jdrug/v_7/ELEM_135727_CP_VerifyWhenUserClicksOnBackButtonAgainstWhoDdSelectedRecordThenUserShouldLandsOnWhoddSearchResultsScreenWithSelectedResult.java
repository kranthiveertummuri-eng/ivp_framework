package web.beryllium.CP.jdrug.v_7;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import db.objects.JDrugSnowflake;
import db.objects.WhoDrugSnowflake;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.models.RefIdfDrugDictModel;
import db.models.VwRefWhodrugMpDetailsModel;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.jdrug.ELEM_135727_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_135727_CP_VerifyWhenUserClicksOnBackButtonAgainstWhoDdSelectedRecordThenUserShouldLandsOnWhoddSearchResultsScreenWithSelectedResult extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private VwRefWhodrugMpDetailsModel whoDrugMpDetailsModel;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135727_CP() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        whoDrugMpDetailsModel = WhoDrugSnowflake.TRIAZOLAM_1328649.getProduct();

        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-135727")})
    @Test(groups = {"Beryllium", "ELEM-135727", "Japan", "Regression", "V7"},
            description = "CI/CP | JDrug Browser -> Verify when user clicks on Back button against WHO DD selected record then user should lands on WHODD Search results screen with selected result")
    public void ELEM_135727_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_135727_Impl(productNameAsReported, whoDrugMpDetailsModel)).trigger();
    }
}