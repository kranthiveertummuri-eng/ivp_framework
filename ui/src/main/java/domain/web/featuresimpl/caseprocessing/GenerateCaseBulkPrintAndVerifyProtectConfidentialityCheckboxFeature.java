package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import utils.JavaScriptFunction;

import java.util.Calendar;

public class GenerateCaseBulkPrintAndVerifyProtectConfidentialityCheckboxFeature extends CaseItemRecordBasePage implements Feature {

    private IInboxItemsPage page = new InboxItemsPage();
    ICasePrintOverlay casePrintOverlay = CaseIntakePageFactory.getWrappedCasePrintOverlay();
    private final String searchTerm;
    private final int noOfRecordToSelect;

    public GenerateCaseBulkPrintAndVerifyProtectConfidentialityCheckboxFeature(String searchTerm, int noOfRecordToSelect) {
        this.searchTerm = searchTerm;
        this.noOfRecordToSelect = noOfRecordToSelect;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.AUTOMATION);
    }

    @Override
    public void execute() {
        page.pageHeader()
                .search(searchTerm);
        JavaScriptFunction.waitForHTML();
        page.pageHeader().sortCaseItemColumnInDescOrder();

        if (page.getItemsCount() < noOfRecordToSelect) {
            sortCaseListUntilRecordsSizeAtLeast(noOfRecordToSelect);
        }

        page.clickMultipleCaseItemNew(noOfRecordToSelect);
        page.pageHeader()
                .verifyBulkPrintBtnDisplayed(true)
                .clickBulkPrint();
        casePrintOverlay.verifyPopupOpen(true);
        casePrintOverlay.isPIICheckboxEnabled(true);
        casePrintOverlay.isPIICheckboxSelected(true);
        casePrintOverlay.selectPIICheckbox();
        casePrintOverlay.isPIICheckboxSelected(false);
        casePrintOverlay.generate();
        verifyToasterTitle(UIStrings.SUCCESS);
    }

    private void sortCaseListUntilRecordsSizeAtLeast(int size) {
        int attempts = 3;
        while (attempts > 0 && page.getItemsCount() < size) {
            JavaScriptFunction.waitForHTML();
            if (page.getItemsCount() < size) {
                page.pageHeader().sortCaseItemColumnInDescOrder();
                JavaScriptFunction.waitForHTML();
            }
            if (page.getItemsCount() < size) {
                page.pageHeader().sortCaseItemColumnInAscOrder();
                JavaScriptFunction.waitForHTML();
            }
            attempts--;
        }
    }
}
