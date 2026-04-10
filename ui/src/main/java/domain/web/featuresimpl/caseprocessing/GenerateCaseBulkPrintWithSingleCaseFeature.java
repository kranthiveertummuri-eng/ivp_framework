package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.FeatureContext;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class GenerateCaseBulkPrintWithSingleCaseFeature extends CaseItemRecordBasePage implements Feature {

    private IInboxItemsPage page = new InboxItemsPage();
    private boolean selectPII;
    private boolean selectUnblinded;
    InboxComponentModel model;
    ICasePrintOverlay casePrintOverlay = new CasePrintOverlay();


    public GenerateCaseBulkPrintWithSingleCaseFeature(InboxComponentModel model, boolean selectPII, boolean selectUnblinded) {
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
        this.model = model;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.AUTOMATION);
    }

    @Override
    public void execute() {
        Selenide.refresh();
        waitForHTML();
        page.pageHeader().search(model.getCaseItem());
        page.pageHeader().sortCaseItemColumnInDescOrder();
        new TableFeature(model).selectRow();
        FeatureContext.addObjectToContext(FeatureContext.Entity.SELECTED_ITEMS, model.getCaseNumber());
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
        verifyToasterMessage("Bulk Print Job Submitted Successfully");
    }
}
