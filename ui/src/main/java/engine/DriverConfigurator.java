package engine;

import com.codeborne.selenide.Configuration;
import engine.webdriver.chrome.ChromeDriverProvider;
import engine.webdriver.chrome.ChromeRemoteDriverProvider;
import engine.webdriver.edge.EdgeDriverProvider;
import engine.webdriver.edge.EdgeRemoteDriverProvider;
import lombok.extern.java.Log;
import utils.EnumUtil;

import java.time.Duration;

import static data.SystemProperties.DRIVER_TYPE;
import static data.SystemProperties.REMOTE_DRIVER_TYPE;
import static engine.DriverType.CHROME;

@Log
public final class DriverConfigurator {

    public static void configure() {
        Configuration.timeout = Duration.ofSeconds(45).toMillis();
        //Configuration.startMaximized = true;
        Configuration.reopenBrowserOnFail = true;
        Configuration.savePageSource = false;
        Configuration.screenshots = false;
        Configuration.browser = getDriverClassName();
//        Configuration.holdBrowserOpen = true;
    }

    private static String getDriverClassName() {
        DriverType driver;
        if (DRIVER_TYPE != null) {
            driver = EnumUtil.searchEnum(DriverType.class, e -> e.name()
                    .equals(DRIVER_TYPE), DRIVER_TYPE);
        } else {
            driver = CHROME;
        }
        switch (driver) {
            case CHROME:
                return ChromeDriverProvider.class.getName();
            case EDGE:
                return EdgeDriverProvider.class.getName();

            case REMOTE: {
                RemoteDriverType remoteDriver =
                        EnumUtil.searchEnum(RemoteDriverType.class,
                                e -> e.name().equals(REMOTE_DRIVER_TYPE), REMOTE_DRIVER_TYPE);
                switch (remoteDriver) {
                    case CHROME:
                        log.info("Setting up the CHROME Browser");
                        return ChromeRemoteDriverProvider.class.getName();
                    case EDGE:
                        log.info("Setting up the EDGE Browser");
                        return EdgeRemoteDriverProvider.class.getName();
                    default:
                        throw new IllegalArgumentException(String.format("No implementation for remote driver type: " +
                                "Remote driver Type[%s]", REMOTE_DRIVER_TYPE));
                }
            }
            default:
                throw new IllegalArgumentException(String.format("No implementation for provided driver type: " +
                        "Driver Type[%s]", DRIVER_TYPE));
        }
    }
}
