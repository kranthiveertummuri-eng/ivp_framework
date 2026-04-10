package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class CancelInboxReassigningFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final String oldOwner;
    private final String newOwner;
    private IInboxItemRecordPage page;

    public CancelInboxReassigningFeature(InboxComponentModel model, String oldOwner, String newOwner) {
        this.model = model;
        this.oldOwner = oldOwner;
        this.newOwner = newOwner;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .changeOwner()
                .selectOwner(newOwner)
                .cancel()
                .verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyOwner(oldOwner)
                .inboxItemRecordPage()
                .recordPageHeader()
                .changeOwner()
                .selectOwner(newOwner)
                .close()
                .verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyOwner(oldOwner);
    }
}
