package web.caseintake.inboxitems.ELEM_38414;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxReassignmentWarningFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class UserChangeInboxOwnershipToAnotherBuUserTest extends CIBaseWebTest {
    private static final String WARNING = "Ownership assignment is limited to the users within the same business unit";

    @TmsLinks(@TmsLink("ELEM-41851"))
    @Description("When User want to change Owner of another Inbox record, where assigned owner -> " +
            "the system providing error message")
    @Test
    public void userChangeInboxOwnershipToAnotherBuUserTest() {
        final InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_2))
                .add(new VerifyInboxReassignmentWarningFeature(globalInbox, AppUser.CASE_INTAKE_EU_USER1.getName(), WARNING))
                .trigger();
    }
}
