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
import domain.web.featuresimpl.whole_test.beryllium.jdrug.ELEM_135728_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_135728_CP_VerifyUserIsAbleToEncodeAfterSelectingRecordsFromJdrug extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private VwRefWhodrugMpDetailsModel whoDrugMpDetailsModel;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135728_CP() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        whoDrugMpDetailsModel = WhoDrugSnowflake.TRIAZOLAM_1242621.getProduct();

        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-135728")})
    @Test(groups = {"Beryllium", "ELEM-135728", "Japan", "Formal", "Sanity", "V7"},
            description = "CI/CP | JDrug Browser -> Verify user is able to encode after selecting records from JDrug & WHODD")
    public void ELEM135728_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_135728_Impl(productNameAsReported, refIdfDrugDictModel, whoDrugMpDetailsModel)).trigger();
    }
}