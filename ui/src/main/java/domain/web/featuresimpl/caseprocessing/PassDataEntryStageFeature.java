package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

import static data.enums.caseprocessing.CaseStage.DATA_ENTRY;
import static data.enums.caseprocessing.TaskEnum.*;

public class PassDataEntryStageFeature extends CaseItemRecordBasePage implements Feature {

    private InboxComponentModel model;
    private String caseId;
    private String stageComment;
    private AppUser appUser;
    private Boolean skipCompletedStageVerification;

    public PassDataEntryStageFeature(String caseId, String stageComment, AppUser appUser) {
        this.caseId = caseId;
        this.stageComment = stageComment;
        this.appUser = appUser;
    }

    public PassDataEntryStageFeature(InboxComponentModel model, String stageComment, AppUser appUser) {
        this.model = model;
        this.stageComment = stageComment;
        this.appUser = appUser;
    }

    public PassDataEntryStageFeature(InboxComponentModel model, String stageComment, AppUser appUser, boolean skipCompletedStageVerification) {
        this.model = model;
        this.stageComment = stageComment;
        this.appUser = appUser;
        this.skipCompletedStageVerification = skipCompletedStageVerification;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        Selenide.refresh();
        IActivityPublisherComponent activityPublisherComponent = CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent();
        activityPublisherComponent
                .selectCheckbox(ENTER_NULL_FLAVORS)
                .selectCheckbox(DE_COMPLETE);
        if (model != null)
            APIPageFactory.getAPIUpdate().changeCaseOwner(model.getId(), appUser);
        else
            APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, appUser);
        Selenide.refresh();
        activityPublisherComponent.selectCheckbox(QC_COMPLETE, stageComment);
        if (Objects.nonNull(skipCompletedStageVerification) && skipCompletedStageVerification == true) {
            return;
        }
        activityPublisherComponent.verifyCompletedStage(DATA_ENTRY);
    }
}