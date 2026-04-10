package web.beryllium.CI.study.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.study.CI_ELEM_124543_E2B_R3_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

@Log
public class CI_ELEM_124543_E2B_R3_StudyUndefinedStudyArmBlindedProductConcomitantProductCombinationProvided extends NoLoginWebTest {

    private String sourceFileNameModified;

    @BeforeClass(alwaysRun = true)
    public void beforeClassIn_ELEM_124543_CI_E2B_R3() {
        executeBeforeClass(this.getClass(), () -> {
            TestContext.setAppUser(AppUser.CASE_INTAKE_EU_USER1);

            sourceFileNameModified = E2BUtil.sendE2BAttachmentR3ToCompute("R3-ELEM-124543_latest");

            CaseIntakePageFactory.getWrappedLoginPage()
                    .performLoginAndSwitchApp(TestContext.getAppUser(), SfAppName.CASE_INTAKE);
        });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethodIn_ELEM_124543_CI_E2B_R3() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-124543")})
    @Test(groups = {"Beryllium", "ELEM-124543", "Sanity",  "Regression", "English", "V7"},
            alwaysRun = true, description = "V7 | CI | Study Browser - Auto-encoding | E2B R3 | Study + Undefined Study Arm + Blinded Product + Concomitant Product combination provided > Check the encoding for the given grids")
    public void ELEM124543() {
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        final String inboxId = APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified);
        log.info("inboxId: " + inboxId);

        add(new CI_ELEM_124543_E2B_R3_Impl(
                inboxId,
                "WNDG002",
                "Undefined Study Arm",
                "Study Drug vs Placebo vs Comparator",
                "Study Product",
                "Marmite US",
                "Marvellous Marmite",
                "Non-Study Product",
                "Cutaneous small vessel vasculitis",
                "18-MAR-2020",
                "17-FEB-2021"))
                .trigger();
    }

}
