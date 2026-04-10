package web.Chromium.Intake.SCC.ELEM_162967;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBellNotificationWithoutOpeningIntakeFeature;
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

public class ELEM_162967 extends NoLoginWebTest {

    IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    private int counter;
    private E2bDto intakeDto;
    private E2bDto caseDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_162967() {

        intakeDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName("40prod_40ev")
                .build();

        caseDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName("40prod_40ev")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-162967")})
    @Test(groups = {"ELEM-162967", "English", "Regression", "Sanity", "V8"},
            description = "FCCM | CI | Scheduled Case Comparison | Verify the Information Message when Case Comparison is scheduled for already scheduled record.")
    public void ELEM_162967() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(caseDto)).trigger();
        add(new SendE2BFeature(intakeDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(caseDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intakeDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature()).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(TestContext.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonStartedAlertFeature(TestContext.getIntakeNumber(), TestContext.getCaseNumber())).trigger();
        add(new ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature()).trigger();
        counter = userMenu.getBellNotificationCount();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyBellNotificationCounterIncreasedByOneFeature(counter)).trigger();
        add(new VerifyBellNotificationWithoutOpeningIntakeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature(TestContext.getCaseNumber(), Button.COMPARE.getName())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(TestContext.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonAlreadyExistsAlertFeature()).trigger();
    }
}