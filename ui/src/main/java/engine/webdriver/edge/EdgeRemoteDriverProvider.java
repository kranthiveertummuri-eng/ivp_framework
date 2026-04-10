package engine.webdriver.edge;

import com.codeborne.selenide.Configuration;
import engine.webdriver.RemoteDriver;
import lombok.extern.java.Log;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.util.HashMap;


@Log
public class EdgeRemoteDriverProvider implements RemoteDriver {
    @Override
    public WebDriver createDriver(Capabilities capabilities) {

        capabilities  = getEdgeOptions(capabilities);
        return instantiateDriver(capabilities);

    }

    protected Capabilities getEdgeOptions(Capabilities capabilities ) {
        log.info("Initializing  the EDGE Capabilities");
        HashMap<String, Object> edgePrefs = new HashMap<>();
        edgePrefs.put("download.default_directory","/home/selenium/Downloads");
        edgePrefs.put("download.prompt_for_download", false );
        edgePrefs.put("browser.setDownloadBehavior", "allow");
        edgePrefs.put("download.directory_upgrade", true);
        edgePrefs.put("safebrowsing.enabled", "false");
        edgePrefs.put("download.prompt_for_download", "false");
        edgePrefs.put("profile.content_settings.pattern_pairs.*.multiple-automatic-downloads", 1 );
        edgePrefs.put("profile.default_content_setting_values.automatic_downloads", 1 );

        EdgeOptions options = new EdgeOptions();
        options.addArguments("disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--safebrowsing-disable-download-protection");
        options.addArguments("--safebrowsing-disable-extension-blacklist");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems
        options.addArguments("--no-sandbox"); // Bypass OS security model*/
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.setExperimentalOption("prefs", edgePrefs);
        Capabilities newCapability = capabilities.merge(options);

        return newCapability;
    }
}
