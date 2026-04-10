package domain.web.featuresimpl.japan.caseprocessing.bulkprint;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyCaseBulkPrintBellNotificationMessageJPFeature extends CaseItemRecordBasePage implements Feature {

    private ICaseItemRecordPage page;
    private boolean isClickBellNotification;
    private String intakeItems;
    private IUserMenu userMenu;

    public VerifyCaseBulkPrintBellNotificationMessageJPFeature(String intakeItems, boolean isClickBellNotification) {
        this.isClickBellNotification = isClickBellNotification;
        this.intakeItems = intakeItems;
    }

    @Override
    public void init() {
        page = openCaseListView(ItemsCategory.ALL_CASES);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    }

    @Override
    public void execute() {
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();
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
//        userMenu.clickBellNotification();

        if (isClickBellNotification) {
            bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                    .clickOnNotification(reportId)
                    .verifyDownloadPDF();
        }
    }
}