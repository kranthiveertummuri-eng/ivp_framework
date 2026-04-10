package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import java.time.LocalDateTime;
import java.util.TimeZone;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyIntakePrintBellNotificationTimeFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private final InboxComponentModel intakeItem;
    private IUserMenu userMenu;
    private AppUser userModel;

    public VerifyIntakePrintBellNotificationTimeFeature(InboxComponentModel intakeItem, AppUser user) {
        this.intakeItem = intakeItem;
        this.userModel = user;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    }

    @Override
    public void execute() {
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();
        String reportId = SOQLHelpers.gePrintReportId(intakeItem.getIntakeItem(), true);
        String notificationMessage = String.format("%s - Print Job\n" +
                "Unique Id: %s\n" +
                "Successfully Generated", intakeItem.getIntakeItem(), reportId);
        int count = 0;
        while (!bellComponent.verifyNotificationDisplayed(reportId) & count < 30) {
            sleep(15000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }
        String userTimezone = SOQLHelpers.getUserTimezoneByUsername(userModel.getUsername());

        LocalDateTime from = LocalDateTime.now(TimeZone.getTimeZone(userTimezone).toZoneId()).minusMinutes(5);
        LocalDateTime to = LocalDateTime.now(TimeZone.getTimeZone(userTimezone).toZoneId()).plusMinutes(5);

        bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                .verifyTimeStampOnBellNotification(notificationMessage, from, to);
    }

}