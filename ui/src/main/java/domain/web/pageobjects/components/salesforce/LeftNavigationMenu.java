package domain.web.pageobjects.components.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.AbstractComponent;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.$;

public class LeftNavigationMenu extends AbstractComponent {
    private final static String SHARING_SETTINGS = "Sharing Settings",
            PERMISSION_SETS = "Permission Sets";

    private SelenideElement parent = $("#split-left"),
            allMenuItems = parent.$("ul.setup-tree"),
            filterInput = parent.$("input.filter-box");

    private ElementsCollection menuItems = allMenuItems.$$(".tree-node");

    public void waitForLeftMenu() {
        menuItems.filter(Condition.visible).shouldHave(sizeGreaterThan(0));
    }

    public Boolean verifyLeftMenuVisible() {
        return allMenuItems.has(Condition.visible);
    }

    private LeftNavigationMenu searchForItem(String item) {
        filterInput.setValue(item);
        return this;
    }

    private void clickOnItem(String item) {
        menuItems.find(Condition.exactText(item)).$("a").click();
    }

    private void searchAndOpenMenuItems(String item) {
        searchForItem(item)
                .clickOnItem(item);
    }
}