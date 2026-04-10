package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.FileUtil.getDifferentExtensionFilesByName;

public class UploadUniqueFileToAs2InboxTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-56998"))
    @Description("Verify that user is able to upload document for AS2 Channel")
    @Test
    public void uploadUniqueFileToAs2InboxTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inbox, getUploadedFiles()))
                .trigger();
    }

    private List<File> getUploadedFiles() {
        return getDifferentExtensionFilesByName(List.of(XLS_SAMPLE, TXT_SAMPLE, TIF_SAMPLE, DOC_SAMPLE, RTF_SAMPLE));
    }
}
