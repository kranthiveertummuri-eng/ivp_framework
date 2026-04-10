package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class BulkPrintOverlay extends AbstractOverlay implements IBulkPrintOverlay {

    private final SelenideElement parent = $$("h2").find(exactText(LocalizationUtils.translate("Print Options"))).closest(".slds-modal__container"),
            //okBtn = parent.$$("button").find(exactText("OK")),
            cancelBtn = parent.$$("button").find(exactText("Cancel")),
            generateBtn = parent.$$("button").find(exactText(LocalizationUtils.translate("Generate"))),
            subHeader = parent.$x("//div[text()='Bulk printing is limited to only 10 records at a time']"),
            checkboxPII = parent.$x(".//span[text() = '" + LocalizationUtils.translate("Protect Confidentiality") + "']/../..//input[@name = 'piiCheckbox']");

    @Override
    public IBulkPrintOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public IBulkPrintOverlay verifySubHeaderDisplayed() {
        verifyElementDisplayed(subHeader, true);
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public IBulkPrintOverlay isPIICheckboxSelected(boolean isSelected) {
        verifyCheckboxChecked(checkboxPII, isSelected);
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public IBulkPrintOverlay isPIICheckboxEnabled(boolean isSelected) {
        verifyElementEnabled(checkboxPII, isSelected);
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public IBulkPrintOverlay cancel() {
        cancelBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public IInboxItemsPage generate() {
        generateBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IBulkPrintOverlay clickPCCheckbox() {
        checkboxPII.execute(jsClick());
        return this;
    }

}