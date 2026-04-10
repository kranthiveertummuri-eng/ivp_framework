package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CasePrintOverlay extends AbstractOverlay implements ICasePrintOverlay {

    private final SelenideElement parent = $$("h2").find(exactText("Case Print")).closest(".slds-modal__container"),
            cancelBtn = parent.$$("button").find(exactText("Cancel")),
            saveBtn = parent.$$("button").find(exactText("Save")),
            generateBtn = parent.$$("button").find(exactText("Generate")),
            subHeader = parent.$x(".//label[text() = 'Are you sure you want to print?']"),
            protectConfidentialityCheckbox = parent.$x(".//span[text() = 'Protect Confidentiality']/../span[contains(@class, 'checkbox')]"),
            unblindedCheckbox = parent.$x(".//span[text() = 'Protect Unblinded Information']/..//span[contains(@class, 'checkbox')]"),
            PIITooltipButton = $x(".//label[.//span[text() = 'Protect Confidentiality']]/..//button"),
            unblindedTooltipButton = parent.$x(".//label[.//span[text() = 'Protect Unblinded Information']]/..//button"),
            PIITooltipValue = $x(".//div[text() = 'Select to Protect PII']").parent(),
            unblindedTooltipValue = $x(".//div[text() = 'Select to Print Blinded Data']").parent();


    @Override
    public IIntakeItemRecordPage cancel() {
        cancelBtn.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveBtn.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICasePrintOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        waitForSpinnerToDisappear();
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay verifySubHeaderDisplayed() {
        verifyElementDisplayed(subHeader, true);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay isPIICheckboxSelected(boolean isSelected) {
        verifyCheckboxChecked(protectConfidentialityCheckbox, isSelected);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay isUnblindingCheckboxDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(unblindedCheckbox, isDisplayed);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay isPIICheckboxEnabled(boolean isSelected) {
        verifyElementEnabled(protectConfidentialityCheckbox, isSelected);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay selectPIICheckbox() {
        protectConfidentialityCheckbox.execute(jsClick());
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay generate() {
        generateBtn.execute(jsClick());
        return this;
    }

    @Override
    public ICasePrintOverlay isUnblindedCheckboxSelected(boolean isSelected) {
        verifyCheckboxChecked(unblindedCheckbox, isSelected);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay isUnblindedCheckboxEnabled(boolean isSelected) {
        verifyElementEnabled(unblindedCheckbox, isSelected);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay selectUnblindedCheckbox() {
        unblindedCheckbox.execute(jsClick());
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay verifyPIITooltip() {
        PIITooltipValue.shouldNotBe(visible);
        PIITooltipButton.hover();
        PIITooltipValue.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }

    @Override
    public ICasePrintOverlay verifyUnblindedTooltip() {
        unblindedTooltipValue.shouldNotBe(visible);
        unblindedTooltipButton.hover();
        unblindedTooltipValue.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedCasePrintOverlay();
    }
}

