package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import org.openqa.selenium.Keys;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyPrintReportNotificationFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private String intakeNumber;

    public VerifyPrintReportNotificationFeature(InboxComponentModel model) {
        this.model = model;
        this.intakeNumber = model.getIntakeItem();
    }

    public VerifyPrintReportNotificationFeature(String intakeNumber) {
        this.intakeNumber = intakeNumber;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();

        String reportId = SOQLHelpers.gePrintReportId(intakeNumber, true);

        String notificationMessage = String.format("%s - Print Job\n" +
                "Unique Id: %s\n" +
                "Successfully Generated", intakeNumber, reportId);

        int count = 0;
        while (!bellComponent.verifyNotificationDisplayed(reportId) & count < 30) {
            sleep(15000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }

        bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                .clickOnNotification(reportId)
                .verifyDownloadPDF();
    }
}