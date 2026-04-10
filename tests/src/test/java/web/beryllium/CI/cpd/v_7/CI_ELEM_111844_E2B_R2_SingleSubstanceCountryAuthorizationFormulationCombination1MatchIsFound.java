package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import data.picklists.FormulationSnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_111844_E2B_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

public class CI_ELEM_111844_E2B_R2_SingleSubstanceCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {

    private final IInboxItemRecordPage inboxItemRecordPage = CaseIntakePageFactory.getWrappedInboxItemRecord();
    @BeforeClass(alwaysRun = true)
    public void beforeClassIn_E2B_CI_ELEM111844() {
        executeBeforeClass(this.getClass(), () -> {
            TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
            String attachmentFileName = "R2-FDA-ELEM-111844";
            String sourceFileNameModified = E2BUtil.sendE2BAttachmentR2ToCompute(attachmentFileName);

            // Login and switch app
            CaseIntakePageFactory.getWrappedLoginPage()
                    .performLoginAndSwitchApp(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE);

            TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
            final String inboxId = APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified);

            final String intakeId = inboxItemRecordPage
                    .processE2BInboxToGetIntake(inboxId).get(0);

            APIPageFactory.getAPIUpdate()
                    .changeIntakeOwner(intakeId, TestContext.getAppUser());
        });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodIn_E2B_CI_ELEM111844() {
        executeBeforeMethod(() -> {
           CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToIntakeById(TestContext.getIntakeId())
                    .waitUntilLoaded();
        });
    }

    @TmsLinks({@TmsLink("ELEM-111844")})
    @Test(groups = {"Beryllium", "ELEM-111844", "Regression", "Sanity", "English", "V7"},
            description = "CI | CPD | E2B R2 | Single Substance + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM_111844_CI() {

        add(new ELEM_111844_E2B_Impl(
                IngredientTerms.PDM_UAT_PLACEBO_INGREDIENT_1,
                ProductEncodingTerms.PDM_UAT_PLACEBO_1,
                ProductEncodingTerms.PDM_UAT_PLACEBO_1,
                true,
                CountrySnowflake.US.getLabelLocalized(),
                CountrySnowflake.US.getLabelLocalized(),
                FormulationSnowflake.INJECTION_PFT.getLabelLocalized(),
                CountrySnowflake.US.getLabelLocalized(),
                "Drugs R Us"
        )).trigger();
    }

}