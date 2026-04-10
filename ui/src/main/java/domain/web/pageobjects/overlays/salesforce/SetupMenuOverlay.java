package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.salesforce.LeftNavigationMenu;

import static com.codeborne.selenide.Selenide.$;
import static utils.SeleniumUtils.switchToNewTab;

public class SetupMenuOverlay {
    private final SelenideElement parent = $("div.uiMenuList.visible"),
            setupOption = parent.$$("span").find(Condition.exactText("Setup"));

    public LeftNavigationMenu openSetup() {
        setupOption.click();
        switchToNewTab();
        return new LeftNavigationMenu();
    }
}
