package domain.web.featuresimpl.whole_test.promethium;

import data.constans.UIStrings;
import data.picklists.CaseValidity;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class ELEM_150063_VerifyInvalidCaseClosure_Impl implements Feature {
    private final String stageComment = "Comment";

    private final int caseErrorWidgetRecordsCount = 1;

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //Pre-condition
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed()
                .verifyFormStatus(UIStrings.INCOMPLETE);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnEditButton();

        //Step - 2 -- Change Case Validity to Invalid and Blank COI
        UnifiedPageFactory
                .getCaseOverviewFullViewEdit()
                .selectCaseValidity(CaseValidity.INVALID_CASE.getValidity())
                .clearCountryOfIncidence()
                .clickOnSaveButtonFullView();

        //Step - 3 ---Complete DE Stage
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)

        //Step-4 -- Verify Under routing modal , picklist default value is Closed
                .verifySelectedToStage(CLOSED.getName())
                //step 5
                .verifyWarningMessage(UIStrings.NEXT_WORKFLOW_STAGES_WILL_BE_SKIPPED_AND_CASE_WILL_BE_DIRECTLY_MOVED_TO_CLOSED_STAGE)
                //step 6
                .typeComment(stageComment)
                .save();

        //Step-7 --
        //Verify the path component when invalid case moves directly to closed stage
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(CLOSED.getName())
                .verifyCaseStagePath(List.of(DATA_ENTRY.getName(), SKIPPED_REVIEW.getName(),
                        UIStrings.SKIPPED_FINALIZATION, UIStrings.SKIPPED_SUBMISSION, CLOSED.getName()));

        //Step-8 The system should suppress all the DVCs upon closed
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWidgetRecordsCount(caseErrorWidgetRecordsCount);

        //Step-9 -- Verify the Routing history
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyWorkflowStateUnderRoutingHistory(List.of(CLOSED.getName(), DATA_ENTRY.getName()));

    }
}
