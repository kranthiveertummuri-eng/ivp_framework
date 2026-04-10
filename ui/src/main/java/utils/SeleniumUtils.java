package utils;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.codeborne.selenide.*;
import data.enums.caseintake.Button;
import engine.DriverUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;

import java.time.Duration;
import java.util.ArrayList;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;
import static java.lang.Thread.sleep;
import static java.time.Duration.ofSeconds;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class SeleniumUtils {
    public static final String INLINE_CENTER = "{behavior: \"smooth\", block: \"center\", inline: \"center\"}";
    public static final String SCROLL_TO_TOP = "window.scrollTo(0, 0)";


    public static void switchToNewTab() {
        try {
            sleep(5000);
            String currentTab = WebDriverRunner.getWebDriver().getWindowHandle();
            for (String handle : WebDriverRunner.getWebDriver().getWindowHandles()) {
                if (!handle.equals(currentTab)) {
                    WebDriverRunner.getWebDriver().switchTo().window(handle);
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void moveToElement(SelenideElement to) {
        actions().moveToElement(to).pause(300).build().perform();
    }

    public static void selectFirstItemFromDropDown() {
        Selenide.actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    public static void verifyElementDisplayed(SelenideElement element, boolean isDisplayed) {
        if (isDisplayed) {
            waitUntil(element, visible);
        } else {
            waitForHTML();
        }
        element.shouldBe(isDisplayed ? visible : not(visible), Duration.ofSeconds(3));
    }

    public static void verifyElementAttribute(SelenideElement element, String attribute, String value) {
        waitUntil(element, exist);
        Assert.assertEquals(element.getAttribute(attribute), value, "Element has wrong document validity status!");
    }

    public static void verifyElementContainsAttribute(SelenideElement element, String attribute, String value) {
        waitUntil(element, exist);
        Assert.assertTrue(element.getAttribute(attribute).contains(value), "Element has wrong document validity status!");
    }

    public static void verifyCheckboxChecked(SelenideElement checkbox, boolean isChecked) {
        waitUntil(checkbox, exist);
        checkbox.is(isChecked ? checked : not(checked));
    }

    public static void verifyElementEnabled(SelenideElement element, boolean isEnabled) {
        if (isEnabled) {
            waitUntil(element, enabled);
        } else {
            waitForHTML();
        }
        element.is(isEnabled ? enabled : disabled);
    }

    public static void verifyElementExist(SelenideElement element, boolean isExisted) {
        if (isExisted) {
            waitUntil(element, exist);
        } else {
            waitForHTML();
        }
        element.is(isExisted ? exist : not(exist));
    }

    public static void verifyElementsDisplayed(ElementsCollection elements, boolean isDisplayed) {
        elements.filter(visible).shouldHave(isDisplayed ? sizeGreaterThan(0) : size(0));
    }

    public static void waitUntil(SelenideElement element, Condition condition) {
        element.should(condition, ofSeconds(60));
    }

    public static void tryWaitUntil(SelenideElement element, Condition condition, Duration time) {
        try {
            element.should(condition, time);
        } catch (Exception e) {
            // do nothing
        }
    }

    public static SelenideElement getButtonByName(SelenideElement parent, Button button) {
        return parent.$$x(".//button").find(exactText(LocalizationUtils.translate(button.getName())));
    }

    public static SelenideElement getButtonByAttributeName(SelenideElement parent, Button button) {
        return parent.$$x(".//button").find(attribute("name", button.getName().toLowerCase()));
    }

    public static Command<SelenideElement> actionClick() {
        return ((proxy, locator, args) -> {
            actions().click(proxy).perform();
            return proxy;
        });
    }
    public static void switchToNewTab(int totalNoOfWindows) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDriverRunner.getWebDriver(), TimeUtils.TIMEOUT_XL);
            wait.until(ExpectedConditions.numberOfWindowsToBe(totalNoOfWindows));
            String currentTab = WebDriverRunner.getWebDriver().getWindowHandle();
            for (String handle : WebDriverRunner.getWebDriver().getWindowHandles()) {
                if (!handle.equals(currentTab)) {
                    WebDriverRunner.getWebDriver().switchTo().window(handle);
                }
            }
        } catch (WebDriverException e) {
            e.printStackTrace();
        }
    }

    public static void createScreenshot(String messageName){
        Markup m = MarkupHelper.createLabel(DriverUtils.screenShotEmbedHtml(DriverUtils.getScreenshotAS64()), ExtentColor.TRANSPARENT);
        ExtentTestManager.getTest().createNode(messageName).log(Status.INFO, m);
    }

    public static void switchToFirstBrowserTab() {
        WebDriver driver = WebDriverRunner.getWebDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
    }

    public static void switchToActiveSubtab(String tabName) {
        $x("//div[contains(@aria-label,'Subtabs')]//a[@title='" + tabName + "']").execute(jsClick());
    }
    public static void closeCurrentTab() {
        WebDriver driver = WebDriverRunner.getWebDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.close();
        int size= driver.getWindowHandles().size();
        if(size>1) {
            driver.switchTo().window(tabs.get(size - 1));
        }
        else{
            driver.switchTo().window(tabs.get(0));
        }
    }
}