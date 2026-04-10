package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyInboxRowMissing extends InboxItemBaseFeature implements Feature {

    private final TableFeature tableFeature;
    private final InboxComponentModel model;
    private IInboxItemsPage inboxItemsPage;

    public VerifyInboxRowMissing(InboxComponentModel model) {
        this.tableFeature = new TableFeature(model);
        this.model = model;
    }

    @Override
    public void init() {
        inboxItemsPage = openInboxItemsPage(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        inboxItemsPage.pageHeader()
                .search(model.getInboxItem());
        tableFeature.verifyRowMissing();
    }
}