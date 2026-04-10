package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.overlays.caseintake.RoutingCommentOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.CaseStage.SUBMISSION;
import static data.enums.caseprocessing.TaskEnum.EVALUATE_CASE_FOR_SUBMISSION;
import static data.enums.caseprocessing.TaskEnum.SUBMISSION_COMPLETE;

public class PassSubmissionStageFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private String stageComment;


    public PassSubmissionStageFeature(InboxComponentModel model, String stageComment) {
        this.model = model;
        this.stageComment = stageComment;
    }

    public PassSubmissionStageFeature(String stageComment) {
        this.stageComment = stageComment;
    }

    @Override
    public void init() {
        if(model!=null) {
            page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
        }else{
            page= CaseIntakePageFactory.getWrappedIntakeItemRecord();
        }
    }

    @Override
    public void execute() {
        IActivityPublisherComponent activityPublisherComponent = page.getActivityPublisherComponent();
        activityPublisherComponent
                .selectCheckbox(EVALUATE_CASE_FOR_SUBMISSION)
                .selectLastStepStageCheckbox(SUBMISSION_COMPLETE);

        new RoutingCommentOverlay().typeComment(stageComment).save();
        activityPublisherComponent.verifyCompletedStage(SUBMISSION);
    }
}