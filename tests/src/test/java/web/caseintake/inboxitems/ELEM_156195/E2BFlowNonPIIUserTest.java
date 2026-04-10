package web.caseintake.inboxitems.ELEM_156195;

import data.dto.PIISecurityBooleanDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.E2B_PVI_FULL;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class E2BFlowNonPIIUserTest extends CIBaseWebTest {
    File manualSdDto;
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-158748")})
    @Description("CI | E2B | Non-PII User | Verify the Contains PII checkbox's functionality for redacted, Manually uploaded and source documents.")
    @Test(groups = {"ELEM-158748", "SmokeV8"})
    public void e2BFlowNonPIIUserTest() {
        File file = getUniqueE2bPviForm(E2B_PVI_FULL);
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        TestContext.setAppUser(AppUser.US_GLOBAL_INTAKE_USER_2);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new UploadUniqueFileFeature(inbox, List.of(manualSdDto)))
                .add(new VerifyNonPIIUserOriginalDocumentFeature(getSDModel()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyBoxPreviewerFeature(inbox, getManualSDModel()))
                .add(new VerifyPIIAndRedactedDocumentSecurityFeature(getRedactedSDModel(), redactedSdDTO()))
                .add(new VerifyManuallyUploadedSecurityFeature(getManualSDModel(), manualSdDTO()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }

    private SDDto getManualSDModel() {
        return SDDto.builder()
                .fileName(manualSdDto.getName())
                .build();
    }
    private SDDto getRedactedSDModel() {
        return SDDto.builder()
                .fileName("Redacted_"+inbox.getFileName().replace(".xml", "_001.xml"))
                .documentStatus("Extracted")
                .build();
    }
    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(inbox.getFileName())
                .documentStatus("Extracted")
                .build();
    }
    private PIISecurityBooleanDto redactedSdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPII(false)
                .containsPIIAfterEdit(false)
                .containsPIIEnabled(false)
                .addToAllEnabled(false)
                .addToAll(false).build();
    }
    private PIISecurityBooleanDto manualSdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPIIEnabled(false)
                .containsPIIAfterEdit(false)
                .addToAllEnabled(true).build();
    }
}
