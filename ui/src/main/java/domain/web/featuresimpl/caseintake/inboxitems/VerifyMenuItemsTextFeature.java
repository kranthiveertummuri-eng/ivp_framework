package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

public class VerifyMenuItemsTextFeature extends InboxItemBaseFeature implements Feature {

    private ItemsCategory itemsCategory;
    private IInboxItemsPage page;

    public VerifyMenuItemsTextFeature(ItemsCategory itemsCategory) {
        this.itemsCategory = itemsCategory;
    }

    @Override
    public void init() {
        page=openInboxItemsPage(itemsCategory);

    }
    @Override
    public void execute() {
        page.pageHeader().clickSelectListView()
                .verifyTableText()
                .verifyKanbanText();
    }
}
