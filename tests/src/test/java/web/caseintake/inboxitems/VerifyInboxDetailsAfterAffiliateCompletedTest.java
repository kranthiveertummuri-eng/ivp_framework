package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxRow;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;


public class VerifyInboxDetailsAfterAffiliateCompletedTest extends CIBaseWebTest {

    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-27665"))
    @Description("The owner of the Inbox record is changed from current user to default Queue \"Not Assigned\" after " +
            "clicking the button \"Affiliate Complete\"")
    @Test(enabled = false)
    public void verifyInboxDetailsAfterAffiliateCompleteTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new MarkInboxAsAffiliateComplete(getModel()))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyInboxRow(getExpectedModel()))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .inboxItem(inbox.getInboxItem())
                .ownerLastName("")
                .itemStatus(ItemStatus.AFFILIATE_NEW)
                .build();
    }

    private InboxComponentModel getModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
                .ownerLastName(AppUser.IT_AFFILIATE_USER.getName())
                .build()
                .editOf(getInitialModel());
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_COMPLETE)
                .build();
    }
}