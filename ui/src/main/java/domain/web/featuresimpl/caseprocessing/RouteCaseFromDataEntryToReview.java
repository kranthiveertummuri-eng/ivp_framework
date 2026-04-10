package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.RandomUtil;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.*;
import static utils.JavaScriptFunction.waitForHTML;

public class RouteCaseFromDataEntryToReview implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE)
                .selectLastStepStageCheckbox(QC_COMPLETE)
                .selectToStage(REVIEW.getName())
                .typeComment(RandomUtil.getRandomString())
                .save();
        UnifiedPageFactory.getWrappedIntakeItemRecord().verifyToasterMessage(UIStrings.ROUTING_SUCCESS_TOAST);
        waitForHTML();

    }
}
