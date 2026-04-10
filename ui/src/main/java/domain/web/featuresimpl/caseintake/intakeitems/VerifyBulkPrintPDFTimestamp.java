package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;


public class VerifyBulkPrintPDFTimestamp extends IntakeRecordBaseFeature implements Feature {

    private IFormPrintPreviewTab previewTab;
    private String intakeItems;
    private IUserMenu userMenu;
    private AppUser userModel;

    public VerifyBulkPrintPDFTimestamp(String intakeItems, AppUser userModel) {
        this.intakeItems = intakeItems;
        this.userModel = userModel;
    }

    @Override
    public void init() {
        openIntakeListView(ItemsCategory.GENERAL);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        previewTab = CaseIntakePageFactory.getFormPrintPreviewTab();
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
        LocalDateTime userTimezoneLocalTime = LocalDateTime.now(ZoneId.of(userTimezone));
        LocalDateTime utcTime = LocalDateTime.now(ZoneId.of("UTC"));
        long diffInHours = ChronoUnit.HOURS.between(utcTime, userTimezoneLocalTime);

        LocalDateTime bellNotificationLocalTime = bellComponent.getTimestampFromBellNotification(notificationMessage);
        LocalDateTime expectedPDFDateTime = bellNotificationLocalTime.minusHours(diffInHours);
        bellComponent.clickOnNotification(reportId);

        previewTab.verifyPrintFormPreviewDisplayed(true);
        previewTab.verifyBulkPrintPDFTimestamp(expectedPDFDateTime).verifyDownloadPDF();
    }
}
