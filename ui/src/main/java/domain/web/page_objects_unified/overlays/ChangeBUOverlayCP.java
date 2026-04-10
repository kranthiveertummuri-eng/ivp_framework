package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.openqa.selenium.By;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;

public class ChangeBUOverlayCP implements IChangeBUOverlayCP {
    private final SelenideElement parent = $x(".//div[@class = 'modal-container slds-modal__container']");
    private final SelenideElement changeBUButton = parent.$x(".//button[text()='" + UIStrings.CHANGE_BUSINESS_UNIT + "']");
    private final SelenideElement applyButton = parent.$x(".//button[text()='" + UIStrings.APPLY + "']");
    private final SelenideElement justificationErrorMessage = parent.$x(".//div[@data-help-message]");
    private final SelenideElement justificationInput = parent.$x(".//textarea");
    private final SelenideElement continueButton = parent.$x(".//button[text()='Continue']");
    private final SelenideElement applyBtnAlert = parent.$x(".//p");

    private By buNameRadioButton(String buName) {
        return By.xpath(".//table//tr[.//th//lightning-base-formatted-text = '" + buName + "']//lightning-primitive-cell-checkbox");
    }

    @Override
    public IChangeBUOverlayCP clickOnChangeBusinessUnitButton() {

        waitForHTML();
        changeBUButton.shouldHave(Condition.enabled).click();
        waitForHTML();
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public IChangeBUOverlayCP verifyApplyButtonEnabled(boolean isEnabled) {
        Condition condition = isEnabled ? Condition.enabled : Condition.disabled;
        applyButton.scrollIntoView(true);
        applyButton.shouldHave(condition, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public IChangeBUOverlayCP selectTargetBU(String targetBU) {
        parent.$(buNameRadioButton(targetBU)).shouldHave(Condition.enabled).click();
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public IChangeBUOverlayCP verifyJustificationErrorMessage(String message) {
        justificationErrorMessage.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public IChangeBUOverlayCP setJustificationMessage(String message) {
        justificationInput.sendKeys(message);
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public IChangeBUOverlayCP clickApply() {
        applyButton.shouldHave(Condition.enabled).click();
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }

    @Override
    public void clickContinue() {
        continueButton.shouldHave(Condition.enabled).click();
        Selenide.sleep(3000);
        waitForHTML();
    }

    @Override
    public IChangeBUOverlayCP verifyApplyButtonAlertMsg(String message) {
        applyBtnAlert.shouldHave(Condition.exactText(message));
        return UnifiedPageFactory.getChangeBUOverlayCP();
    }
}
