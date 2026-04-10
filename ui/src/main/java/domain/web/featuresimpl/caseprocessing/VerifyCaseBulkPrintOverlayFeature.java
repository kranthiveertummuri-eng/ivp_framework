package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import java.util.Calendar;
import java.util.stream.IntStream;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyCaseBulkPrintOverlayFeature extends CaseItemRecordBasePage implements Feature {

    private int noOfRecordToSelect;
    private IInboxItemsPage page = new InboxItemsPage();
    private int year = Calendar.getInstance().get(Calendar.YEAR);
    private String searchTerm = String.valueOf(year).substring(0, 2) + "-" + String.valueOf(year).substring(2, 4) + "-*-IQVIA*";

    public VerifyCaseBulkPrintOverlayFeature(int noOfRecordToSelect) {
        this.noOfRecordToSelect = noOfRecordToSelect;
    }

    public VerifyCaseBulkPrintOverlayFeature(String searchTerm, int noOfRecordToSelect) {
        this.searchTerm=searchTerm;
        this.noOfRecordToSelect = noOfRecordToSelect;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
    }

    @Override
    public void execute() {
        if (!searchTerm.isEmpty()) {
            page.pageHeader().search(searchTerm);
            IntStream.rangeClosed(1, 3).forEach((el) -> page.clickIntakeItemColumn());
        }
        page.pageHeader().sortCaseItemColumnInDescOrder().clickMultipleCaseItem(noOfRecordToSelect);
        page.pageHeader().verifyBulkPrintBtnDisplayed(true)
                .clickBulkPrint();

        new CasePrintOverlay().verifyPopupOpen(true)
                .verifySubHeaderDisplayed()
                .isUnblindedCheckboxEnabled(true)
                .isUnblindedCheckboxSelected(true)
                .isPIICheckboxSelected(true)
                .isPIICheckboxEnabled(true)
                .selectPIICheckbox()
                .selectUnblindedCheckbox()
                .isPIICheckboxSelected(false)
                .isUnblindedCheckboxSelected(false)
                .verifyPopupOpen(true)
                .cancel();
        waitForHTML();
        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
        page.pageHeader().sortCaseItemColumnInDescOrder().clickMultipleCaseItem(noOfRecordToSelect);
        page.pageHeader().verifyBulkPrintBtnDisplayed(true).clickBulkPrint();
        new CasePrintOverlay().verifyPopupOpen(true)
                .isPIICheckboxSelected(true)
                .isUnblindedCheckboxSelected(true)
                .verifyPIITooltip()
                .verifyUnblindedTooltip()
                .cancel();
    }
}