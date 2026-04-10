package web.Chromium.Intake.dcde.ELEM_159238;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCasesSortedInDescendingOrderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDCDEViewAllDisplayedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDCDEViewAllNotDisplayedFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.PVI_PM_NO_CASE_CATEGORY_ALGO;

public class ELEM_159238_VerifyViewAllLinkVisibleOnlyWhenLoggedAsOwnerAndDCDPanelDisplayCasesDescendingOrder extends NoLoginWebTest {

    private E2bDto intake1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159238_VerifyViewAllLinkVisibleOnlyWhenLoggedAsOwnerAndDCDPanelDisplayCasesDescendingOrder() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName(PVI_PM_NO_CASE_CATEGORY_ALGO.getName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159238")})
    @Test(groups = {"ELEM-159238", "English", "Regression", "Formal", "V8"},
            description = "CI | DCDE | Verify View All link is visible only when logged in User is same as the Owner of the record and DCD Panel displays Dup cases in descending order of the Confidence score.")
    public void ELEM_159238_VerifyViewAllLinkVisibleOnlyWhenLoggedAsOwnerAndDCDPanelDisplayCasesDescendingOrder() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        TestContext.setAppUser(AppUser.US_GLOBAL_INTAKE_USER_1);
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEViewAllNotDisplayedFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEViewAllDisplayedFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyCasesSortedInDescendingOrderFeature()).trigger();
    }
}