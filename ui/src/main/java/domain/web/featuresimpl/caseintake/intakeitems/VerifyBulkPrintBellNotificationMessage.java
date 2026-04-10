package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyBulkPrintBellNotificationMessage extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isClickBellNotification;
    private String intakeItems;
    private IUserMenu userMenu;

    public VerifyBulkPrintBellNotificationMessage(String intakeItems, boolean isClickBellNotification) {
        this.isClickBellNotification = isClickBellNotification;
        this.intakeItems = intakeItems;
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
        String notificationMessage = String.format(LocalizationUtils.translate("Bulk Print Job") +"\n"+
                "BLKPDF -%s\n" +
                LocalizationUtils.translate("Successfully Generated"), reportId);
        int count = 0;
        while (!bellComponent.verifyNotificationDisplayed(reportId) & count < 30) {
            sleep(15000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }
        if (isClickBellNotification) {
            bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                    .clickOnNotification(reportId)
                    .verifyDownloadPDF();
        }
    }
}