package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class BulkPrintWarningOverlay extends AbstractOverlay implements IBulkPrintWarningOverlay {

    private final SelenideElement parent = $$("h2").find(exactText("Warning"))
            .$x(".//ancestor::div[contains(@class, 'slds-modal__container')]"),
            okBtn = parent.$$("button").find(exactText("OK")),
            crossBtn = parent.$$("button").find(exactText("Close")),
            cancelBtn = parent.$$("button").find(exactText("Cancel")),
            subHeaderSelectRecord = parent.$x(".//div[text()='Please select one or more records to bulk print']|//div[text()='Please select one or more record to bulk print']");

    @Override
    public IBulkPrintWarningOverlay okButton() {
        okBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }

    @Override
    public IBulkPrintWarningOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }

    @Override
    public IBulkPrintWarningOverlay verifySubHeaderDisplayed(String text) {
        verifyElementDisplayed(parent.$$x(".//div").find(exactText(text)), true);
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }

    @Override
    public IBulkPrintWarningOverlay verifySubHeaderSelectRecordDisplayed() {
        verifyElementDisplayed(subHeaderSelectRecord, true);
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }

    @Override
    public IBulkPrintWarningOverlay cancel() {
        cancelBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }

    @Override
    public IBulkPrintWarningOverlay crossButton() {
        crossBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedBulkPrintWarningOverlay();
    }
}