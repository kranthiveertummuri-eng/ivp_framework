package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.RandomUtil;

import static data.enums.caseprocessing.CaseStage.FINALIZATION;
import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.*;
import static utils.JavaScriptFunction.waitForHTML;

public class RouteCaseFromDataEntryToFinal implements Feature {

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
                .selectToStage(FINALIZATION.getName())
                .typeComment(RandomUtil.getRandomString())
                .save();
        waitForHTML();
    }
}
