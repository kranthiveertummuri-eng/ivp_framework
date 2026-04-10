package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import utils.JavaScriptFunction;

import java.util.Calendar;

public class GenerateCaseBulkPrintFeature extends CaseItemRecordBasePage implements Feature {

    private IInboxItemsPage page = new InboxItemsPage();
    private boolean selectPII;
    private boolean selectUnblinded;
    private int noOfRecordToSelect;
    ICasePrintOverlay casePrintOverlay = new CasePrintOverlay();
    private int year = Calendar.getInstance().get(Calendar.YEAR);
    private String searchTerm = String.valueOf(year).substring(0, 2) + "-" + String.valueOf(year).substring(2, 4) + "-*-IQVIA*";


    public GenerateCaseBulkPrintFeature(int noOfRecordToSelect, boolean selectPII, boolean selectUnblinded) {
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
        this.noOfRecordToSelect = noOfRecordToSelect;
    }

    public GenerateCaseBulkPrintFeature(String searchTerm, int noOfRecordToSelect, boolean selectPII, boolean selectUnblinded) {
        this.searchTerm=searchTerm;
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
        this.noOfRecordToSelect = noOfRecordToSelect;
    }
    @Override
    public void init() {
        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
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

        page.clickMultipleCaseItem(noOfRecordToSelect);
        page.pageHeader().clickBulkPrint();

        casePrintOverlay.verifyPopupOpen(true);

        if (!selectPII) {
            casePrintOverlay.selectPIICheckbox();
        }
        if (!selectUnblinded) {
            casePrintOverlay.selectUnblindedCheckbox();
        }
        casePrintOverlay.generate();
        verifyToasterTitle("Success");
        verifyToasterMessage("Bulk Print Job Submitted");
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
