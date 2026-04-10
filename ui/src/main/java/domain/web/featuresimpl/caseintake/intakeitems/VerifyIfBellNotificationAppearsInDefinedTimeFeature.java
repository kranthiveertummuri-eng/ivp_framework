package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class VerifyIfBellNotificationAppearsInDefinedTimeFeature implements Feature {

    private String notificationMessage;
    private final Duration timeout;

    public VerifyIfBellNotificationAppearsInDefinedTimeFeature(String notificationMessage, Duration timeout) {
        this.notificationMessage = notificationMessage;
        this.timeout = timeout;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = CaseIntakePageFactory.getWrappedBellNotificationOverlay();
        boolean isNotificationDisplayed = false;
        long startTime = System.currentTimeMillis();
        JavaScriptFunction.waitForHTML();
        while (System.currentTimeMillis() - startTime < timeout.toMillis()) {
            JavaScriptFunction.waitForHTML();
            userMenu.clickBellNotification();
            JavaScriptFunction.waitForHTML();
            isNotificationDisplayed = bellComponent.verifyNotificationDisplayed(notificationMessage);
            if (isNotificationDisplayed) {
                break;
            }
            Selenide.refresh();
            JavaScriptFunction.waitForPageLoadNew();
        }
        userMenu.clickBellNotification();
        assertTrue(isNotificationDisplayed, "Bell notification has not appeared in defined timeout " + timeout);
    }
}
