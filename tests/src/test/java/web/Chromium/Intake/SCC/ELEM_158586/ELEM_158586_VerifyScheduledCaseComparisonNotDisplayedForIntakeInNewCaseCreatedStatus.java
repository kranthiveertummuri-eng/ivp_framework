package web.Chromium.Intake.SCC.ELEM_158586;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.PROD30_EV30;

public class ELEM_158586_VerifyScheduledCaseComparisonNotDisplayedForIntakeInNewCaseCreatedStatus extends NoLoginWebTest {

    IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    private E2bDto intakeDto;
    private E2bDto caseDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158586() {
        intakeDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName(PROD30_EV30.getName())
                .build();

        caseDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName(PROD30_EV30.getName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158586")})
    @Test(groups = {"ELEM-158586", "English", "Regression", "Formal", "V8"},
            description = "CI | Scheduled Case Comparison | Verify 'Scheduled Case Comparison' is not displayed for intake in New Case Created status")
    public void ELEM_158586_VerifyScheduledCaseComparisonNotDisplayedForIntakeInNewCaseCreatedStatus() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(caseDto)).trigger();
        add(new SendE2BFeature(intakeDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(caseDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateCaseFromIntakeWithoutProceedAnywayFeature()).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intakeDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature()).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(TestContext.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonStartedAlertFeature(TestContext.getIntakeNumber(), TestContext.getCaseNumber())).trigger();
        int counter = userMenu.getBellNotificationCount();
        add(new ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature()).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyBellNotificationCounterIncreasedByOneFeature(counter)).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature(TestContext.getCaseNumber(), Button.COMPARE.getName())).trigger();
        add(new CreateCaseFromIntakeWithoutProceedAnywayFeature()).trigger();
        add(new VerifyScheduledCaseComparisonPanelNotDisplayedFeature()).trigger();
    }
}