package web.caseintake.inboxitems.ELEM_150090;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class ELEM_159850_VerifyUploadDocumentInE2BTest extends NoLoginWebTest {
    File manualSdDto;
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-159850"), @TmsLink("ELEM-159852"), @TmsLink("ELEM-159854")})
    @Description("E2B Flow | Inbox | Verify user is able to upload SD document to inbox")
    @Test(groups = {"ELEM-159850","ELEM-159852","ELEM-159854", "FormalV8", "RegressionV8"})
    public void eLEM_159850_VerifyUploadDocumentInE2BTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bR2Form();
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new UploadUniqueFileFeature(inbox, List.of(manualSdDto)))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyBoxPreviewerFeature(inbox, getSDModel()))
                .trigger();
    }
    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(inbox.getFileName())
                .documentStatus("Extracted")
                .build();
    }
}