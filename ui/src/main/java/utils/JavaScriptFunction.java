package utils;

import com.codeborne.selenide.Command;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import data.constans.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.assertj.core.api.Assertions.fail;

public class JavaScriptFunction {

    public static void dragAndDrop(SelenideElement source, SelenideElement target) {
        Selenide.executeJavaScript("function createEvent(typeOfEvent) {\n" +
                "var event =document.createEvent(\"CustomEvent\");\n" +
                "event.initCustomEvent(typeOfEvent,true, true, null);\n" +
                "event.dataTransfer = {\n" + "data: {},\n" + "setData: function (key, value) {\n" +
                "this.data[key] = value;\n" + "},\n" + "getData: function (key) {\n" + "return this.data[key];\n" +
                "}\n" + "};\n" + "return event;\n" + "}\n" + "\n" + "function dispatchEvent(element, event,transferData) {\n" +
                "if (transferData !== undefined) {\n" + "event.dataTransfer = transferData;\n" + "}\n" +
                "if (element.dispatchEvent) {\n" + "element.dispatchEvent(event);\n" + "} else if (element.fireEvent) {\n" +
                "element.fireEvent(\"on\" + event.type, event);\n" + "}\n" + "}\n" + "\n" +
                "function simulateHTML5DragAndDrop(element, destination) {\n" + "var dragStartEvent =createEvent('dragstart');\n" +
                "dispatchEvent(element, dragStartEvent);\n" + "var dropEvent = createEvent('drop');\n" +
                "dispatchEvent(destination, dropEvent,dragStartEvent.dataTransfer);\n" + "var dragEndEvent = createEvent('dragend');\n" +
                "dispatchEvent(element, dragEndEvent,dropEvent.dataTransfer);\n" + "}\n" + "\n" + "var source = arguments[0];\n" +
                "var destination = arguments[1];\n" + "simulateHTML5DragAndDrop(source,destination);", source, target);
    }

    public static Command<SelenideElement> jsClick() {
        return ((proxy, locator, args) -> {
            Selenide.executeJavaScript("arguments[0].click()", proxy);
            return proxy;
        });
    }

    public static void waitForPageLoad() {
        var script = "return (document.getElementsByClassName('DIVPCSMCaseCardView').length > 0);";
        WaitUtils.until(Duration.ofSeconds(20), Duration.ofSeconds(20), () -> {
            if (!((Boolean) Selenide.executeJavaScript(script))) {
                fail("Spinner should disappear");
            }
        });
    }
    public static void waitForPageLoadChromium() {
        var test = "function sleep() {\n" +
                "                 var start = new Date().getTime();\n" +
                "                   while (new Date().getTime() < start + 2000);\n" +
                "                }\n" +
                "\n" +
                "                function sleepp() {\n" +
                "                            var start1 = new Date().getTime();\n" +
                "                            while (new Date().getTime() < start1 + 500);\n" +
                "                        }\n" +
                "              \n" +
                "               \n" +
                "                        function spinnersAreMissing() {\n" +
                "                            return  (document.getElementsByClassName('slds-spinner_container').length == 0);    \n" +
                "                       }\n" +
                "                \n" +
                "                       \n" +
                "                    sleep();\n" +
                "                        var result = false;\n" +
                "                        console.log('looping');\n" +
                "                        for(var i = 0; i < 5; i++) { \n" +
                "                            sleepp();\n" +
                "                            console.log('iteration ' + i);\n" +
                "                            result = spinnersAreMissing();\n" +
                "                            if (result == false) {\n" +
                "                                break;\n" +
                "                            }           \n" +
                "                        }";
        Selenide.executeJavaScript(test);
    }
    public static void waitForRequests() {
        var script = "return ($.active === 0);";
        WaitUtils.until(Duration.ofMillis(8000), Duration.ofMillis(500), () -> {
            if (!((Boolean) Selenide.executeJavaScript(script))) {
                fail("Request are still pending");
            }
        });
    }

    public static void sleep() {
        var sleep = "function sleep(){" +
                "var start = new Date().getTime();" +
                "while(new Date().getTime() < start + 500);}";
        Selenide.executeJavaScript(sleep);
    }

