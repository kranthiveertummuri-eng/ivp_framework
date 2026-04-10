package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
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

public class VerifyBulkPrintBellNotificationTime extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isClickBellNotification;
    private String intakeItems;
    private IUserMenu userMenu;
    private AppUser userModel;

    public VerifyBulkPrintBellNotificationTime(String intakeItems, boolean isClickBellNotification, AppUser user) {
        this.isClickBellNotification = isClickBellNotification;
        this.intakeItems = intakeItems;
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
        String reportId = SOQLHelpers.getBulkPrintReportId(intakeItems, true);
        String notificationMessage = String.format("Bulk Print Job\n" +
                "BLKPDF -%s\n" +
                "Successfully Generated", reportId);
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
        if (isClickBellNotification) {
            bellComponent.clickOnNotification(reportId)
                         .verifyDownloadPDF();
        }

    }

}