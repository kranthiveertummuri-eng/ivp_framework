package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SDTableColumns.IS_REDACTED;

public class VerifyIntakePermissionSets extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private Boolean state;

    public VerifyIntakePermissionSets(InboxComponentModel model, Boolean state) {
        this.model = model;
        this.state = state;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .verifyIsUploadButtonExist(state);
        page.recordPageHeader()
                .verifyIsMarkAsInvalidButtonDisplayed(state);
        page.getSourceDocumentsComponent()
                .verifyIsColumnExist(IS_REDACTED.getColumn(), state);
    }
}
