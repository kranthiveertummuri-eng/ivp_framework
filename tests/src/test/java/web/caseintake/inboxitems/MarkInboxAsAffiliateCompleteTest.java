package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class MarkInboxAsAffiliateCompleteTest extends CIBaseWebTest {

    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-27715"))
    @Description("Inbox record with \"Email\" channel > Possibility to marking Inbox Item as \"Affiliate Complete\"")
    @Test(enabled = false)
    public void markInboxAsAffiliateCompleteTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new MarkInboxAsAffiliateComplete(getExpectedModel()))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
//                .ownerLastName(affiliateIntakeUserModel.getUserFullName())
                .build()
                .editOf(inbox);
    }
}
