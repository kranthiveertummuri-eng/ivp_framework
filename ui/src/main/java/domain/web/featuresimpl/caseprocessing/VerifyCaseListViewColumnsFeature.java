package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import java.util.List;

public class VerifyCaseListViewColumnsFeature extends CaseItemRecordBasePage implements Feature {

    ItemsCategory itemsCategory;
    List<String> expectedColumns;

    public VerifyCaseListViewColumnsFeature(ItemsCategory itemsCategory, List<String> expectedColumns) {
        this.itemsCategory = itemsCategory;
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {
        openCaseListView(itemsCategory);
    }

    @Override
    public void execute() {
        IInboxItemsPage caseItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        caseItemsPage.verifyColumns(expectedColumns);
    }
}
