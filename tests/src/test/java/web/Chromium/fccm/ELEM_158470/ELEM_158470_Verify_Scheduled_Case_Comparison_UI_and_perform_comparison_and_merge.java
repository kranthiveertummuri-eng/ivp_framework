package web.Chromium.fccm.ELEM_158470;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.ScheduledCaseComparisonStatus;
import data.picklists.ScheduledCaseComparisonWidgetColumns;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.casecompare.ClickCompareInFirstRowInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.casecompare.VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.casecompare.VerifyRowsCountInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.casecompare.VerifyStatusOfFirstItemInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.differencereport.VerifyThatPdfDifferenceReportIsDisplayedFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIfBellNotificationAppearsInDefinedTimeFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeOfScheduledCaseComparisonFromCCPageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyCPRecordPageHeaderFields;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyNoticePresenceAndClickOK;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.Duration;
import java.util.List;

public class ELEM_158470_Verify_Scheduled_Case_Comparison_UI_and_perform_comparison_and_merge extends NoLoginWebTest {

    private final E2bDto e2bDtoCase = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("40prod_40ev")
            .build();
    private final E2bDto e2bDtoIntake = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("40prod_40ev")
            .build();

    private final List<String> intakeScheduledCaseComparisonWidgetColumns = List.of(
            ScheduledCaseComparisonWidgetColumns.SCHEDULED_NO.getName(),
            ScheduledCaseComparisonWidgetColumns.CASE_NUMBER.getName(),
            ScheduledCaseComparisonWidgetColumns.SCHEDULED_DATE.getName(),
            ScheduledCaseComparisonWidgetColumns.STATUS.getName());

    @TmsLinks({@TmsLink("ELEM-158470")})
    @Description("FCCM | Full IVP | Active | Scheduled Case Comparison | Progress and Compare statuses | Verify 'Scheduled Case Comparison' UI and perform comparison and merge")
    @Test(groups = {"ELEM-158470", "Smoke", "V8", "Chromium"})
    public void ELEM_158470_Verify_Scheduled_Case_Comparison_UI_and_perform_comparison_and_merge() {

        // Step 1
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDtoCase)).trigger();
        add(new SendE2BFeature(e2bDtoIntake)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDtoCase.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDtoIntake.getInboxId())).trigger();

        // Step 2, 3
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(TestContext.getCaseNumber())).trigger();

        // Step 4, 5
        add(new VerifyNoticePresenceAndClickOK(UIStrings.getItIsAComplexCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();

        // Step 6
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(1)).trigger();

        // Step 7
        add(new VerifyIfBellNotificationAppearsInDefinedTimeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()), Duration.ofMinutes(6))).trigger();
        add(new VerifyStatusOfFirstItemInScheduledCaseComparisonWidget(ScheduledCaseComparisonStatus.COMPARE.getName())).trigger();

        // Step 8
        add(new VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget(intakeScheduledCaseComparisonWidgetColumns)).trigger();

        // Step 9
        add(new ClickCompareInFirstRowInScheduledCaseComparisonWidget()).trigger();

        // Step 10, 11, 12
        add(new VerifyThatPdfDifferenceReportIsDisplayedFeature()).trigger();

        // Step 13, 14
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();

        // Step 15
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        // Step 16
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();

        // Step 17, 18, 19
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature(false)).trigger();
        add(new VerifyNoticePresenceAndClickOK(UIStrings.getItIsAComplexCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();
        add(new VerifyIfBellNotificationAppearsInDefinedTimeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()), Duration.ofMinutes(6))).trigger();
        add(new ClickCompareInFirstRowInScheduledCaseComparisonWidget()).trigger();
        add(new VerifyThatPdfDifferenceReportIsDisplayedFeature()).trigger();
        add(new CaseMergeOfScheduledCaseComparisonFromCCPageFeature()).trigger();
        add(new VerifyCPRecordPageHeaderFields(RecordPageHeaderDto.builder().caseNumber(TestContext.getCaseNumber()).build())).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

    }

}