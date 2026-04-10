package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkRecordAsAcceptedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyActionButtonExist;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class MultifunctionalBtnNotVisibleOnInboxTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-36735"))
    @Description("Verify that multi-functional button is not visible in Inbox record header")
    @Test
    public void multifunctionalBtnNotVisibleOnInboxTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        InboxComponentModel globalInbox2 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyActionButtonExist(globalInbox, false))
                .add(new ChangeOwnerFromRecordFeature(globalInbox2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new SwitchDocumentToProtectedFeature(globalInbox2, sdDto))
                .add(new MarkRecordAsAcceptedFeature(globalInbox2))
                .add(new VerifyActionButtonExist(globalInbox2, false))
                .trigger();
    }
}
