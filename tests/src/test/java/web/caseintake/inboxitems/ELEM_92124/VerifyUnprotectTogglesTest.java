package web.caseintake.inboxitems.ELEM_92124;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchOnProtectedAllFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedAllFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;

public class VerifyUnprotectTogglesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-93479")})
    @Description("CI | Email Inbox | Source Document | UnProtect All | All Documents are Unprotected")
    @Test(groups = {"ELEM-93479", "V6", "Sanity", "SanityV7"})
    public void verifyUnprotectTogglesTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySwitchOnProtectedAllFeature(inbox, true, false))
                .add(new SwitchDocumentToProtectedFeature(inbox, getCIOMS1(), getCIOMS2()))
                .add(new SwitchOnProtectedAllFeature(inbox, true))
                .add(new SwitchDocumentToProtectedFeature(inbox, getCIOMS1(), getCIOMS2()))
                .add(new SwitchOnProtectedAllFeature(inbox, false))
                .trigger();
    }

    private SDDto getCIOMS1() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS.getName())
                .build();
    }

    private SDDto getCIOMS2() {
        return SDDto.builder()
                .fileName(DUMMY_CIOMS1.getName())
                .build();
    }

}