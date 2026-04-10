package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM116466_Impl;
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

public class ELEM_116466_CPD_CI_ProductNameCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {
    private String sourceFileModified_ELEM116466;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM116466_ELEM116469_ELEM116470_ELEM116472_ELEM116474_CPD_CI() {
        executeBeforeClass(this.getClass(),
                () -> {
                    TestContext.setAppUser(AppUser.CASE_INTAKE_EU_USER1);
                    sourceFileModified_ELEM116466 = E2BUtil.sendE2BAttachmentR3ToCompute("R3-EMA-CPD-DrugAuthorizationCountry-Single Match_(1)");
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(TestContext.getAppUser(), SfAppName.CASE_INTAKE);

                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM116466_ELEM116469_ELEM116470_ELEM116472_ELEM116474_CPD_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-116466")})
    @Test(groups = {"Beryllium", "ELEM-116466", "Regression", "Sanity", "English", "V7"},
            alwaysRun = true, description = "CI | CPD | E2B R3 | Product Name + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM116466_CI() {
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceFileModified_ELEM116466).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        final String inboxId = APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileModified_ELEM116466);

        add(new ELEM116466_Impl(
                inboxId,
                "Covishield",
                "Vaxzevria",
                "Astrazeneca-Oxford COVID-19 vaccine",
                true,
                CountrySnowflake.FR.getLabelLocalized(),
                CountrySnowflake.FR.getLabelLocalized(),
                "Injection (PFT)",
                CountrySnowflake.FR.getLabelLocalized(),
                "Drugs R Us (France)"
        )).trigger();
    }

}
