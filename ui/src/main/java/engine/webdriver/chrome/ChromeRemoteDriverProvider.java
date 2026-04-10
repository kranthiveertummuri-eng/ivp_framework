package engine.webdriver.chrome;

import com.codeborne.selenide.Configuration;
import engine.webdriver.RemoteDriver;
import lombok.extern.java.Log;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
@Log
public class ChromeRemoteDriverProvider implements RemoteDriver {

    @Override
    public WebDriver createDriver(Capabilities capabilities) {
         capabilities = getChromeOptions(capabilities);
        return instantiateDriver(capabilities);
    }

    protected Capabilities getChromeOptions(Capabilities capabilities) {
        log.info("Initializing  the CHROME Capabilities");
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("download.default_directory","/home/selenium/Downloads");
        chromePrefs.put("download.prompt_for_download", false );
        chromePrefs.put("browser.setDownloadBehavior", "allow");
        chromePrefs.put("download.directory_upgrade", true);
        ChromeOptions options = new ChromeOptions();
        options.addArguments("disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--safebrowsing-disable-download-protection");
        options.addArguments("--safebrowsing-disable-extension-blacklist");
        options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems
        options.addArguments("--no-sandbox"); // Bypass OS security model
        options.addArguments("--window-size=1920,1080");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
//      options.setCapability("browserVersion", "114");
        options.setExperimentalOption("prefs", chromePrefs);
        Capabilities newCapability = capabilities.merge(options);


        return newCapability;
    }


}
