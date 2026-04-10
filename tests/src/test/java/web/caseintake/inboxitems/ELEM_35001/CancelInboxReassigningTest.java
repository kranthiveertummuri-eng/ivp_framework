package web.caseintake.inboxitems.ELEM_35001;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.CancelInboxReassigningFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.ItemStatus.NEW;
import static helpers.EnvironmentHelper.ENV;

public class CancelInboxReassigningTest extends CIBaseWebTest {
    private InboxComponentModel globalInbox;

    @TmsLinks(@TmsLink("ELEM-36847"))
    @Description("Verify that Inbox record owner is not assigned if user press 'Cancel' button on 'Change owner' window")
    @Test
    public void cancelInboxReassigningTest() {
        globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new CancelInboxReassigningFeature(getGlobalEmailInbox(), StringUtils.substringBeforeLast(ENV.getUsGlobalBuName(), "-").concat("-US-INBOX"), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
    }
    private InboxComponentModel getGlobalEmailInbox() {
        return InboxComponentModel.builder()
                .itemStatus(NEW)
                .build().editOf(globalInbox);
    }
}
