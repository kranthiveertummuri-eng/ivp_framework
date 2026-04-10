package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUnsupportedFileFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.JSON_SAMPLE;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class UploadUnsupportedFileToAs2InboxTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-57002"))
    @Description("Verify that user is not able to upload unsupported document for AS2 Channel")
    @Test
    public void uploadUnsupportedFileToAs2InboxTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        File file = FileUtil.getDifferentExtensionFileByName(JSON_SAMPLE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUnsupportedFileFeature(inbox, file))
                .trigger();
    }
}
