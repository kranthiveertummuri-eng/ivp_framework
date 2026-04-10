package web.caseintake.inboxitems.ELEM_35001;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxReassignmentWarningFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;

public class AssignInboxToCurrentOwnerTest extends CIBaseWebTest {
    private InboxComponentModel globalInbox;

    @TmsLinks(@TmsLink("ELEM-36846"))
    @Description("Verify that warning message is displayed if the new owner of the Inbox record = current owner")
    @Test(groups = {"ELEM-36846", "SanityV7", "Inbox"})
    public void assignInboxToCurrentOwnerTest() {
        globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxReassignmentWarningFeature(getGlobalEmailInbox(), AppUser.US_GLOBAL_INTAKE_USER_1.getName(), getPersonalizedWarning(AppUser.US_GLOBAL_INTAKE_USER_1)))
                .trigger();
    }

    private InboxComponentModel getGlobalEmailInbox() {
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .build().editOf(globalInbox);
    }

    private String getPersonalizedWarning(AppUser user) {
        return String.format("%s already owns this record", user.getName());
    }
}
