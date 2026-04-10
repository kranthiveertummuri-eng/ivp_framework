package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.Keys;
import utils.TestContext;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;

public class VerifyCasePrintReportNotificationFeature extends CaseItemRecordBasePage implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private String caseNumber;

    public VerifyCasePrintReportNotificationFeature(InboxComponentModel model) {
        this.model = model;
        this.caseNumber = model.getCaseNumber();

    }

    public VerifyCasePrintReportNotificationFeature() {
        this.caseNumber = TestContext.getCaseNumber();
    }

    @Override
    public void init() {
        if(Objects.nonNull(model)) {
            openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
        }
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();

        String reportId = SOQLHelpers.gePrintReportId(caseNumber, false);

        String notificationMessage = String.format("Case - %s - Print Job\n" +
                "Unique Id: %s\n" +
                "Successfully Generated", caseNumber, reportId);

        int count = 0;
        while (!bellComponent.verifyNotificationDisplayed(reportId) & count < 30) {
            sleep(10000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }

        Selenide.refresh();
        Selenide.sleep(60000);
        userMenu.clickBellNotification();

        bellComponent.verifyPrintNotificationDisplayed(notificationMessage)
                .clickOnNotification(reportId)
                .verifyDownloadPDF();
    }
}