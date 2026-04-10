package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadExistedFileFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.JPEG_SAMPLE;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class UploadExistedFileToAs2InboxTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-57003"))
    @Description("Verify uploading file with name which exist in Source Document grid for AS2 Channel")
    @Test
    public void uploadExistedFileToAs2InboxTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        File file = FileUtil.getDifferentExtensionFileByName(JPEG_SAMPLE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inbox, List.of(file)))
                .add(new UploadExistedFileFeature(inbox, file))
                .trigger();
    }
}
