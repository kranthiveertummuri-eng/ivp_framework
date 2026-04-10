package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.BulkPrintWarningOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBulkPrintFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isPCEnabled;
    private boolean isPCSelected;
    private boolean isGenerateReport;
    private int numberOfRecordToSelect;
    private IBulkPrintOverlay bulkPrintOverlay;

    public VerifyBulkPrintFeature(Integer numberOfRecordToSelect, boolean isPCEnabled, boolean isPCSelected, boolean isGenerateReport) {
        this.isPCEnabled = isPCEnabled;
        this.isPCSelected = isPCSelected;
        this.isGenerateReport = isGenerateReport;
        this.numberOfRecordToSelect = numberOfRecordToSelect;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        if (numberOfRecordToSelect <= 10 && numberOfRecordToSelect >= 1) {
            bulkPrintOverlay = page.clickMultipleIntakeItem(numberOfRecordToSelect).pageHeader()
                    .verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint()
                    .verifyPopupOpen(true)
                    .isPIICheckboxSelected(isPCSelected)
                    .isPIICheckboxEnabled(isPCEnabled);
            if (isGenerateReport) {
                bulkPrintOverlay.generate();
                waitForHTML();
                page.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
            } else {
                bulkPrintOverlay.cancel();
                waitForHTML();
                page.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
            }
        } else if (numberOfRecordToSelect > 10) {
            bulkPrintOverlay = page.clickMultipleIntakeItem(numberOfRecordToSelect).pageHeader()
                    .verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint();
            new BulkPrintWarningOverlay().verifyPopupOpen(true).verifySubHeaderDisplayed("Bulk printing is limited to only 10 records at a time OK")
                    .crossButton();
            page.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
        } else if (numberOfRecordToSelect < 1) {
            bulkPrintOverlay = page.clickMultipleIntakeItem(numberOfRecordToSelect).pageHeader()
                    .verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint();
            new BulkPrintWarningOverlay().verifyPopupOpen(true).verifySubHeaderSelectRecordDisplayed()
                    .crossButton();
            page.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
        }

    }
}