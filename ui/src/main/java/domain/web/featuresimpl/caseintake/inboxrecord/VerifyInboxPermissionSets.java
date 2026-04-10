package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SDTableColumns.PROTECTED;

public class VerifyInboxPermissionSets extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private Boolean state;

    public VerifyInboxPermissionSets(InboxComponentModel model, Boolean state) {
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
                .verifyRedactButtonExist(state);
        page.recordPageHeader()
                .verifyIsActionButtonExist(state);
        page.getSourceGroupsComponent()
                .verifyIsAddNewGroupExist(state);
        page.getSourceDocumentsComponent()
                .verifyIsColumnExist(PROTECTED.getColumn(), state);
        page.verifyIsOpenInNewWindowButtonExist(state);
    }
}
