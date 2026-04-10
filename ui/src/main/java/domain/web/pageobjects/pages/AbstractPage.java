package domain.web.pageobjects.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.waitUntil;

public abstract class AbstractPage {
    public final GlobalHeader globalHeader = new GlobalHeader();
    SelenideElement toasterParent = $x("//div[@class='forceVisualMessageQueue']"),
            toasterTitle = toasterParent.$x(".//div[contains(@class,'toastTitle')]"),
            toasterMessage = $x("//span[contains(@class,'toastMessage')]"),
            closeToasterBtn = toasterParent.$$x(".//button").findBy(attribute("title", "Close"));

    ElementsCollection closeWindowBtns = $$x("//*[contains(@class, 'slds-button_icon-x') and contains(@title, 'Close')]");

    public void verifyToasterTitle(String title) {
        waitUntil(toasterParent, visible);
        toasterTitle.shouldHave(exactText(title));
    }

    public void verifyToasterMessage(String message) {
        toasterMessage.shouldBe(visible, Duration.ofSeconds(80)).shouldHave(text(message));
    }

    public void closeToaster() {
        closeToasterBtn.shouldBe(enabled).execute(jsClick());
        toasterParent.shouldNot(visible, Duration.ofSeconds(12));
    }

    public void closeLastWindow() {
        closeWindowBtns.last().shouldBe(enabled).execute(jsClick());
    }

    public void waitUntilToasterDisappeared() {
        toasterParent.shouldNot(visible, Duration.ofSeconds(12));
    }

    public void verifyNoToasterWindow() {
        SeleniumUtils.verifyElementDisplayed(toasterParent, false);
    }
}