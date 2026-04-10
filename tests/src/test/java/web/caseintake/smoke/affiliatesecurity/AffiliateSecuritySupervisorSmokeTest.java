package web.caseintake.smoke.affiliatesecurity;

import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToAffiliateCompleteInboxRecord;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class AffiliateSecuritySupervisorSmokeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-119017")})
    @Description("CI | Email Inbox | IT Affiliate | Affiliate Flow")
    @Test(groups = {"Email", "Inbox", "Regression", "Smoke", "Affiliate", "Email"}, enabled = false)
    public void verifyAffiliateSecuritySupervisorSmokeTest_002() {
//        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealItAffiliateEmailInboxItem();
//        UserModel italyAffiliateUser = UserHelper.UserClient.createItAffiliateIntakeUser_1();
//        UserModel italyAffiliateSupervisor = UserHelper.UserClient.createItAffiliateIntakeSupervisorUser();

//        SDDto sdDto = getSdModelByFileName(CIOMS);
//        add(new ChangeOwnerFromRecordFeature(inbox, italyAffiliateUser.getUserFullName()))
//                .add(new ChangeOwnerFromRecordFeature(inbox, italyAffiliateSupervisor.getUserFullName()))
//                .add(new LoginAsUser(italyAffiliateSupervisor))
//                add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
//                .add(new MarkInboxAsAffiliateComplete(inbox))
//                .add(new VerifyAccessToAffiliateCompleteInboxRecord(inbox, true))
//                .trigger(italyAffiliateUser);
    }
}
