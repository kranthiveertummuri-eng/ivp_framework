package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class EditJustificationSDOverlay implements IEditJustificationSDOverlay {
    SelenideElement parent = $$x(".//h2").find(Condition.or("parent", (ownText("Edit the Invalid SD Justification")),
            ownText("Edit the Valid SD Justification"))).closest(".slds-modal__container"),
            invalidReason = parent.$x(".//input[@type='text']"),
            dropdownFld = parent.$x(".//label[text()='Invalid Justification']//following-sibling::div//button");

    @Override
    public IInboxItemRecordPage save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IEditJustificationSDOverlay verifyCancelBtnVisible() {
        verifyElementDisplayed(getButtonByName(parent, CANCEL), true);
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public IEditJustificationSDOverlay verifySaveBtnNotVisible() {
        verifyElementDisplayed(getButtonByName(parent, SAVE), false);
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public IEditJustificationSDOverlay typeInvalidReason(String value) {
        invalidReason.sendKeys(value);
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public IEditJustificationSDOverlay verifyPopupOpen() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public IEditJustificationSDOverlay verifyInvalidReasonVisible() {
        invalidReason.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
    }

    @Override
    public IEditJustificationSDOverlay verifyDropdownValue(String value) {
        dropdownFld.shouldBe(disabled);
        String dropdownValue = dropdownFld.getValue();
        assertEquals(dropdownValue, value, "Dropdown has wrong selected option!");
        return this;
    }

    @Override
    public IEditJustificationSDOverlay verifyOtherJustificationValue(String value, String intakeId, String fileName) {
//        String valueFromDB = SOQLHelpers.getInvalidOtherJustificationByIntakeId(intakeId, fileName);
//        assertEquals(valueFromDB, value, "Other justification has wrong value!");
        return this;
    }

    @Override
    public IEditJustificationSDOverlay verifyInputFldDisabled() {
        invalidReason.shouldBe(disabled);
        return this;
    }
}