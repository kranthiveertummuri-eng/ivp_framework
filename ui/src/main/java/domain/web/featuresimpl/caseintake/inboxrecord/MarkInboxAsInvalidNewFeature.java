package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidInboxOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static data.enums.caseintake.ItemStatus.INVALID;

public class MarkInboxAsInvalidNewFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private InboxInvalidReason inboxInvalidReason;

    public MarkInboxAsInvalidNewFeature(InboxComponentModel model, InboxInvalidReason inboxInvalidReason) {
        this.model = model;
        this.inboxInvalidReason = inboxInvalidReason;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IMarkAsInvalidInboxOverlay markAsInvalidOverlay = CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
        ItemStatus initialInboxStatus = page.recordPageHeader().getInboxStatus();
        page.recordPageHeader()
                .verifyInboxStatus(initialInboxStatus)
                .markRecordAsInvalid();
        verifyMarkAsInvalidPopup();
        markAsInvalidOverlay.selectReason(inboxInvalidReason);
        markAsInvalidOverlay.clickSave();
        page.verifyToasterMessage(String.format("Inbox Item %s was saved", model.getInboxItem()));
        page.verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyInboxStatus(INVALID);
    }

    private void verifyMarkAsInvalidPopup() {
        CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay()
                .verifyPopupOpen()
                .verifyInvalidReasonDisplayed()
                .verifyCancelBtnDisplayed()
                .verifySaveBtnDisplayed();
    }
}