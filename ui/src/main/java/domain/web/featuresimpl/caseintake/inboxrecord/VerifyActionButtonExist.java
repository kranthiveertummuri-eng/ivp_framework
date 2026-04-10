package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyActionButtonExist extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final Boolean isExist;
    private IInboxItemRecordPage page;

    public VerifyActionButtonExist(InboxComponentModel model, Boolean isExist) {
        this.model = model;
        this.isExist = isExist;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader().verifyActionButtonExist(isExist);
    }
}
