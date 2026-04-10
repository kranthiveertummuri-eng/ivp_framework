package domain.web.featuresimpl.japan.caseintake.bulkprint;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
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


public class VerifyBulkPrintPDFTimestampJPFeature extends IntakeRecordBaseFeature implements Feature {

    private IFormPrintPreviewTab previewTab;
    private final String intakeItems;
    private IUserMenu userMenu;
    private final AppUser userModel;

    public VerifyBulkPrintPDFTimestampJPFeature(String intakeItems, AppUser userModel) {
        this.intakeItems = intakeItems;
        this.userModel = userModel;
    }

    @Override
    public void init() {
        openIntakeListView(ItemsCategory.GENERAL);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        previewTab = CaseIntakePageFactory.getFormPrintPreviewJPTab();
    }

    @Override
    public void execute() {
        userMenu.clickBellNotification();
        String reportId = SOQLHelpers.getBulkPrintReportId(intakeItems, true);
        String notificationMessage = String.format("一括印刷ジョブ\n" +
                    "BLKPDF -%s\n" +
                    "正常に生成されました", reportId);
        int count = 0;
        IBellNotificationOverlay bellComponent = CaseIntakePageFactory.getWrappedBellNotificationJpOverlay();

        while (!bellComponent.verifyNotificationDisplayed(reportId) & count < 30) {
            sleep(15000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }
        String userTimezone = SOQLHelpers.getUserTimezoneByUsername(userModel.getUsername());
        LocalDateTime userTimezoneLocalTime = LocalDateTime.now(ZoneId.of(userTimezone));
        LocalDateTime utcTime = LocalDateTime.now(ZoneId.of("Etc/GMT+1"));
        long diffInHours = ChronoUnit.HOURS.between(utcTime, userTimezoneLocalTime);

        LocalDateTime bellNotificationLocalTime = bellComponent.getTimestampFromBellNotification(notificationMessage);
        LocalDateTime expectedPDFDateTime = bellNotificationLocalTime.minusHours(diffInHours);
        bellComponent.clickOnNotification(reportId).verifyDownloadPDF();

        previewTab.verifyPrintFormPreviewDisplayed(true);
        previewTab.verifyBulkPrintPDFTimestamp(expectedPDFDateTime);
    }
}
