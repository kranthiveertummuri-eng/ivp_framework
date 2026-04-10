package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsInvalidFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class MarkInboxAsInvalidTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-36725"), @TmsLink("ELEM-27858"), @TmsLink("ELEM-36731")})
    @Description("Verify that user is able to change Inbox record status to invalid")
    @Test(groups = {"ELEM-36725", "ELEM-27858", "ELEM-36731", "ELEM-36732", "Sanity", "SanityV7", "Affiliate", "Email"})
    public void markInboxAsInvalidTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxAsInvalidFeature(globalInbox, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .trigger();
    }
}
