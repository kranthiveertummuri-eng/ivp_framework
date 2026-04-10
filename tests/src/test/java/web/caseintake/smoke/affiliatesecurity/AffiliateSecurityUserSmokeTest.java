package web.caseintake.smoke.affiliatesecurity;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class AffiliateSecurityUserSmokeTest extends CIBaseWebTest {

    @Test
    @TmsLinks({@TmsLink("003")})
    public void verifyAffiliateSecurityUserSmokeTest_003() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new LoginAnotherUserFeature(AppUser.IT_AFFILIATE_USER))
                .add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }
}
