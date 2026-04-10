package web.caseintake.inboxitems.ELEM_38806;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDTableColumnsMissingFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyE2BFileTypeMissingInEmailInbox extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-40142"))
    @Description("Verify that Column E2B File Type is not displayed in SD grid for Inbox record created via Email")
    @Test(groups = {"ELEM-40142", "SanityV7", "SDTable"})
    public void verifyE2BFileTypeMissingInEmailInbox() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySDTableColumnsMissingFeature(inbox, sdDto, getMissingColumns()))
                .trigger();
    }

    private List<String> getMissingColumns() {
        return List.of("E2B File Type");
    }
}
