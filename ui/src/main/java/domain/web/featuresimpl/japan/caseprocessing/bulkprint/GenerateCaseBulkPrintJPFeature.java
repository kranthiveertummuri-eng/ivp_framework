package domain.web.featuresimpl.japan.caseprocessing.bulkprint;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import utils.JavaScriptFunction;

import java.util.Calendar;

public class GenerateCaseBulkPrintJPFeature extends CaseItemRecordBasePage implements Feature {

    private IInboxItemsPage page = new InboxItemsPage();
    private boolean selectPII;
    private boolean selectUnblinded;
    private int noOfRecordToSelect;
    ICasePrintOverlay casePrintOverlay = CaseIntakePageFactory.getWrappedCasePrintJPOverlay();


    public GenerateCaseBulkPrintJPFeature(int noOfRecordToSelect, boolean selectPII, boolean selectUnblinded) {
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
        this.noOfRecordToSelect = noOfRecordToSelect;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        Calendar calendar = Calendar.getInstance();
        page.pageHeader()
                .search(calendar.get(Calendar.YEAR) + "IVP*");
        JavaScriptFunction.waitForHTML();
        sortCaseListUntilRecordsSizeAtLeast(noOfRecordToSelect);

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
        verifyToasterTitle("成功");
        verifyToasterMessage("一括印刷ジョブが正常に送信されました");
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
