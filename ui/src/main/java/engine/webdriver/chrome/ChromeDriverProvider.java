package engine.webdriver.chrome;

import java.util.HashMap;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.codeborne.selenide.WebDriverProvider;
import engine.DriverDownloadDirManager;

import static data.SystemProperties.DOWNLOAD_FOLDER_PATH;


public class ChromeDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(Capabilities desiredCapabilities) {
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("download.default_directory", DOWNLOAD_FOLDER_PATH);
        chromePrefs.put("safebrowsing.enabled", "false");
        chromePrefs.put("download.prompt_for_download", "false");
        chromePrefs.put("profile.content_settings.pattern_pairs.*.multiple-automatic-downloads", 1 );
        chromePrefs.put("profile.default_content_setting_values.automatic_downloads", 1 );
        ChromeOptions options = new ChromeOptions();
        options.addArguments("disable-infobars");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("disable-notifications");
        options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--no-sandbox"); // Bypass OS security model
        options.addArguments("--window-size=1920,1080");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.setExperimentalOption("prefs", chromePrefs);
        return new ChromeDriver(options);

    }
}