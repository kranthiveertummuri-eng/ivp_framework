package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import data.enums.caseintake.Button;
import data.enums.salesforce.SfAppName;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TestContext;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;

import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ChangeBUOverlay implements IChangeBUOverlay {
    private final SelenideElement parent = Selenide.$x("//*[@role='dialog'][.//header//text() = '" + UIStrings.SELECT_OPTION+ "' or .//header//text() = '" + UIStrings.BUSINESS_UNIT_ASSIGNMENT + "' or .//header//text() = '" + UIStrings.ASSIGN_BACK_TO_THE_CURRENT_BUSINESS_UNI + "']");
    private final SelenideElement selectOptionHeader = Selenide.$x("//*[@role='dialog'][.//header//text() = '" + UIStrings.SELECT_OPTION + "']");
    private final SelenideElement changeBUButton = parent.$x(".//button[text()='" + UIStrings.CHANGE_BUSINESS_UNIT + "']");
    private final SelenideElement applyButton = parent.$x(".//button[text()='" + UIStrings.APPLY + "']");
    private final SelenideElement justificationErrorMessage = parent.$x(".//div[@data-help-message]");
    private final SelenideElement warningMessage = $x(".//section[@role='dialog']//p");
    private final SelenideElement justificationInput = parent.$x(".//textarea");
    private final SelenideElement continueButton = parent.$x(".//button[text()='Continue']");
    private final SelenideElement applyBtnAlert = parent.$x(".//p");
    private final SelenideElement selectTargetBUFromTheListParent = parent.$x(".//lightning-layout-item[.//text() = '" + UIStrings.ENTER_JUSTIFICATION + "']");
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    private final SelenideElement autoCalculateButton = $x(".//button[text()='" + UIStrings.AUTO_CALCULATE_TARGET_BU + "']");
    private final SelenideElement cancelButton = parent.$x(".//button[text()='Cancel']");

    private By buNameRadioButton(String buName) {
        return By.xpath(".//table//tr[.//th//lightning-base-formatted-text = '" + buName + "']//lightning-primitive-cell-checkbox");
    }

    @Override
    public IChangeBUOverlay clickOnChangeBusinessUnitButton() {
        if (TestContext.getSfApp().equals(SfAppName.CASE_PROCESSING)) {
            changeBUButton.shouldHave(Condition.enabled).click();
        } else {
            changeBUButton.shouldHave(Condition.enabled).execute(JavaScriptFunction.jsClick());
        }
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyApplyButtonEnabled(boolean isEnabled) {
        Condition condition = isEnabled ? Condition.enabled : Condition.disabled;
        applyButton.shouldHave(condition, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay selectTargetBU(String targetBU) {
        parent.$(buNameRadioButton(targetBU)).shouldHave(Condition.enabled).click();
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyJustificationErrorMessage(String message) {
        justificationErrorMessage.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyDialogWarningMessage(String message) {
        warningMessage.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay setJustificationMessage(String message) {
        justificationInput.sendKeys(message);
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay clickApply() {
        if (TestContext.getSfApp().equals(SfAppName.CASE_PROCESSING)) {
            applyButton.shouldHave(Condition.enabled).click();
        } else {
            applyButton.shouldHave(Condition.enabled).execute(JavaScriptFunction.jsClick());
        }
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public void clickContinue() {
        if (TestContext.getSfApp().equals(SfAppName.CASE_PROCESSING)) {
            continueButton.shouldHave(Condition.enabled).click();
        } else {
            continueButton.shouldHave(Condition.enabled).execute(JavaScriptFunction.jsClick());
        }
    }

    @Override
    public IChangeBUOverlay verifyApplyButtonAlertMsg(String message) {
        applyBtnAlert.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyCurrentBU(String expectedBU) {
        TimeUtils.tryWaitUntil(()->overlaysComponent.getInputFieldValue(UIStrings.CURRENT_BUSINESS_UNIT).equals(expectedBU));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(UIStrings.CURRENT_BUSINESS_UNIT), expectedBU, "Current Business Unit does not match");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyIfCurrentBUFieldIsEnabled(boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()->overlaysComponent.checkIfInputFieldIsEnabled(UIStrings.CURRENT_BUSINESS_UNIT) == shouldBeEnabled);
        Assert.assertEquals(overlaysComponent.checkIfInputFieldIsEnabled(UIStrings.CURRENT_BUSINESS_UNIT), shouldBeEnabled, "'Current Business Unit' enabled exists does not match");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyThatSelectTargetBusinessUnitFromTheListIsPresent() {
        TimeUtils.tryWaitUntil(()->selectTargetBUFromTheListParent.exists());
        Assert.assertTrue(selectTargetBUFromTheListParent.exists(), "'Select Target Business Unit from the list' exists does not match");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyThatEnterJustificationTextAreaIsEnabled() {
        TimeUtils.tryWaitUntil(()->overlaysComponent.checkIfTextAreaFieldIsEnabled(UIStrings.ENTER_JUSTIFICATION) == true);
        Assert.assertEquals(overlaysComponent.checkIfTextAreaFieldIsEnabled(UIStrings.ENTER_JUSTIFICATION), true, "'Select Target Business Unit from the list' exists does not match");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyThatButtonsArePresent(List<String> buttonNames) {
        for (String buttonName: buttonNames) {
            Assert.assertTrue(overlaysComponent.checkIfButtonExists(buttonName), buttonName + " button is not present");
        }
        return UnifiedPageFactory.getChangeBUOverlay();
    }
    @Override
    public IChangeBUOverlay verifyIfSelectOptionModalIsOpened(boolean shouldBePresent) {
        selectOptionHeader.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getChangeBUOverlay();
    }
    @Override
    public IChangeBUOverlay clickOnAssignBackToTheCurrentBU() {
        overlaysComponent.clickButton(Button.ASSIGN_BACK_TO_THE_CURRENT_BUSINESS_UNIT.getName());
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay clickOnAssignBackToQueue() {
        overlaysComponent.clickButton(Button.ASSIGN_BACK_TO_THE_QUEUE.getName());
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyIfAssignBackToTheCurrentBUIsEnabled(boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()->overlaysComponent.checkIfButtonIsEnabled(Button.ASSIGN_BACK_TO_THE_CURRENT_BUSINESS_UNIT.getName()) == shouldBeEnabled);
        Assert.assertEquals(overlaysComponent.checkIfButtonIsEnabled(Button.ASSIGN_BACK_TO_THE_CURRENT_BUSINESS_UNIT.getName()), shouldBeEnabled, "Assign Back To The Current BU button state is not as expected");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay clickAutoCalculateTargetBU() {
        autoCalculateButton.shouldBe(Condition.visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyAutoCalculateButtonAlertMsg(String message) {
        applyBtnAlert.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay clickCancel() {
        if (TestContext.getSfApp().equals(SfAppName.CASE_PROCESSING)) {
            cancelButton.shouldHave(Condition.enabled).click();
        } else {
            cancelButton.shouldHave(Condition.enabled).execute(JavaScriptFunction.jsClick());
        }
        return UnifiedPageFactory.getChangeBUOverlay();
    }

    @Override
    public IChangeBUOverlay verifyJustificationMessage(String message) {
        ;
        Assert.assertEquals(justificationInput.getAttribute("value"), message, "Expected Justification text not found.");
        return UnifiedPageFactory.getChangeBUOverlay();
    }

}
