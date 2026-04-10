package engine.webdriver;

import com.codeborne.selenide.WebDriverProvider;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.http.ClientConfig;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import static data.SystemProperties.REMOTE_URL;

public interface RemoteDriver extends WebDriverProvider {


    default WebDriver instantiateDriver(Capabilities capabilities) {


        if (REMOTE_URL == null) {
            throw new IllegalArgumentException("Remote URL can not be null");
        }
        try {
            String remoteDriverUrl = REMOTE_URL;

            System.out.println("Remote URL"+ REMOTE_URL);
            WebDriver driver = new RemoteWebDriver(URI.create(remoteDriverUrl).toURL(), capabilities);
           ((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

    }

}

