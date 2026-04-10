package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.TAKEDA;
import static utils.FileUtil.getSdModelByFileName;
import static web.caseintake.helpers.InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem;

public class OpenEphesoftFromInboxRecordPageTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-5722"), @TmsLink("ELEM-5728"), @TmsLink("ELEM-5816"), @TmsLink("ELEM-17645"), @TmsLink("ELEM-5865")})
    @Description("Possibility to open Ephesoft from Inbox record page Layout in new tab")
    @Test
    public void verifyEphesoftIFrameOpenTest() {
        InboxComponentModel inboxItemModel = createRealGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(TAKEDA);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inboxItemModel, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inboxItemModel, sdDto))
                .trigger();
    }
}