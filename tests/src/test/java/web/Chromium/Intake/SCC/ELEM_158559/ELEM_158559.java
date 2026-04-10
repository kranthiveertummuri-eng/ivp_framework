package web.Chromium.Intake.SCC.ELEM_158559;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.ScheduledCaseComparisonWidgetColumns;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.casecompare.VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature;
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
import utils.TestData;
import utils.TimeUtils;
import utils.WaitUtils;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_158559 extends NoLoginWebTest {

    IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    private E2bDto intakeDto;
    private List<String> intakeScheduledCaseComparisonWidgetColumns;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158559() {
        intakeDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName("30prod_30ev")
                .build();

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158559-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158559-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeScheduledCaseComparisonWidgetColumns = List.of(
                ScheduledCaseComparisonWidgetColumns.SCHEDULED_NO.getName(),
                ScheduledCaseComparisonWidgetColumns.CASE_NUMBER.getName(),
                ScheduledCaseComparisonWidgetColumns.SCHEDULED_DATE.getName(),
                ScheduledCaseComparisonWidgetColumns.STATUS.getName());
    }

    @TmsLinks({@TmsLink("ELEM-158559")})
    @Test(groups = {"ELEM-158559", "English", "Regression", "Sanity", "Formal", "V8"},
            description = "FCCM | Full IVP | In-Active | Scheduled Case Comparison | Progress and Compare statuses" +
                    " | Verify 'Scheduled Case Comparison' UI and perform comparison and merge")
    public void ELEM_158559() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(intakeDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intakeDto.getInboxId())).trigger();
        TimeUtils.waitABit(TimeUtils.TIMEOUT_XL);
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature()).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonStartedAlertFeature(TestContext.getIntakeNumber(), caseModel.getCaseNumber())).trigger();
        int counter = userMenu.getBellNotificationCount();
        add(new ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature()).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyBellNotificationCounterIncreasedByOneFeature(counter)).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature(caseModel.getCaseNumber(), Button.COMPARE.getName())).trigger();
        add(new VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget(intakeScheduledCaseComparisonWidgetColumns)).trigger();
        add(new ClickOnCompareStatusOnComplexCaseCompareCardFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationWithoutSectionsExpandingFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyIntakeStatus(Status.MARKED_AS_FOLLOW_UP.getName())).trigger();
        add(new WaitUntilFollowUpCreatedFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName())).trigger();
    }
}