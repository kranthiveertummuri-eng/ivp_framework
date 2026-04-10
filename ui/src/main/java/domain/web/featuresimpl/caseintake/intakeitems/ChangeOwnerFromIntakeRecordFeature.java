package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.chromium.OpenCaseIntakeAppAndOpenIntakeByIdFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class ChangeOwnerFromIntakeRecordFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel inboxModel;
    private IntakeComponentModel intakeModel;
    private final String owner;
    private IIntakeItemRecordPage page;

    public ChangeOwnerFromIntakeRecordFeature(InboxComponentModel model, String owner) {
        this.inboxModel = model;
        this.owner = owner;
    }

    public ChangeOwnerFromIntakeRecordFeature(IntakeComponentModel model, String owner) {
        this.intakeModel = model;
        this.owner = owner;
    }

    @Override
    public void init() {
        if (inboxModel != null) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, inboxModel);
        } else
            openCaseIntakeAppAndOpenIntakeById(intakeModel.getIntakeId());
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
        page.rememberIntakeIdFromCurrentUrl();
        if (!page.recordPageHeader().getOwner().equals(owner)) {
            page.recordPageHeader()
                    .changeOwner()
                    .verifyCloseBtnDisplayed(true)
                    .verifyCancelBtnDisplayed(true)
                    .verifyChangeOwnerBtnDisplayed(true)
                    .verifySendNotificationChecked(true)
                    .selectOwner(owner)
                    .save()
                    .recordPageHeader()
                    .verifyOwner(owner);
        }
    }
}