package web.caseintake.inboxitems.ELEM_92124;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedAllFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;

public class VerifyDisabledProtectTogglesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-93710")})
    @Description("CI | AFF Inbox | Source Document | UnProtect All | All documents toggle are protected and disabled")
    @Test(groups = {"V6"}, enabled = false)
    public void verifyDisabledProtectTogglesTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySwitchOnProtectedFeature(inbox, getCIOMS1(), getCIOMS2()))
                .add(new VerifySwitchOnProtectedAllFeature(inbox, false, false))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private SDDto getCIOMS1() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .isEnabled(false)
                .isProtected(false)
                .build();
    }

    private SDDto getCIOMS2() {
        return SDDto.builder()
                .isEnabled(false)
                .isProtected(true)
                .fileName(DUMMY_CIOMS1.getName())
                .build();
    }
}