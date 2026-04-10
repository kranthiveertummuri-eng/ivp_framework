package web.caseintake.inboxitems.ELEM_92124;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;

public class VerifyPartiallyDisabledProtectTogglesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-93712")})
    @Description("CI | AFF Email Inbox | Source Document | UnProtect All | Documents toggle are disabled partially")
    @Test(groups = {"ELEM-93712", "V6", "SanityV7", "Email", "Affiliate"}, enabled = false)
    public void verifyPartiallyDisabledProtectTogglesTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getCIOMS1()))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySwitchOnProtectedFeature(inbox, getCIOMS1(), getCIOMS2()))
                .add(new SwitchOnProtectedAllFeature(inbox, true))
                .add(new VerifySwitchOnProtectedAllFeature(inbox, false, true))
                .add(new VerifySwitchOnProtectedFeature(inbox, getUpdatedCIOMS1(), getCIOMS2()))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private SDDto getCIOMS1() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .isEnabled(true)
                .isProtected(true)
                .build();
    }

    private SDDto getUpdatedCIOMS1() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .isEnabled(true)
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