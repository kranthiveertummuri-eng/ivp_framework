package web.caseintake.smoke.affiliatesecurity;

import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class AffiliateAvailabilityAffNewTest extends CIBaseWebTest {

    @Test
    @TmsLinks({@TmsLink("")})
    public void verifyAffiliateAvailabilityAffNewTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
        add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .trigger();
    }
}
