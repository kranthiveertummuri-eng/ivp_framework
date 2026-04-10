package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.*;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.util.ArrayList;
import java.util.List;
import static utils.JavaScriptFunction.waitForHTML;

public class UtilityBarFooter implements IUtilityBarFooter {

    private final SelenideElement switchBUButton = Selenide.$x(".//button/lightning-icon[contains(@class, 'slds-icon-utility-replace slds-icon_container')]");
    private final SelenideElement parentBU = Selenide.$x(".//div[contains(@class, 'oneUtilityBarPanel DOCKED')]");
    private final ElementsCollection availableBUs = parentBU.$$x(".//div[@part]/span/label");

    @Override
    public IUtilityBarFooter clickOnSwitchBusinessUnit() {
        switchBUButton.shouldHave(Condition.enabled, TimeUtils.TIMEOUT_L).click();
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getUtilityBarFooter();
    }

    @Override
    public IUtilityBarFooter verifySwitchBusinessUnitPresent(boolean isPresent) {
        Condition condition = isPresent ? Condition.enabled : Condition.not(Condition.exist);
        switchBUButton.shouldHave(condition, TimeUtils.TIMEOUT_L);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getUtilityBarFooter();
    }

    @Override
    public ISwitchBusinessUnitOverlay selectBusinessUnit(String value) {
        availableBUs.findBy(Condition.exactText(value)).$x(".//preceding-sibling::input").click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getSwitchBusinessUnitOverlay();
    }

    @Override
    public IUtilityBarFooter verifyAvailableBusinessUnits(List<String> values) {
        Assert.assertTrue(availableBUs.texts().containsAll(values), "Not all BU's available for user");
        return UnifiedPageFactory.getUtilityBarFooter();
    }

    @Override
    public IUtilityBarFooter verifySelectedBusinessUnits(String value) {
        SelenideElement selenideElement = new ArrayList<>(availableBUs).stream().filter(el -> el.$x(".//parent::span[@class ='slds-radio']/input").isSelected()).findFirst().get();
        selenideElement.shouldHave(Condition.exactText(value).because("Wrong BU selected"));
        return UnifiedPageFactory.getUtilityBarFooter();
    }
    @Override
    public IUtilityBarFooter switchBusinessUnit(String value) {
        clickOnSwitchBusinessUnit();
        SelenideElement selenideElement = new ArrayList<>(availableBUs).stream().filter(el -> el.$x(".//parent::span[@class ='slds-radio']/input").isSelected()).findFirst().get();
        if (selenideElement.getText().equals(value)) {
            clickOnSwitchBusinessUnit();
        } else {
            selectBusinessUnit(value)
                    .clickOk();
        }
        waitForHTML();
        return UnifiedPageFactory.getUtilityBarFooter();
    }
}
