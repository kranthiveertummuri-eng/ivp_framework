package web.caseintake.inboxitems.ELEM_92124;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchOnProtectedAllFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedAllFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.*;

public class VerifyUnprotectAllToggleTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-93395")})
    @Description("CI | Email Inbox | Source Document | UnProtect All | Default Toggle Behavior")
    @Test(groups = {"V6"})
    public void verifyUnprotectAllToggleTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySwitchOnProtectedFeature(inbox, getDefaultCIOMS(), getDefaultTakeda(), getDefaultImage()))
                .add(new VerifySwitchOnProtectedAllFeature(inbox, true, false))
                .add(new SwitchOnProtectedAllFeature(inbox, true))
                .add(new VerifySwitchOnProtectedFeature(inbox, getDefaultCIOMS()))
                .add(new VerifySwitchOnProtectedFeature(inbox, getCIOMS(), getTakeda(), getImage()))
                .add(new SwitchOnProtectedAllFeature(inbox, false))
                .add(new VerifySwitchOnProtectedFeature(inbox, getDefaultCIOMS(), getDefaultTakeda(), getDefaultImage()))
                .trigger();
    }

    private SDDto getDefaultCIOMS() {
        return SDDto.builder()
                .fileName(CIOMS.getName())
                .isProtected(true)
                .isEnabled(true)
                .build();
    }

    private SDDto getCIOMS() {
        return SDDto.builder()
                .fileName(CIOMS.getName())
                .isProtected(false)
                .isEnabled(true)
                .build();
    }

    private SDDto getDefaultTakeda() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .isProtected(true)
                .isEnabled(true)
                .build();
    }

    private SDDto getTakeda() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .isProtected(false)
                .isEnabled(true)
                .build();
    }

    private SDDto getDefaultImage() {
        return SDDto.builder()
                .fileName(JPEG_SAMPLE.getName())
                .isProtected(true)
                .isEnabled(true)
                .build();
    }

    private SDDto getImage() {
        return SDDto.builder()
                .fileName(JPEG_SAMPLE.getName())
                .isProtected(false)
                .isEnabled(true)
                .build();
    }
}
