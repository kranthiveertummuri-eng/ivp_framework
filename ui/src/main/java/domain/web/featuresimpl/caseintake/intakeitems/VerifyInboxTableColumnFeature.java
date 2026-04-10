package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class VerifyInboxTableColumnFeature extends IntakeRecordBaseFeature implements Feature {

    List<String> columnList;
    private final ItemsCategory listViewCategory;

    public VerifyInboxTableColumnFeature(List<String> columnList, ItemsCategory listViewCategory) {
        this.columnList = columnList;
        this.listViewCategory = listViewCategory;
    }

    @Override
    public void init() {
        ;
    }

    @Override
    public void execute() {
        new GlobalHeader().closeAllTabs();

        IInboxItemsPage inboxItemsPage = new NavigationMenu()
                .openInboxItem()
                .pageHeader()
                .openCategory(listViewCategory.getCategory());
        inboxItemsPage.verifyInboxColumns(columnList);
        inboxItemsPage.verifyIntakeItemsCheckBox();
    }
}