    public static void waitForSpinner() {
        var test = "function sleep() {\n" +
                "            var start = new Date().getTime();\n" +
                "            while (new Date().getTime() < start + 1000);\n" +
                "        }\n" +
                "        \n" +
                "\n" +
                "        function spinnersAreMissing() {\n" +
                "            return  (document.getElementsByClassName('slds-spinner_container').length == 0);        \n" +
                "        }\n" +
                "\n" +
                "        \n" +
                "        var result = false;\n" +
                "        console.log('looping');\n" +
                "        for(var i = 0; i < 5; i++) {    \n" +
                "            sleep();\n" +
                "            console.log('iteration ' + i);\n" +
                "            result = spinnersAreMissing();\n" +
                "            if (result == false) {\n" +
                "                break;\n" +
                "            }           \n" +
                "        }";
        Selenide.executeJavaScript(test);
    }

    private static Long getHtmlCount() {
        var script = "\tvar begin = document.all;\n" +
                "\treturn begin.length;";
        return Selenide.executeJavaScript(script);
    }

    private static Long getParentHtmlCount(By source) {
        var script = "return document.querySelector(arguments[0]).querySelectorAll('*').length;";
        return Selenide.executeJavaScript(script, getLocator(source));
    }

    public static void waitForHTML(Duration duration) {
        Selenide.sleep(2000);
        waitForSpinner();
        WaitUtils.until(duration, Duration.ofMillis(1000), () -> {
            var start = getHtmlCount();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            var end = getHtmlCount();
            if (!start.equals(end)) {
                fail("HTML should be loaded");
            }
            waitForSpinner();
        });
    }

    public static void waitForHTML() {
        waitForHTML(Duration.ofSeconds(120));
    }

    public static void waitForParentHTML(By parent) {
        WaitUtils.until(() -> {
            var start = getParentHtmlCount(parent);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            var end = getParentHtmlCount(parent);
            if (!start.equals(end)) {
                fail("PARENT HTML should be loaded");
            }
        });
    }

    private static String getLocator(By locator) {
        String label = "cssSelector: ";
        return locator.toString().split(label)[1];
    }

    public static void scrollDown(int value) {
        Selenide.executeJavaScript(String.format("window.scrollBy(0,%s)", String.valueOf(value)), "");
    }

    public static void scrollUp(int value) {
        Selenide.executeJavaScript(String.format("window.scrollBy(0,-%s)", String.valueOf(value)), "");
    }

    public static void scrollIntoView(SelenideElement element) {
        int y = element.getLocation().y;
        Selenide.executeJavaScript("window.scrollTo(0," + (y - 150) + ")");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public static void waitForPageLoadNew() {
        WaitUtils.until(Duration.ofSeconds(150), Duration.ofSeconds(2), () -> {
            long startCount = Selenide.executeJavaScript("return $A.clientService.inFlightXHRs()");
            if (startCount != 0) {
                fail("All XHR request should be completed");
            }
        });
    }
    public static String waitForElementGetLoad(SelenideElement element) {

        // wait for jQuery to load
        ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {

            @Override
            public Boolean apply(WebDriver driver) {
                try {
                    return ((Long) ((JavascriptExecutor) driver).executeScript("return jQuery.active") == 0);
                } catch (Exception e) {
                    return true;
                }
            }
        };

        ExpectedCondition<Boolean> pageLoad = new ExpectedCondition<Boolean>() {

            @Override
            public Boolean apply(WebDriver driver) {
                try {
                    return (((JavascriptExecutor) driver).executeScript("return document.readyState")
                            .equals("complete"));
                } catch (Exception e) {
                    return true;
                }
            }
        };

        try {

            WebDriverWait wait = new WebDriverWait(WebDriverRunner.getWebDriver(), TimeUtils.TIMEOUT_XL);

            wait.until(jsLoad);
            wait.until(pageLoad);
            wait.until(ExpectedConditions.visibilityOf(element));
            return Constants.PASS;
        } catch (Exception ex) {
            return Constants.FAIL;
        }

    }

    public static void increaseFieldHeightToLargeSize(SelenideElement field) {
        Selenide.executeJavaScript("arguments[0].setAttribute('style', 'height: 500px;')", field);
    }

    public static void increaseColumnWidthToLargeSize(SelenideElement field) {
        Selenide.executeJavaScript("arguments[0].setAttribute('style', 'width: 400px;')", field);
    }
}