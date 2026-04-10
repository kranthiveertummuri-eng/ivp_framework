package web.caseintake.smoke.affiliatesecurity;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class AffiliateSecuritySmokeTest extends CIBaseWebTest {

    @Test
    @TmsLinks({@TmsLink("001")})
    public void verifyAffiliateFlowTest_001() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }
}
