package domain.web.featuresimpl.japan.caseprocessing.bulkprint;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import java.time.LocalDateTime;
import java.util.TimeZone;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyCPBulkPrintTimestampJPFeature extends CaseItemRecordBasePage implements Feature {

    private final String intakeItems;
    private IUserMenu userMenu;
    private final AppUser userModel;
    IFormPrintPreviewTab previewTab;


    public VerifyCPBulkPrintTimestampJPFeature(String intakeItems, AppUser user) {
        this.intakeItems = intakeItems;
        this.userModel = user;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        previewTab = CaseIntakePageFactory.getFormPrintPreviewJPTab();
    }

    @Override
    public void execute() {
        userMenu.clickBellNotification();
        IBellNotificationOverlay bellComponent = CaseIntakePageFactory.getWrappedBellNotificationJpOverlay();
        String reportId = SOQLHelpers.getBulkCasePrintReportId(intakeItems, false);
        String notificationMessage = String.format("一括印刷ジョブ\n" +
                "BLKPDF -%s\n" +
                "正常に生成されました", reportId);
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

        bellComponent.clickOnNotification(reportId).verifyDownloadPDF();
        previewTab.verifyPrintFormPreviewDisplayed(true);
    }

}