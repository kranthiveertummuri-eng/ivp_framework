package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyInboxStatusFeature extends InboxRecordBaseFeature implements Feature {
    private IInboxItemRecordPage page;
    private InboxComponentModel model;

    public VerifyInboxStatusFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader().verifyInboxStatus(model.getItemStatus());
    }
}