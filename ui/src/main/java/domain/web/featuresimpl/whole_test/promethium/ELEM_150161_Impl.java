package domain.web.featuresimpl.whole_test.promethium;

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

public class ELEM_150161_Impl implements Feature {
    private final CaseComponentModel caseComponentModel;

    public ELEM_150161_Impl(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        //Step 2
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


        // Step 3
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickRouteCaseBackwards()
                .fillAllFields(RouteCaseBackwardsDto.builder()
                        .selectAPreviousStage(REVIEW.getName())
                        .enterRoutingComment(RandomUtil.getRandomString())
                        .taskSubject(RandomUtil.getRandomString())
                        .taskDescription(RandomUtil.getRandomString())
                        .taskAssignee("QU-US-Med Review")
                        .build())
                .clickTaskAdd()
                .clickOK();

        UnifiedPageFactory.getWrappedGlobalHeader()
                .verifyIfToastPopupIsPresent("Case " + caseComponentModel.getCaseNumber() + " has been routed backward", true);

        // Step 4
        UnifiedPageFactory.getActivityPublisherComponent()
                .verifyIfTaskIsPresentInUpcomingAndOverdueTasks(MR_COMPLETE.getName(), true);


        // Step 5
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickRouteCaseBackwards()
                .fillAllFields(RouteCaseBackwardsDto.builder()
                        .selectAPreviousStage(DATA_ENTRY.getName())
                        .enterRoutingComment(RandomUtil.getRandomString())
                        .taskSubject(RandomUtil.getRandomString())
                        .taskDescription(RandomUtil.getRandomString())
                        .taskAssignee("QU-US-Data Entry")
                        .build())
                .clickTaskAdd()
                .clickOK();
        UnifiedPageFactory.getActivityPublisherComponent()
                .verifyCurrentCaseStage(DATA_ENTRY.getName());

        // Step 6
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseComponentModel.getCaseId(), TestContext.getAppUser());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectLastStepStageCheckbox(QC_COMPLETE_2)
                .verifySelectedToStage(REVIEW.getName())
                .verifyAvailableTargetOptions(List.of(CaseStage.REVIEW.getName(), CaseStage.FINALIZATION.getName()))
                .selectToStage(CaseStage.FINALIZATION.getName())
                .typeComment(RandomUtil.getRandomString())
                .save();
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(FINALIZATION.getName());

        UnifiedPageFactory.getActivityPublisherComponent()
                .verifyIfTaskIsPresentInCompletedTasks(QC_COMPLETE_2.getName(), true)
                .verifyIfTaskIsPresentInUpcomingAndOverdueTasks(PERFORM_DATA_VERIFICATION_CHECKS.getName(), true)
                .verifyIfTaskIsPresentInUpcomingAndOverdueTasks(FINALIZATION_COMPLETE.getName(), true);

        // Step 7
        UnifiedPageFactory.getCPRecordPageHeader()
                .verifyPathComponentTexts(List.of(
                        DATA_ENTRY.getName(),
                        SKIPPED_REVIEW.getName(),
                        FINALIZATION.getName(),
                        SUBMISSION.getName(),
                        CLOSED.getName()
                ));

        // Step 8
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyWorkflowStateUnderRoutingHistory(List.of(
                        FINALIZATION.getName(),
                        DATA_ENTRY.getName(),
                        REVIEW.getName(),
                        FINALIZATION.getName(),
                        DATA_ENTRY.getName()
                ));

    }
}
