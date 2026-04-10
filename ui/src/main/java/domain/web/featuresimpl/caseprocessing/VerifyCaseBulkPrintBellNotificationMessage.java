package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.FeatureContext;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyCaseBulkPrintBellNotificationMessage extends CaseItemRecordBasePage implements Feature {

    private boolean isClickBellNotification;
    private String intakeItems;
    private IUserMenu userMenu;

    public VerifyCaseBulkPrintBellNotificationMessage(String intakeItems, boolean isClickBellNotification) {
        this.isClickBellNotification = isClickBellNotification;
        this.intakeItems = intakeItems;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.RECENTLY_VIEWED);
        userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    }

    @Override
    public void execute() {
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();
        String selectedCases = FeatureContext.getObjectFromContext(FeatureContext.Entity.SELECTED_ITEMS);
        String reportId = SOQLHelpers.getBulkCasePrintReportId(selectedCases, false);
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
//        userMenu.clickBellNotification();

        if (isClickBellNotification) {
            bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                    .clickOnNotification(reportId)
                    .verifyDownloadPDF();
        }
    }
}