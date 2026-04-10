package engine;

import com.codeborne.selenide.WebDriverRunner;
import lombok.extern.java.Log;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import synapsert.TestExecutionStatus;
import utils.Screenshots.AShot;
import utils.Screenshots.ShootingStrategies;

import java.util.Arrays;

@Log
public final class DriverUtils {

    private static final String SESSION_TIMED_OUT_OR_NOT_FOUND = "Session timed out or not found";

    public static void stop() {
        log.info(String.format("Trying to close WebDriver in thread [%s]", getCurrentThreadId()));
        try {
            WebDriverRunner.closeWebDriver();
            log.info(String.format("Closed WebDriver in thread [%s]", getCurrentThreadId()));
        } catch (WebDriverException e) {
            if (e.getMessage().contains(SESSION_TIMED_OUT_OR_NOT_FOUND)) {
                log.info(Arrays.toString(Thread.currentThread().getStackTrace()));
                log.info(String.format("Was not able to close WebDriver in thread [%s] because [%s]",
                        getCurrentThreadId(), SESSION_TIMED_OUT_OR_NOT_FOUND));
            } else {
                throw e;
            }
        }
        log.info("WebDriver successfully closed");
    }

    private static long getCurrentThreadId() {
        return Thread.currentThread().getId();
    }


    public synchronized static String screenShotEmbedHtml(String screenshot){
        String html=null;
        screenshot= screenshot;
        html=  "<a href=\"data:image/png;base64,"+screenshot+"\" data-featherlight=\"image\"><span class=\"label grey badge white-text text-white\">Screenshot-img</span></a>\n" ;
        return html;
    }



    public synchronized static String screenShotEmbedHtml(String screenshot, String screenShotName){
        String html=null;
        //screenshot=getScreenshot();
        html=  "<a href=\"data:image/png;base64,"+screenshot+"\" data-featherlight=\"image\"><span class=\"badge white-text blue\">"+screenShotName+"</span></a>\n" ;
        return html;
    }
    public static byte[] getScreenshot() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            byte[] screenshotBytes;
            try {
                screenshotBytes = ((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BYTES);
            } catch (WebDriverException e) {
                if (e.getMessage().contains(SESSION_TIMED_OUT_OR_NOT_FOUND)) {
                    log.info(String.format("Was not able to get screenshot in thread [%s] because [%s]",
                            getCurrentThreadId(), SESSION_TIMED_OUT_OR_NOT_FOUND));
                    screenshotBytes = SESSION_TIMED_OUT_OR_NOT_FOUND.getBytes();
                } else {
                    throw e;
                }
            }
            return screenshotBytes;
        } else {
            log.info(String.format("WebDriver is not opened in thread [%s], returning empty screenshot", getCurrentThreadId()));
            return new byte[]{};
        }
    }

    public static String getScreenshotAS64() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            String screenshotBytes;
            try {
                screenshotBytes = ((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BASE64);
            } catch (WebDriverException e) {
                if (e.getMessage().contains(SESSION_TIMED_OUT_OR_NOT_FOUND)) {
                    log.info(String.format("Was not able to get screenshot in thread [%s] because [%s]",
                            getCurrentThreadId(), SESSION_TIMED_OUT_OR_NOT_FOUND));
                    screenshotBytes = SESSION_TIMED_OUT_OR_NOT_FOUND;
                } else {
                    throw e;
                }
            }
            return screenshotBytes;
        } else {
            log.info(String.format("WebDriver is not opened in thread [%s], returning empty screenshot", getCurrentThreadId()));
            return "";
        }
    }

    public static String getScreenshotFullPageAS64() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            String screenshotBytes;
            try {
                screenshotBytes = new AShot()
                        .shootingStrategy(ShootingStrategies.viewportPasting(500))
                        .takeScreenshot().convertToBase64();
            } catch (WebDriverException e) {
                if (e.getMessage().contains(SESSION_TIMED_OUT_OR_NOT_FOUND)) {
                    log.info(String.format("Was not able to get screenshot in thread [%s] because [%s]",
                            getCurrentThreadId(), SESSION_TIMED_OUT_OR_NOT_FOUND));
                    screenshotBytes = SESSION_TIMED_OUT_OR_NOT_FOUND;
                } else {
                    throw e;
                }
            }
            return screenshotBytes;
        } else {
            log.info(String.format("WebDriver is not opened in thread [%s], returning empty screenshot", getCurrentThreadId()));
            return "";
        }


    }

    public synchronized static String screenShotEmbedHtmlWithJiraID(String screenshot, String screenShotName, TestExecutionStatus status){
        String html=null;
        //screenshot=getScreenshot();
        String screenshotTileName= screenShotName+".img";
        if(status.equals(TestExecutionStatus.Passed)){
            html=  "<a href=\"data:image/png;base64,"+screenshot+"\" data-featherlight=\"image\"><span class=\"badge white-text green\">"+screenshotTileName+"</span></a>\n" ;

        }
        if(status.equals(TestExecutionStatus.Failed)){
            html=  "<a href=\"data:image/png;base64,"+screenshot+"\" data-featherlight=\"image\"><span class=\"badge white-text red\">"+screenshotTileName+"</span></a>\n";

        }
        return html;

    }


}
