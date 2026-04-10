package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class VerifyInboxListViewColumnsFeature extends InboxItemBaseFeature implements Feature {

    private String itemsCategory;
    private List<String> expectedColumns;

    public VerifyInboxListViewColumnsFeature(ItemsCategory category, List<String> expectedColumns) {
        this.itemsCategory = category.getCategory();
        this.expectedColumns = expectedColumns;
    }

    public VerifyInboxListViewColumnsFeature(String category, List<String> expectedColumns) {
        this.itemsCategory = category;
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {
        openInboxItemsPage(itemsCategory);
    }

    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        inboxItemsPage.verifyColumns(expectedColumns);
    }
}
