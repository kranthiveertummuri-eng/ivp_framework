package web.caseintake.smoke.fileupload;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.JPEG_SAMPLE;

public class UploadUniqueFileToInboxInProgressTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-5623")})
    @Description("Inbox status \"In Progress\" -> Inbox owner = Current User -> Upload new document -> The new " +
            "document should be displayed in the Source document grid with \"Protected\" toggle = FALSE")
    @Test(groups = {"ELEM-5623", "Sanity", "SmokeV7", "Inbox", "FileUpload", "SanityV7"})
    public void uploadNewFileToInboxInProgressTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxTakedaItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inbox, List.of(FileUtil.getDifferentExtensionFileByName(JPEG_SAMPLE))))
                .trigger();
    }
}
