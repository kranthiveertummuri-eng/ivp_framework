package web.caseintake.inboxitems.ELEM_38414;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class UserChangeInboxOwnershipToSameBuUserTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-41969"))
    @Description("After an owner is assigned to an Inbox record -> Owner of the Inbox record change to different " +
            "owner/user with in same BU")
    @Test(groups = {"ELEM-41969", "SanityV7", "Inbox"})
    public void userChangeInboxOwnershipToAnotherBuUserTest() {
        final InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .trigger();
    }
}
