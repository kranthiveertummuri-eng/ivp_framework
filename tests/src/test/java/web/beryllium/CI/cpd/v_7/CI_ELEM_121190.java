package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_121190_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.InboxQuery;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

public class CI_ELEM_121190 extends NoLoginWebTest {
    private String sourceDocumentModified_ELEM121190;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_CI_CI_ELEM_121190_121196_121197() {
        executeBeforeClass(this.getClass(),
                () -> {
                    TestContext.setAppUser(AppUser.CASE_INTAKE_EU_SUPERVISOR);

                    sourceDocumentModified_ELEM121190 = E2BUtil.sendE2BAttachmentR3ToCompute("R3-ELEM-121190");
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(TestContext.getAppUser(), SfAppName.CASE_INTAKE);

                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_CI_CI_ELEM_121190_121196_121197() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-121190")})
    @Test(enabled = false, groups = {"ELEM-121190", "Regression", "Sanity", "English", "V7"},
            description = "V7 | CI | CPD | E2B R3 | Product type = 'Suspect' + WHODD Product name + Country of Authorization is relevant -> 1 match is found -> Verify Product encoding fails")
    public void ELEM121190_CI() {
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceDocumentModified_ELEM121190).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        final String inboxId = APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceDocumentModified_ELEM121190);

        add(new ELEM_121190_Impl(
                inboxId,
                "Acriflex",
                "Suspect",
                "",
                false
        )).trigger();
    }

}