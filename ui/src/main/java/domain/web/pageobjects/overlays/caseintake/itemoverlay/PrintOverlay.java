package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class PrintOverlay extends AbstractOverlay implements IPrintOverlay {

    private final SelenideElement parent = $$("h2").find(exactText("Print Options")).closest(".slds-modal__container"),
            cancelBtn = parent.$$("button").find(exactText("Cancel")),
            saveBtn = parent.$$("button").find(exactText("Save")),
            generateBtn = parent.$$("button").find(exactText("Generate")),
            subHeader = parent.$x(".//label[text() = 'Are you sure you want to print?']"),
            checkboxPII = parent.$x(".//span[text() = 'Protect Confidentiality']/../..//input[@name = 'piiCheckbox']");

    @Override
    public IPrintOverlay cancel() {
        cancelBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IPrintOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IPrintOverlay verifySubHeaderDisplayed() {
        verifyElementDisplayed(subHeader, true);
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IPrintOverlay isPIICheckboxSelected(boolean isSelected) {
        verifyCheckboxChecked(checkboxPII, isSelected);
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IPrintOverlay selectPIICheckbox() {
        checkboxPII.execute(jsClick());
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IPrintOverlay generate() {
        generateBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }

    @Override
    public IPrintOverlay isPIICheckboxEnabled(boolean isSelected) {
        verifyElementEnabled(checkboxPII, isSelected);
        return CaseIntakePageFactory.getWrappedPrintOverlay();
    }
}

