package web.beryllium.CI.cpd.v_7_2;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyHideLicenseInCpdValue_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM146995_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TimeUtils;
import web.salesforce.NoLoginWebTest;

public class ELEM_146995_CI_E2B_R2_VerifyUserShouldntBeAbleToEncodeTheLicenseInCpdBrowserWhenHideLicenseInCpdFlagIsSetAsTrueForALicense extends NoLoginWebTest {
    private final String attachmentName = "R2_ELEM-146995";
    private String sourceFileNameModified;
    private RefProductHierarchyModel mainProduct;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_146995_CI_E2B_R2() {
        mainProduct = RefProductSnowflake.ASTHMA_INHALER_PV_012LIC_003_COVID1_US7.getProduct();

        executeBeforeClass(this.getClass(),
                () -> {
                    sourceFileNameModified = E2BUtil.sendE2BAttachmentR2ToCompute(attachmentName);
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE);
                    TimeUtils.tryWaitUntil(() -> !APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_146995_CI_E2B_R2() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-146995")})
    @Test(groups = {"Beryllium", "ELEM-146995", "Formal", "Regression", "Sanity", "English", "V7.2"},
            description = "CI | CPD | E2B R2 | Verify user shouldn't be able to encode the license in CPD browser when \"hide_license_in_cpd\" flag is set as true for a license")
    public void ELEM146995_CI() {
        add(new VerifyHideLicenseInCpdValue_Impl(mainProduct, true)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified))).trigger();
        add(new ELEM146995_Impl(mainProduct.getApprovalName())).trigger();
    }

}
