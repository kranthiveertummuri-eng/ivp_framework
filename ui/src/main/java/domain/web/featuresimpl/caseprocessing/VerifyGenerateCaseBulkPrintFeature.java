package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import utils.JavaScriptFunction;

import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyGenerateCaseBulkPrintFeature extends CaseItemRecordBasePage implements Feature {

    private IInboxItemsPage page = new InboxItemsPage();
    ICasePrintOverlay casePrintOverlay = CaseIntakePageFactory.getWrappedCasePrintOverlay();
    private final String searchTerm;
    private final int noOfRecordToSelect;

    private final boolean isPCSelected;

    public VerifyGenerateCaseBulkPrintFeature(String searchTerm, int noOfRecordToSelect, boolean isPCSelected) {
        this.searchTerm = searchTerm;
        this.noOfRecordToSelect = noOfRecordToSelect;
        this.isPCSelected = isPCSelected;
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
        if (!isPCSelected)
            casePrintOverlay.selectPIICheckbox();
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
