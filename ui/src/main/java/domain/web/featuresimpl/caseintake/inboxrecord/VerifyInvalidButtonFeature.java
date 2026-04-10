package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyInvalidButtonFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final Boolean state;
    private IInboxItemRecordPage page;

    public VerifyInvalidButtonFeature(InboxComponentModel model, Boolean state) {
        this.model = model;
        this.state = state;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .verifyIsMarkAsInvalidButtonDisplayed(state);
    }
}