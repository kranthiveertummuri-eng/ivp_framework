package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import utils.JavaScriptFunction;

import static org.testng.Assert.assertTrue;

public class VerifyBellNotificationWithoutOpeningIntakeFeature extends IntakeRecordBaseFeature implements Feature {
    private String notificationMessage;

    public VerifyBellNotificationWithoutOpeningIntakeFeature(String notificationMessage) {
        this.notificationMessage = notificationMessage;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        JavaScriptFunction.waitForPageLoadNew();
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();

        assertTrue(bellComponent.verifyNotificationDisplayed(notificationMessage), "Bell notification is not displayed");
    }
}