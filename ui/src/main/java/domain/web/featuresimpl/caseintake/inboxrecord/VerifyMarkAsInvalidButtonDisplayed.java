package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyMarkAsInvalidButtonDisplayed extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final Boolean isDisplayed;
    private IInboxItemRecordPage page;

    public VerifyMarkAsInvalidButtonDisplayed(InboxComponentModel model, Boolean isDisplayed) {
        this.model = model;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .expandActionButton()
                .verifyIsMarkAsInvalidButtonDisplayed(false);
    }
}
