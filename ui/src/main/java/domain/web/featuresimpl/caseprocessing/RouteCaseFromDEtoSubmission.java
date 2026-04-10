package domain.web.featuresimpl.caseprocessing;

import data.dto.RouteCaseBackwardsDto;
import data.enums.caseprocessing.CaseStage;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.RandomUtil;
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class RouteCaseFromDEtoSubmission implements Feature {
    private final CaseComponentModel caseComponentModel;

    public RouteCaseFromDEtoSubmission(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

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
                .verifySelectedToStage(REVIEW.getName())
                .selectToStage(CaseStage.FINALIZATION.getName())
                .typeComment(RandomUtil.getRandomString())
                .save();
        UnifiedPageFactory.getActivityPublisherComponent()
                .verifyCurrentCaseStage(FINALIZATION.getName());

        UnifiedPageFactory.getCPRecordPageHeader()
                .verifyPathComponentTexts(List.of(
                        DATA_ENTRY.getName(),
                        SKIPPED_REVIEW.getName(),
                        FINALIZATION.getName(),
                        SUBMISSION.getName(),
                        CLOSED.getName()
                ));

        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectCheckbox(PERFORM_DATA_VERIFICATION_CHECKS)
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE)
                .selectToStage(CaseStage.SUBMISSION.getName())
                .typeComment("Final To Submission")
                .save();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(SUBMISSION.getName());
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());
    }
}
