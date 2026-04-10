package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;


public class InboxItemBaseFeature {
    private IGlobalHeader globalHeader = CaseIntakePageFactory.getWrappedGlobalHeader();

    public IInboxItemsPage openInboxItemsPage(ItemsCategory category) {

        new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(category.getCategory());

        globalHeader.closeAllTabs();

        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    public IInboxItemsPage openInboxItemsPage(String category) {

        new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(category);

        globalHeader.closeAllTabs();

        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    public IInboxItemsPage openInboxItemsPage(ItemsCategory category, InboxComponentModel model) {
        TableFeature tableFeature = new TableFeature(model);
        globalHeader.closeAllTabs(model.getInboxItem());

        new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(category.getCategory());
        tableFeature.searchRecord(model.getInboxItem());

        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}