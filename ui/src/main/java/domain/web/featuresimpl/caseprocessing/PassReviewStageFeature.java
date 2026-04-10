package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.MR_COMPLETE;

public class PassReviewStageFeature extends CaseItemRecordBasePage implements Feature {

    private String stageComment;

    public PassReviewStageFeature(String stageComment) {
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
        activityPublisherComponent.selectCheckbox(MR_COMPLETE, stageComment);
        Selenide.sleep(10000);
        Selenide.refresh();
        activityPublisherComponent.verifyCompletedStage(REVIEW);
    }
}