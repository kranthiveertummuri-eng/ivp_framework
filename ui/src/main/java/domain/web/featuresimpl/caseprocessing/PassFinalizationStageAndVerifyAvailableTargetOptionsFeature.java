package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.FINALIZATION_COMPLETE;
import static data.enums.caseprocessing.TaskEnum.PERFORM_DATA_VERIFICATION_CHECKS;

public class PassFinalizationStageAndVerifyAvailableTargetOptionsFeature extends CaseItemRecordBasePage implements Feature {

    private String stageComment;
    private List<String> availableOptions;
    private List<String> unavailableOptions;


    public PassFinalizationStageAndVerifyAvailableTargetOptionsFeature(String stageComment, List<String> availableOptions,
                                                                       List<String> unavailableOptions) {
        this.stageComment = stageComment;
        this.availableOptions = availableOptions;
        this.unavailableOptions=unavailableOptions;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new GlobalHeader().refreshActiveTab();
        IActivityPublisherComponent activityPublisherComponent = CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent();
        activityPublisherComponent
                .selectCheckbox(PERFORM_DATA_VERIFICATION_CHECKS)
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE);

        UnifiedPageFactory
                .getRoutingCommentOverlay()
                        .verifyAvailableTargetOptions(availableOptions)
                                .verifyTargetOptionsNotAvailable(unavailableOptions)
                                        .typeComment(stageComment)
                                                .save();

        activityPublisherComponent.verifyCompletedStage(REVIEW);
    }
}