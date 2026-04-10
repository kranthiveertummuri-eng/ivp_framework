package domain.web.featuresimpl.caseprocessing;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.Keys;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.TimeZone;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyCasePrintTimestampFeature extends CaseItemRecordBasePage implements Feature {

    private final InboxComponentModel model;
    private IUserMenu userMenu;
    private AppUser userModel;
    IFormPrintPreviewTab previewTab;


    public VerifyCasePrintTimestampFeature(InboxComponentModel model, AppUser user) {
        this.model = model;
        this.userModel = user;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        previewTab = CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();
        String reportId = SOQLHelpers.gePrintReportId(model.getCaseNumber(), false);
        String notificationMessage = String.format("Case - %s - Print Job\n" +
                "Unique Id: %s\n" +
                "Successfully Generated", model.getCaseNumber(), reportId);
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

        LocalDateTime bellNotificationLocalTime = bellComponent.getTimestampFromBellNotification(notificationMessage);
        LocalDateTime userTimezoneLocalTime = LocalDateTime.now(ZoneId.of(userTimezone));
        LocalDateTime utcTime = LocalDateTime.now(ZoneId.of("UTC"));
        long diffInHours = ChronoUnit.HOURS.between(utcTime, userTimezoneLocalTime);
        LocalDateTime expectedPDFDateTime = bellNotificationLocalTime.minusHours(diffInHours);

        bellComponent.clickOnNotification(reportId);
        previewTab.verifyPrintFormPreviewDisplayed(true);
        previewTab.verifyBulkPrintPDFTimestamp(expectedPDFDateTime).verifyDownloadPDF();
    }

}