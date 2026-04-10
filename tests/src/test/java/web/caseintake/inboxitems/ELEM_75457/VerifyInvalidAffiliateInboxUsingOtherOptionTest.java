package web.caseintake.inboxitems.ELEM_75457;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxAsInvalidUsingOtherOptionFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class VerifyInvalidAffiliateInboxUsingOtherOptionTest extends CIBaseWebTest {

    private final static String COMMENT = RandomString.make(85);

    @TmsLinks({@TmsLink("ELEM-75774")})
    @Description("Inbox item -> Status \"Affiliate Intake\" -> Marking Inbox record as invalid via \"Other\" value ->" +
            "'Invalid Justification - Other Reason' text field should be appear")
    @Test(enabled = false)
    public void verifyInvalidAffiliateInboxUsingOtherOptionTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new VerifyInboxAsInvalidUsingOtherOptionFeature(globalInbox, COMMENT))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

}
