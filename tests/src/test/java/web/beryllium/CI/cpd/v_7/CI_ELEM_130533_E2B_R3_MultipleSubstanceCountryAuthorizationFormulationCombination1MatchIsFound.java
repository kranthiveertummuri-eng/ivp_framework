package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import data.picklists.FormulationSnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_130533_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

public class CI_ELEM_130533_E2B_R3_MultipleSubstanceCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {

    private final String attachmentName = "R3-ELEM_130533";

    private String sourceFileNameModified;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_130533_CI() {
        executeBeforeClass(this.getClass(),
                () -> {
                    sourceFileNameModified = E2BUtil.sendE2BAttachmentR3ToCompute(attachmentName);
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE);
                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_130533_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-130533")})
    @Test(groups = {"Beryllium", "ELEM-130533", "Sanity", "English", "V7"},
            description = "CI | CPD | E2B R3 | Multiple Substance + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM_130533_CI() {
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        add(new ELEM_130533_Impl(
                APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified),
                "IVP Product 1",
                true,
                "Agar jelly; Balsamic vinegar; IVP Ingredient 1; Paracetamol; Quail eggs; Starch",
                "IVP Generic 1",
                CountrySnowflake.FR.getLabelLocalized(),
                CountrySnowflake.FR.getLabelLocalized(),
                FormulationSnowflake.TABLET.getLabelLocalized(),
                CountrySnowflake.FR.getLabelLocalized()
        )).trigger();
    }

}
