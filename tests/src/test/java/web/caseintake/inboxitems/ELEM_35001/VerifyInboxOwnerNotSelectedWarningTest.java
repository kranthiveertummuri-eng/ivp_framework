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

import static org.apache.commons.lang3.StringUtils.EMPTY;

public class VerifyInboxOwnerNotSelectedWarningTest extends CIBaseWebTest {
    private final static String WARNING = "Enter a new owner for this record";

    @TmsLinks(@TmsLink("ELEM-36839"))
    @Description("Verify that warning message is displayed if the new owner of the Inbox record is not selected")
    @Test
    public void verifyInboxOwnerNotSelectedNewWarningTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxReassignmentWarningFeature(globalInbox, EMPTY, WARNING))
                .trigger();
    }
}
