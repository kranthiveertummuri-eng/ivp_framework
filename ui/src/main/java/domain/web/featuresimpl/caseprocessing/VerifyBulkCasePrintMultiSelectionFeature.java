package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.BulkPrintWarningOverlay;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBulkCasePrintMultiSelectionFeature extends CaseItemRecordBasePage implements Feature {

    private boolean isGenerateReport;
    private int numberOfRecordToSelect;
    ICasePrintOverlay casePrintOverlay = new CasePrintOverlay();
    private IInboxItemsPage inboxItemPage = new InboxItemsPage();

    public VerifyBulkCasePrintMultiSelectionFeature(Integer numberOfRecordToSelect, boolean isGenerateReport) {
        this.isGenerateReport = isGenerateReport;
        this.numberOfRecordToSelect = numberOfRecordToSelect;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
    }

    @Override
    public void execute() {
        if (numberOfRecordToSelect <= 10 && numberOfRecordToSelect >= 1) {
            inboxItemPage.pageHeader().sortCaseItemColumnInDescOrder().clickMultipleCaseItem(numberOfRecordToSelect);
            inboxItemPage.pageHeader().verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint();

            casePrintOverlay.verifyPopupOpen(true)
                    .verifySubHeaderDisplayed()
                    .isUnblindedCheckboxEnabled(true)
                    .isUnblindedCheckboxSelected(true)
                    .isPIICheckboxSelected(true)
                    .isPIICheckboxEnabled(true)
                    .cancel();
                    //.recordPageHeader();

            waitForHTML();
            openCaseListView(ItemsCategory.RECENTLY_VIEWED);
            inboxItemPage.pageHeader().sortCaseItemColumnInDescOrder().clickMultipleCaseItem(numberOfRecordToSelect);
            inboxItemPage.pageHeader().clickBulkPrint();
            casePrintOverlay.verifyPopupOpen(true);

            if (isGenerateReport) {
                casePrintOverlay.generate();
                waitForHTML();
                inboxItemPage.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
            } else {
                casePrintOverlay.cancel();
                waitForHTML();
                inboxItemPage.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
            }
        } else if (numberOfRecordToSelect > 10) {
            inboxItemPage.pageHeader().sortCaseItemColumnInDescOrder().clickMultipleCaseItem(numberOfRecordToSelect);
            inboxItemPage.pageHeader().verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint();
            new BulkPrintWarningOverlay().verifyPopupOpen(true).verifySubHeaderDisplayed("Bulk printing is limited to only 10 records at a time")
                    .crossButton();
            inboxItemPage.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
        } else if (numberOfRecordToSelect < 1) {
            inboxItemPage.pageHeader().verifyBulkPrintBtnDisplayed(true)
                    .clickBulkPrint();
            new BulkPrintWarningOverlay().verifyPopupOpen(true).verifySubHeaderSelectRecordDisplayed()
                    .crossButton();
            inboxItemPage.pageHeader().verifySelectedListView(ItemsCategory.RECENTLY_VIEWED.getCategory(), true);
        }

    }
}