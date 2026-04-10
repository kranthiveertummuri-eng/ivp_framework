package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import data.models.caseintake.InboxComponentModel;

import static org.testng.Assert.assertTrue;

public class VerifyBellNotificationFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private String notificationMessage;

    public VerifyBellNotificationFeature(InboxComponentModel model, String notificationMessage) {
        this.model = model;
        this.notificationMessage = notificationMessage;
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();

        assertTrue(bellComponent.verifyNotificationDisplayed(notificationMessage), "Bell notification is not displayed");
    }
}