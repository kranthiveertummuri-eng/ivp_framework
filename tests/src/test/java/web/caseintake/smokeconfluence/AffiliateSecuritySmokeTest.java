package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.E2B_R2;
import static utils.FileUtil.getSdModelByFileName;

public class AffiliateSecuritySmokeTest extends CIBaseWebTest {

    SDDto sdDto;

    @TmsLink("2")
    @Description("Access Aff User 1 to US GBL record")
    @Test
    public void verifyAffiliateFlowTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
        sdDto = getSdModelByFileName(E2B_R2);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new UploadUniqueFileFeature(inbox, List.of(FileUtil.getE2BFileByName(E2B_R2))))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, false))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }
}
