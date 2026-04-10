package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import lombok.extern.java.Log;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$$;

@Log
public class LogInOverlay extends AbstractOverlay implements ILogInOverlay {
    private final SelenideElement parent = $$("h2").find(Condition.exactText("Your session has ended")).closest(".modal-container"),
            logInButton = parent.$$("button").find(Condition.exactText("Log In"));

    @Override
    public void clickLogIn() {
        JavaScriptFunction.waitForHTML();
        WaitUtils.until(() -> {
            if (parent.exists()) {
                if (logInButton.exists()) {
                    logInButton.shouldHave(enabled).click();
                }
            }
        });
    }

    @Override
    public boolean isLoginOverlayDisplayed() {
        log.info("Modal containers count: " + $$(".modal-container").texts());
        return parent.is(Condition.exist);
    }
}