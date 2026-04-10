package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import utils.LocalizationUtils;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;


public class AppLauncherOverlay extends AbstractOverlay {
    private SelenideElement appCards = $(".modal-body"),
            applauncherMenu = $(".appLauncherMenu"),
            appLauncher = $("one-app-launcher-modal"),
            appLauncherItemsList = $(".oneAppLauncherItemList"),
            viewAllButton = applauncherMenu.$(byText("View All"));

    private ElementsCollection appTitles = appCards.$$("one-app-launcher-app-tile p"),
            appLauncherItems = appLauncherItemsList.$$(".app-launcher-link"),
            appItems = applauncherMenu.$$("one-app-launcher-menu-item"),
            appLauncherItem = appLauncher.$$("one-app-launcher-app-tile");

    public void openApplication(String appName) {
        appTitles.find(exactText(LocalizationUtils.translate(appName))).scrollIntoView(true).click();
    }

    public void openAppLauncherItem(String item) {
        appLauncherItems.find(exactText(item)).click();
    }

    private void waitForComponentLoad() {
        appLauncherItems.shouldHave(sizeGreaterThan(0));
    }

    private AppLauncherOverlay openAppLauncher() {
        appItems.shouldHave(sizeGreaterThan(0));
        viewAllButton.click();
        return this;
    }

    public void openApp(String name) {
        appLauncherItem.shouldHave(sizeGreaterThan(0)).find(exactText(name));
    }
}