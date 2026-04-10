package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_111730_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;


public class ELEM_111730_CI_E2B_R2_ProductNameCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {
    private String sourceDocumentModified_ELEM111730;

    @BeforeClass(alwaysRun = true)
    public void beforeClassIn_E2B_CI_ELEM111730() {
        executeBeforeClass(this.getClass(), () -> {
            TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);

            sourceDocumentModified_ELEM111730 = E2BUtil.sendE2BAttachmentR2ToCompute("R2-FDA-CPD_1_USA-Formulation-withFormulation_SingleMatch-2");

            CaseIntakePageFactory.getWrappedLoginPage()
                    .performLoginAndSwitchApp(TestContext.getAppUser(), SfAppName.CASE_INTAKE);

        });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodIn_E2B_CI_ELEM111730() {
        executeBeforeMethod(() ->
                CaseIntakePageFactory.getWrappedGlobalHeader()
                        .closeAllTabs());
    }

    @TmsLinks({@TmsLink("ELEM-111730")})
    @Test(groups = {"Beryllium", "ELEM-111730", "Regression", "Sanity", "English", "V7"},
            description = "CI | CPD | E2B R2 | Product Name + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM111730() {
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceDocumentModified_ELEM111730).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        add(new ELEM_111730_Impl(
                APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceDocumentModified_ELEM111730),
                "Marmite US",
                "Marvellous Marmite",
                "Yeast Extract",
                true,
                "United States",
                "United States",
                "Tablet, chewable",
                "United States",
                "Drugs R Us (UK)"
        )).trigger();
    }

}
