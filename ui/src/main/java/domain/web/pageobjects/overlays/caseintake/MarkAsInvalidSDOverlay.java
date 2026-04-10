package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class MarkAsInvalidSDOverlay implements IMarkAsInvalidSDOverlay {
    SelenideElement parent = $$x(".//h2").find(Condition.or("parent", exactText("Invalid SD Justification"),
            exactText("Valid SD Justification"), exactText("Marked as Invalid"), exactText("Mark as Invalid"))).$x(".//ancestor::section[1]"),
            invalidDropdown = parent.$x(".//label[text()='Invalid Justification']//following-sibling::div//button"),
            invalidOtherComment = parent.$x(".//label[text() = 'Invalid Justification' or text() = 'Valid justification']//ancestor::div[contains(@class, 'slds-modal__content')]//input"),
            warningOtherMessage = parent.$x(".//lightning-formatted-text[@class = 'error-message' and text() = 'Invalid SD Justification Other Reason is required']"),
            inboxErrorMessage = parent.$x(".//div[text() = 'Complete this field.']"),
            warningDropdownMessage = parent.$x(".//*[@class = 'error-message' and text() = 'You need the reason for marking the record Invalid']"),
            warningValidMessage = parent.$x(".//div[@part = 'help-text'  and text() = '" + UIStrings.COMPLETE_THIS_FIELD_ERROR + "']");

    @Override
    public IInboxItemRecordPage save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifySaveBtnVisible() {
        verifyElementDisplayed(getButtonByName(parent, SAVE), true);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyCancelBtnVisible() {
        verifyElementDisplayed(getButtonByName(parent, CANCEL), true);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay selectInvalidReason(String reason) {
        invalidDropdown.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        invalidDropdown.$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span[text()='" + reason + "']").scrollIntoView(true).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return this;
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyWarningOtherMessage() {
        warningOtherMessage.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyPopupOpen() {
        parent.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyDropdown() {
        invalidDropdown.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay populateComment(String comment) {
        invalidOtherComment.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(comment);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyWarningDropdownMessage() {
        warningDropdownMessage.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyWarningValidMessage() {
        inboxErrorMessage.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

    @Override
    public IMarkAsInvalidSDOverlay verifyInboxErrorMessage() {
        inboxErrorMessage.shouldBe(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
    }

}