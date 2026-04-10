package engine.webdriver.edge;

import com.codeborne.selenide.WebDriverProvider;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;

import static data.SystemProperties.DOWNLOAD_FOLDER_PATH;

public class EdgeDriverProvider implements WebDriverProvider{

    @Override
    public WebDriver createDriver(Capabilities desiredCapabilities) {
        DesiredCapabilities cap = new DesiredCapabilities();
        HashMap<String, Object> edgePrefs = new HashMap<>();
        edgePrefs.put("download.default_directory", DOWNLOAD_FOLDER_PATH);
        edgePrefs.put("safebrowsing.enabled", "false");
        edgePrefs.put("download.prompt_for_download", "false");
        edgePrefs.put("profile.content_settings.pattern_pairs.*.multiple-automatic-downloads", 1 );
        edgePrefs.put("profile.default_content_setting_values.automatic_downloads", 1 );
        EdgeOptions options = new EdgeOptions();
        options.addArguments("disable-infobars");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("disable-notifications");
        options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems
        options.addArguments("--no-sandbox"); // Bypass OS security model
        options.addArguments("--window-size=1920,1080");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.setExperimentalOption("prefs", edgePrefs);
        WebDriver driver = new EdgeDriver();
        driver.manage().deleteAllCookies();
        return driver;
    }
}
