package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.FINALIZATION_COMPLETE;
import static data.enums.caseprocessing.TaskEnum.PERFORM_DATA_VERIFICATION_CHECKS;

public class PassFinalizationStageFeature extends CaseItemRecordBasePage implements Feature {

    private String stageComment;

    public PassFinalizationStageFeature(String stageComment) {
        this.stageComment = stageComment;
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
                .selectCheckbox(FINALIZATION_COMPLETE, stageComment);
        activityPublisherComponent.verifyCompletedStage(REVIEW);
    }
}