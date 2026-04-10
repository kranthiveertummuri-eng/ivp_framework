package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.BulkPrintWarningOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyIntakePrintPopupFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isPCEnabled;
    private boolean isPCSelected;

    public VerifyIntakePrintPopupFeature(boolean isPCEnabled, boolean isPCSelected) {
        this.isPCEnabled = isPCEnabled;
        this.isPCSelected = isPCSelected;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.clickMultipleIntakeItem(10).pageHeader()
                .clickBulkPrint()
                .verifyPopupOpen(true)
                .isPIICheckboxSelected(isPCSelected)
                .isPIICheckboxEnabled(isPCEnabled)
                .generate();
        page.verifyToasterTitle("Success!");
        //page.verifyToasterMessage("Bulk Print for Intake Submitted Sucessfully");

        page.pageHeader().openCategory(ItemsCategory.GENERAL.getCategory());
        waitForHTML();

        page.clickIntakeItemColumn().clickMultipleIntakeItem(1).pageHeader().clickBulkPrint().verifyPopupOpen(true).isPIICheckboxSelected(isPCSelected)
                .isPIICheckboxEnabled(isPCEnabled).cancel();

        page.pageHeader().openCategory(ItemsCategory.GENERAL.getCategory());
        waitForHTML();

        page.clickIntakeItemColumn().clickMultipleIntakeItem(11).pageHeader().clickBulkPrint();

        new BulkPrintWarningOverlay().verifyPopupOpen(true).verifySubHeaderDisplayed("Bulk printing is limited to only 10 records at a time\nOK").okButton();
    }
}