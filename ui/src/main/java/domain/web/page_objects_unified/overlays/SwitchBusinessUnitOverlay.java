package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;
import utils.TimeUtils;

public class SwitchBusinessUnitOverlay implements ISwitchBusinessUnitOverlay {
    private SelenideElement parent = Selenide.$x(".//section[contains(@class, 'slds-fade-in-open')]");
    private SelenideElement warningMessage = parent.$x(".//p");
    private SelenideElement okButton = parent.$x(".//button[text()='" + Button.OK.getName() + "']");
    private SelenideElement cancelButton = parent.$x(".//button[text()='" + Button.CANCEL.getName() + "']");

    @Override
    public ISwitchBusinessUnitOverlay verifyWarningMessage(String value) {
        warningMessage.shouldHave(Condition.visible).shouldHave(Condition.exactText(value));
        return UnifiedPageFactory.getSwitchBusinessUnitOverlay();
    }

    @Override
    public ISwitchBusinessUnitOverlay verifyOKAndCancelButtonsPresent() {
        okButton.shouldHave(Condition.visible);
        cancelButton.shouldHave(Condition.visible);
        return UnifiedPageFactory.getSwitchBusinessUnitOverlay();
    }

    @Override
    public IUtilityBarFooter clickCancel() {
        cancelButton.click();
        return UnifiedPageFactory.getUtilityBarFooter();
    }

    @Override
    public void clickOk() {
        okButton.click();
        JavaScriptFunction.waitForHTML();
        JavaScriptFunction.waitForPageLoadNew();
    }
}
