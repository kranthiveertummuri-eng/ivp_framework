package web.caseintake.smokeconfluence;

import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class AffiliateAvailabilityAffNewTest extends CIBaseWebTest {

    @TmsLink("1")
    @Description("Access US GBL to AFF")
    @Test
    public void verifyAffiliateAvailabilityAffNewTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .trigger();
    }
}
