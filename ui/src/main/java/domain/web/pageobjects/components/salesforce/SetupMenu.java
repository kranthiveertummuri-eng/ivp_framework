package domain.web.pageobjects.components.salesforce;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.salesforce.SetupMenuOverlay;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.$;

public class SetupMenu implements ISetupMenu {

    private SelenideElement parent = $("span.button-container-a11y"),
            setupMenu = parent.$("a.menuTriggerLink");

    @Override
    public SetupMenuOverlay openSetupMenu() {
        JavaScriptFunction.waitForHTML();
        setupMenu.click();
        return new SetupMenuOverlay();
    }
}