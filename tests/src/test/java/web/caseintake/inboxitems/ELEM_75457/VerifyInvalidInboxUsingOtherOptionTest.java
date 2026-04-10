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

public class VerifyInvalidInboxUsingOtherOptionTest extends CIBaseWebTest {

    private static final int COMMENT_CHARACTERS_LIMIT = 100;
    private final static String COMMENT = RandomString.make(COMMENT_CHARACTERS_LIMIT + 5);

    @TmsLinks({@TmsLink("ELEM-75756"), @TmsLink("ELEM-75757")})
    @Description("Add Invalid justification text upon marking an Inbox as Invalid")
    @Test
    public void verifyInvalidInboxUsingOtherOptionTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxAsInvalidUsingOtherOptionFeature(globalInbox, COMMENT))
                .trigger();
    }
}
