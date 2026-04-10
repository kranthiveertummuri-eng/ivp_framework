package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class VerifyTasksListViewColumnsFeature extends IntakeRecordBaseFeature implements Feature {

    private ItemsCategory itemsCategory;
    private List<String> expectedColumns;

    public VerifyTasksListViewColumnsFeature(ItemsCategory itemsCategory, List<String> expectedColumns) {
        this.itemsCategory = itemsCategory;
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {
        new NavigationMenu()
                .openTasksItem()
                .pageHeader()
                .openCategory(itemsCategory.getCategory());
    }
    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        inboxItemsPage.verifyColumns(expectedColumns);
    }
}
