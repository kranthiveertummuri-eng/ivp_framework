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
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class ELEM_151344_Impl implements Feature {
    private final String stageComment = "Comment";
    private final String errorWarningMessage = "\"Case Narrative\" is missing.";
    private final String errorWarningSection = "Narrative and Case Comment";
    private final CaseComponentModel caseComponentModel;

    public ELEM_151344_Impl(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //precondition
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNarrativeEditIcon("")
                .clickSave();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed()
                .verifyFormStatus(UIStrings.INCOMPLETE);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

        //step 2
        UnifiedPageFactory.getCaseDetailsPage()
                .clickEditButton()
                .selectCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized())
                .clickOnSaveButtonFullView();
        UnifiedPageFactory.getCaseOverviewFullView()
                .verifyCaseValidity(CaseValiditySnowflake.INVALID_CASE.getLabelLocalized());

        //step 3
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

        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());


        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectLastStepStageCheckbox(MR_COMPLETE)
                //step 4
                .verifySelectedToStage(CLOSED.getName())
                .verifyAvailableTargetOptions(List.of(FINALIZATION.getName(), CLOSED.getName()))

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
                .verifyCaseStagePath(List.of(DATA_ENTRY.getName(), REVIEW.getName(), UIStrings.SKIPPED_FINALIZATION, UIStrings.SKIPPED_SUBMISSION, CLOSED.getName()));

        //step 8
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyWarningIconIsDisplayedUnderCaseErrorsWarningWidget()
                .verifyCaseErrorWarningMessage(errorWarningMessage)
                .verifyCaseErrorWarningSectionName(errorWarningSection);
        //step 9
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyWorkflowStateUnderRoutingHistory(List.of(CLOSED.getName(), REVIEW.getName(), DATA_ENTRY.getName()));
        //step 10
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed()
                .verifyFormStatus(UIStrings.COMPLETE);
    }
}
