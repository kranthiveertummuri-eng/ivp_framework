package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.E2B_R2;

public class UploadUniqueFileToInboxAffiliateIntakeTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-27829"))
    @Description("Inbox status \"Affiliate Intake\" -> Inbox owner = Current Affiliate User -> Upload new document " +
            "-> The new document should be displayed in the Source document grid with \"Protected\" toggle = FALSE")
    @Test(enabled = false)
    public void uploadUniqueFileToInboxAffiliateIntakeTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new UploadUniqueFileFeature(inbox, List.of(FileUtil.getE2BFileByName(E2B_R2))))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }
}
