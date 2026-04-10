package web.caseintake.inboxitems.ELEM_6126;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupAndOpenIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class AcceptSourceGroupByAcceptButtonTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-6630"), @TmsLink("ELEM-6496")})
    @Description("A Source Group was accepted by user via clicking the \"Accept Group\" button")
    @Test(groups = {"ELEM-6630", "ELEM-6496", "SanityV7", "Inbox"})
    public void acceptedSourceGroupByAcceptButton() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new AcceptSourceGroupAndOpenIntakeFeature(inbox, sdDto))
                .trigger();
    }
}
