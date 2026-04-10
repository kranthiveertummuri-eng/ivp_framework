package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import java.util.Objects;

import static data.enums.caseprocessing.CaseStage.DATA_ENTRY;
import static data.enums.caseprocessing.CaseStage.LOCAL_DATA_ENTRY;
import static data.enums.caseprocessing.TaskEnum.*;

public class PassLocalDataEntryStageFeature extends CaseItemRecordBasePage implements Feature {
    private String stageComment;

    public PassLocalDataEntryStageFeature(String stageComment) {
        this.stageComment = stageComment;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IActivityPublisherComponent activityPublisherComponent = CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent();
        activityPublisherComponent
                .clickRefresh()
                .selectCheckbox(ENTER_LOCAL_DATA, stageComment);

        Selenide.refresh();
        activityPublisherComponent.verifyCompletedStage(LOCAL_DATA_ENTRY);
    }
}