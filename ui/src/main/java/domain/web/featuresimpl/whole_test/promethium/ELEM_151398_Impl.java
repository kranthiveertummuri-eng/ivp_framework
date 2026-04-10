package domain.web.featuresimpl.whole_test.promethium;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CaseValiditySnowflake;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.SeleniumUtils;
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class ELEM_151398_Impl implements Feature {
    private final String stageComment = "Comment";
    private final String errorWarningMessage = "\"Case Narrative\" is missing.";
    private final String errorWarningSection = "Narrative and Case Comment";
    private final int caseErrorWidgetRecordsCount = 1;
    private final CaseComponentModel caseComponentModel1;
    private final CaseComponentModel caseComponentModel2;

    public ELEM_151398_Impl(CaseComponentModel caseComponentModel1, CaseComponentModel caseComponentModel2) {
        this.caseComponentModel1 = caseComponentModel1;
        this.caseComponentModel2 = caseComponentModel2;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNarrativeEditIcon("")
                .clickSave()
                //Precondition step 5
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed()
                .verifyFormStatus(UIStrings.INCOMPLETE);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        //Step 2
        UnifiedPageFactory.getCaseDetailsPage()
                .clickEditButton()
                .selectCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized())
                .clickOnSaveButtonFullView();
        UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized());
        //Step 3
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)
                .selectToStage(REVIEW.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(REVIEW.getName());

        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel1.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectLastStepStageCheckbox(MR_COMPLETE)
                .selectToStage(FINALIZATION.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(FINALIZATION.getName());

        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel1.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(PERFORM_DATA_VERIFICATION_CHECKS)
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE)
                //step 4
                .verifySelectedToStage(CLOSED.getName())
                .verifyAvailableTargetOptions(List.of(CLOSED.getName(), SUBMISSION.getName()))
                //step 5
                .verifyWarningMessage(UIStrings.NEXT_WORKFLOW_STAGES_WILL_BE_SKIPPED_AND_CASE_WILL_BE_DIRECTLY_MOVED_TO_CLOSED_STAGE)
                //step 6
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(CLOSED.getName())
                //step 7
                .verifyCaseStagePath(List.of(DATA_ENTRY.getName(), REVIEW.getName(), FINALIZATION.getName(), UIStrings.SKIPPED_SUBMISSION, CLOSED.getName()));
        //step 8
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWidgetRecordsCount(caseErrorWidgetRecordsCount)
                .verifyErrorIconIsDisplayedUnderCaseErrorsWarningWidget()
                .verifyCaseErrorWarningMessage(errorWarningMessage)
                .verifyCaseErrorWarningSectionName(errorWarningSection);
        //step 9
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyWorkflowStateUnderRoutingHistory(List.of(CLOSED.getName(), FINALIZATION.getName(), REVIEW.getName(), DATA_ENTRY.getName()));
        //step 10
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed()
                .verifyFormStatus(UIStrings.COMPLETE);

        //step 11
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToCaseByIdAndAssignToSelf(caseComponentModel2.getCaseId())
                .clickNarrativeEditIcon("")
                .clickSave();
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickEditButton()
                .selectCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized())
                .clickOnSaveButtonFullView();
        UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized());
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWidgetRecordsCount(caseErrorWidgetRecordsCount);
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)
                .selectToStage(REVIEW.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(REVIEW.getName());

        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel2.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectLastStepStageCheckbox(MR_COMPLETE)
                .selectToStage(FINALIZATION.getName())
                .typeComment(stageComment)
                .save();
        Selenide.sleep(8000);
        new GlobalHeader().refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(FINALIZATION.getName());

        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel2.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(PERFORM_DATA_VERIFICATION_CHECKS)
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE)
                //step 12
                .selectToStage(SUBMISSION.getName())
                .typeComment(stageComment)
                .save()
                .verifyWarningMessage(UIStrings.THIS_CASE_HAS_OUTSTANDING_BUSINESS_ERRORS_PLEASE_RECTIFY_THE_ERRORS_BEFORE_MOVING_TO_THE_NEXT_STAGE);
    }
}
