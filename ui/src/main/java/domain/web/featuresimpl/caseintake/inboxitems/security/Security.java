package domain.web.featuresimpl.caseintake.inboxitems.security;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class Security extends InboxItemBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemsPage page;
    private TableFeature tableFeature;

    public Security(InboxComponentModel model) {
        this.model = model;
        this.tableFeature = new TableFeature(model);
    }

    @Override
    public void init() {
        page = openInboxItemsPage(ItemsCategory.ALL);
    }

    @Override
    public void execute() {
        tableFeature.verifyRow();
        tableFeature.openItem()
                .recordPageHeader()
                .changeOwner()
                .verifyUsers(List.of());
    }
}
