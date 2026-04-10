package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

public class VerifyBulkCasePrintBtnForDifferentListViewFeature extends CaseItemRecordBasePage implements Feature {

    private InboxItemsPage page = new InboxItemsPage();
    private boolean isChkBoxChecked;
    private boolean isBulkPrintBtnEnabled;

    public VerifyBulkCasePrintBtnForDifferentListViewFeature(boolean isChkBoxChecked, boolean isBulkPrintBtnEnabled) {
        this.isBulkPrintBtnEnabled = isBulkPrintBtnEnabled;
        this.isChkBoxChecked = isChkBoxChecked;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked).pageHeader()
                .verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        /*
        openCaseListView(ItemsCategory.DATA_ENTRY_USER_GROUP);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.ALL_OPEN_CASES);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.FINALIZATION_USER_GROUP);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.MEDICAL_REVIEW_USER_GROUP);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.MY_CASES);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.MY_OPEN_CASES);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        openCaseListView(ItemsCategory.NOT_ASSIGNED);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);

        page.pageHeader().createCategory().create("TEST_CATEGORY_AUTOMATION");
        openCaseListView(ItemsCategory.CUSTOM_CATEGORY);
        page.verifyChkBoxForGivenIntakeItem(2, isChkBoxChecked)
                .pageHeader().verifyBulkPrintBtnDisplayed(isBulkPrintBtnEnabled);
        page.pageHeader().deleteCategory();
        */

    }
}