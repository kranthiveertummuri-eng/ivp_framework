package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAffiliateNewInboxFunctionalityFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;


public class AffiliateNewInboxFunctionalityTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-27840"))
    @Description("Page layout for Inbox record with the \"Email\" channel and Status = \"Affiliate New\" has " +
            "appropriate enabled and disabled functionality")
    @Test(groups = {"Affiliate", "Inbox", "Email"}, enabled = false)
    public void affiliateNewInboxFunctionalityTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new VerifyAffiliateNewInboxFunctionalityFeature(getInbox(), sdDto))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private InboxComponentModel getInbox() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_NEW)
                .build()
                .editOf(inbox);
    }
}
