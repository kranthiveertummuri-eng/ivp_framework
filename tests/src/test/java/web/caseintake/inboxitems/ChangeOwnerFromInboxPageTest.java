package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import io.qameta.allure.Description;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class ChangeOwnerFromInboxPageTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    //    @TmsLinks(@TmsLink("ELEM-27715"))
    @Description("Possibility to change the owner of the Inbox record with \"Status\" = \"Affiliate New\" " +
            "from Inbox Record Page \"Not Assigned\" to current user")
    @Test(enabled = false)
    public void changeOwnerFromInboxPageTest() {
        inboxItemModel = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
                .build()
                .editOf(inboxItemModel);
    }
}
