package domain.web.pageobjects.japan.overlays.caseintake.formpreview.print;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class BulkPrintJPOverlay extends AbstractOverlay implements IBulkPrintOverlay {

    private final SelenideElement parent = $$("h2").find(exactText("印刷オプション")).closest(".slds-modal__container"),
            cancelBtn = parent.$$("button").find(exactText("キャンセル")),
            generateBtn = parent.$$("button").find(exactText("作成")),
            subHeader = parent.$x("//div[text()='Bulk printing is limited to only 10 records at a time']"),
            checkboxPII = parent.$x(".//span[text() = '機密性の保護' or text()='機密保護']/../..//input[@name = 'piiCheckbox']");

    @Override
    public IBulkPrintOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(parent, isDisplayed);
        return this;
    }

    @Override
    public IBulkPrintOverlay verifySubHeaderDisplayed() {
        verifyElementDisplayed(subHeader, true);
        return this;
    }

    @Override
    public IBulkPrintOverlay isPIICheckboxSelected(boolean isSelected) {
        verifyCheckboxChecked(checkboxPII, isSelected);
        return this;
    }

    @Override
    public IBulkPrintOverlay isPIICheckboxEnabled(boolean isSelected) {
        verifyElementEnabled(checkboxPII, isSelected);
        return this;
    }

    @Override
    public IBulkPrintOverlay cancel() {
        cancelBtn.execute(jsClick());
        return this;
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