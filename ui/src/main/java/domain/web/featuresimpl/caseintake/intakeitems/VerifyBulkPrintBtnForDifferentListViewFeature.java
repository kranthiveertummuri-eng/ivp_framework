package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

public class VerifyBulkPrintBtnForDifferentListViewFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isChkBoxChecked;
    private boolean isBulkPrintBtnEnabled;

    public VerifyBulkPrintBtnForDifferentListViewFeature(boolean isChkBoxChecked, boolean isBulkPrintBtnEnabled) {
        this.isBulkPrintBtnEnabled = isBulkPrintBtnEnabled;
        this.isChkBoxChecked = isChkBoxChecked;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked).pageHeader()
                .verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openIntakeListView(ItemsCategory.MY)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

      /*  openIntakeListView(ItemsCategory.ARCHIVED)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);*/

        openIntakeListView(ItemsCategory.COMPLETED)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

      /*  openIntakeListView(ItemsCategory.ASSIGNED)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);*/

        openIntakeListView(ItemsCategory.RECENTLY_VIEWED)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);
        /*
        page.pageHeader().createCategory().create("TEST_CATEGORY_AUTOMATION");
        openIntakeListView(ItemsCategory.CUSTOM_CATEGORY)
                .verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);
        page.pageHeader().deleteCategory();
        */

    }
}