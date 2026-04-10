package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class VerifyIntakeListViewColumnsFeature extends IntakeRecordBaseFeature implements Feature {

    private String itemsCategory;
    private List<String> expectedColumns;

    public VerifyIntakeListViewColumnsFeature(ItemsCategory category, List<String> expectedColumns) {
        this.itemsCategory = category.getCategory();
        this.expectedColumns = expectedColumns;
    }

    public VerifyIntakeListViewColumnsFeature(String category, List<String> expectedColumns) {
        this.itemsCategory = category;
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {
        openIntakeListView(itemsCategory);
    }

    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        inboxItemsPage.verifyColumns(expectedColumns);
    }
}
