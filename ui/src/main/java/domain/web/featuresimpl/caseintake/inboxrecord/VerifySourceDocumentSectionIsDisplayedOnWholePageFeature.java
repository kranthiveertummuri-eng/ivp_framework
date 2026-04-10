package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifySourceDocumentSectionIsDisplayedOnWholePageFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private IInboxItemRecordPage inboxItemRecordPage;

    public VerifySourceDocumentSectionIsDisplayedOnWholePageFeature(InboxComponentModel inboxItemModel) {
        this.inboxItemModel = inboxItemModel;
    }

    @Override
    public void init() {
        inboxItemRecordPage = openInboxItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
    }

    @Override
    public void execute() {
        inboxItemRecordPage.getSourceDocumentsComponent()
                .verifyComponentHasBrowserWindowWidth();
    }
}
