package web.Chromium.Intake.dcde.ELEM_159220;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.SeleniumUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_159220 extends NoLoginWebTest {

    private E2bDto intake1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159220() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_100_1")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159220")})
    @Test(groups = {"ELEM-159220", "English", "Regression", "Formal", "Sanity", "V8"},
            description = "CI | CT | Verify the Prompt message display when “View All” button from DCD Panel while Dup Search screen is open.")
    public void ELEM_159220() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new SwitchToIntakeLandingPage()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyForAlertDialogPopupPresence(UIStrings.DUP_SEARCH_ALREADY_OPENED_CLOSE_IT_FIRST_AND_THEN_LAUNCH_IN_DCD_MODE)).trigger();
        add(new ClickOKOnAlertDialogPopupAndVerifyIfItDisappeared()).trigger();
    }
}