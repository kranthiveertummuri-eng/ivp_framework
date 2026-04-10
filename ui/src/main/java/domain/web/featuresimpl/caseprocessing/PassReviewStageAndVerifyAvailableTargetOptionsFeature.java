package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.MR_COMPLETE;

public class PassReviewStageAndVerifyAvailableTargetOptionsFeature extends CaseItemRecordBasePage implements Feature {

    private String stageComment;
    private List<String> availableOptions;
    private List<String> unavailableOptions;

    public PassReviewStageAndVerifyAvailableTargetOptionsFeature(String stageComment, List<String> availableOptions,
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
        activityPublisherComponent.selectLastStepStageCheckbox(MR_COMPLETE);

        UnifiedPageFactory
                .getRoutingCommentOverlay()
                .verifyAvailableTargetOptions(availableOptions)
                .verifyTargetOptionsNotAvailable(unavailableOptions)
                .typeComment(stageComment)
                .save();

        activityPublisherComponent.verifyCompletedStage(REVIEW);
    }
}