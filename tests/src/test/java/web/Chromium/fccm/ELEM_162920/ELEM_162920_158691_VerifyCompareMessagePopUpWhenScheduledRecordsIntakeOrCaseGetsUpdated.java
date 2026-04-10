package web.Chromium.fccm.ELEM_162920;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.casecompare.ClickCompareInFirstRowInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.casecompare.VerifyRowsCountInScheduledCaseComparisonWidget;
import domain.web.featuresimpl.caseintake.differencereport.VerifyThatPdfDifferenceReportIsDisplayedFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIfBellNotificationAppearsInDefinedTimeFeature;
import domain.web.featuresimpl.caseprocessing.EditCaseFillAllFieldsAndSaveFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyInformationPresenceAndClickOK;
import domain.web.featuresimpl.globalheader.VerifyNoticePresenceAndClickOK;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import synapsert.TestExecutionStatus;
import utils.AssertionUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.Duration;

public class ELEM_162920_158691_VerifyCompareMessagePopUpWhenScheduledRecordsIntakeOrCaseGetsUpdated extends NoLoginWebTest {

    private final E2bDto e2bDtoCase = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("40prod_40ev")
            .build();
    private final E2bDto e2bDtoIntake = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("40prod_40ev")
            .build();

    @TmsLinks({@TmsLink("ELEM-162920"), @TmsLink("ELEM-158691")})
    @Description("FCCM | Full IVP | Active | Scheduled Case Comparison | Verify Compare - Message Pop-Up when Scheduled Record's Intake or Case gets updated.\n" +
            "FCCM | Full IVP | Active | Scheduled Case Comparison | Verify 'Scheduled Case Comparison' success notification")
    @Test(groups = {"ELEM-162920", "Smoke", "V8", "Chromium"})
    public void ELEM_162920_158691_VerifyCompareMessagePopUpWhenScheduledRecordsIntakeOrCaseGetsUpdated() {

        // Step 1
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDtoCase)).trigger();
        add(new SendE2BFeature(e2bDtoIntake)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDtoCase.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDtoIntake.getInboxId())).trigger();

        // Step 2, 3
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(TestContext.getCaseNumber(), false)).trigger();

        // Step 4, 5
        add(new VerifyNoticePresenceAndClickOK(UIStrings.getItIsAComplexCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();

        // Step 6
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(1)).trigger();
        // ELEM-158691 verification
        add(new VerifyIfBellNotificationAppearsInDefinedTimeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()), Duration.ofMinutes(6))).trigger();

        // Step 7, 8, 9
        add(new EditCaseFillAllFieldsAndSaveFeature(CaseComponentModel.builder().caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL_COMPANY).build())).trigger();

        // Step 10, 11
        add(new ClickCompareInFirstRowInScheduledCaseComparisonWidget()).trigger();
        add(new VerifyInformationPresenceAndClickOK(UIStrings.SYSTEM_IDENTIFIED_INTAKE_CASE_DATA_HAS_BEEN_UPDATED)).trigger();
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(0)).trigger();

        // Step 12
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(TestContext.getCaseNumber())).trigger();
        add(new VerifyNoticePresenceAndClickOK(UIStrings.getItIsAComplexCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();

        // Step 13, ELEM-158691 verification
        add(new VerifyIfBellNotificationAppearsInDefinedTimeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()), Duration.ofMinutes(6))).trigger();
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(1)).trigger();

        // Step 14
        add(new ClickCompareInFirstRowInScheduledCaseComparisonWidget()).trigger();
        add(new VerifyThatPdfDifferenceReportIsDisplayedFeature()).trigger();

        // Step 15, 16
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();

        // Step 17
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        // Step 18
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();

        // Step 19
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature(false)).trigger();

        // Step 20, 21
        add(new VerifyNoticePresenceAndClickOK(UIStrings.getItIsAComplexCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()))).trigger();

        // Step 22
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(1)).trigger();
        add(new VerifyIfBellNotificationAppearsInDefinedTimeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), TestContext.getCaseNumber()), Duration.ofMinutes(6))).trigger();
        AssertionUtils.addingResults("ELEM-158691", TestExecutionStatus.Passed);

        // Step 23, 24, 25
        add(new EditCaseFillAllFieldsAndSaveFeature(CaseComponentModel.builder().caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL_COMPANY).build())).trigger();

        // Step 26
        add(new ClickCompareInFirstRowInScheduledCaseComparisonWidget()).trigger();

        // Step 27
        add(new VerifyInformationPresenceAndClickOK(UIStrings.SYSTEM_IDENTIFIED_INTAKE_CASE_DATA_HAS_BEEN_UPDATED)).trigger();

        // Step 28
        add(new VerifyRowsCountInScheduledCaseComparisonWidget(0)).trigger();

    }

}