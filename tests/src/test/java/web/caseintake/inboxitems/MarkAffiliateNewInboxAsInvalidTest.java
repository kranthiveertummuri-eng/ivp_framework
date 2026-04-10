package web.caseintake.inboxitems;

import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyActionButtonExist;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyMarkAsInvalidButtonDisplayed;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class MarkAffiliateNewInboxAsInvalidTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-27903"))
    @Description("Verify user not able to mark Inbox Item with \"Inbox Status\" = \"Affiliate New\" as Invalid")
    @Test(enabled = false)
    public void markAffiliateInboxAsInvalidTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        //User deprecated
//        UserModel affiliateIntakeUserModel = new ConsumerUserDataRepo().getItAffiliateIntakeUser_1();
        add(new VerifyActionButtonExist(getInbox(), true))
                .add(new VerifyMarkAsInvalidButtonDisplayed(inbox, false));
//                .trigger(affiliateIntakeUserModel);
    }

    private InboxComponentModel getInbox() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_NEW)
                .build()
                .editOf(inbox);
    }
}
