package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.sleep;
import static org.testng.Assert.assertTrue;

public class VerifyCaseCreatedNotificationFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private EssExpRequestModel essExpRequestModel;

    public VerifyCaseCreatedNotificationFeature(InboxComponentModel model, EssExpRequestModel essExpRequestModel) {
        this.model = model;
        this.essExpRequestModel = essExpRequestModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
        IBellNotificationOverlay bellComponent = userMenu.clickBellNotification();

        String caseId = essExpRequestModel.body.getSafetySystemCaseId();// getCaseIdByIntakeId(model.getIntakeItem());

        String notificationMessage = String.format("New Case %s from %s has been successfully created as per your request", caseId, model.getIntakeItem());

        int count = 0;
        while (!bellComponent.verifyNotificationDisplayed(notificationMessage) & count < 30) {
            sleep(10000);
            actions().sendKeys(Keys.ESCAPE).perform();
            userMenu.clickBellNotification();
            count++;
        }
        assertTrue(bellComponent.verifyNotificationDisplayed(notificationMessage), "Bell notification is not displayed");
    }
}