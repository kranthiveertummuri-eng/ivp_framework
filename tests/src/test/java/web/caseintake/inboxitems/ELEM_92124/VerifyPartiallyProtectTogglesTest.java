package web.caseintake.inboxitems.ELEM_92124;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;

public class VerifyPartiallyProtectTogglesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-93706")})
    @Description("CI | Email Inbox | Source Document | UnProtect All | Documents are protected partially")
    @Test(groups = {"ELEM-93706", "V6", "SanityV7", "Email", "Inbox"})
    public void verifyPartiallyProtectTogglesTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getCIOMS1()))
                .add(new VerifySwitchOnProtectedFeature(inbox, getCIOMS1(), getCIOMS2()))
                .add(new VerifySwitchOnProtectedAllFeature(inbox, true, false))
                .add(new SwitchDocumentToProtectedFeature(inbox, getCIOMS1(), getUpdatedCIOMS2()))
                .add(new SwitchOnProtectedAllFeature(inbox, false))
                .trigger();
    }

    private SDDto getCIOMS1() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .isEnabled(true)
                .isProtected(false)
                .build();
    }

    private SDDto getCIOMS2() {
        return SDDto.builder()
                .isEnabled(true)
                .isProtected(true)
                .fileName(DUMMY_CIOMS1.getName())
                .build();
    }

    private SDDto getUpdatedCIOMS2() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .isEnabled(true)
                .isProtected(false)
                .build();
    }

}