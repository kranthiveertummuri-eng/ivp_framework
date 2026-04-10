package web.caseintake.inboxitems.ELEM_154775;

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
import static utils.E2bFormUtil.getUniqueEmailE2bForm;

public class EmailE2BFlowNonPIIUserTest extends CIBaseWebTest {
    File manualSdDto;
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-158910")})
    @Description("CI | Email E2B | Non-PII | Verify the NON-PII user will be unable to Mark the SD Files Invalid.")
    @Test(groups = {"ELEM-158910", "SmokeV8", "Formal", "Regression"})
    public void emailE2BFlowNonPIIUserTest() {
        File file = getUniqueEmailE2bForm();
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(file);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        TestContext.setAppUser(AppUser.US_GLOBAL_INTAKE_USER_2);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new UploadUniqueFileFeature(inbox, List.of(manualSdDto)))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyNonPIIUserOriginalDocumentFeature(getSDModel()))
                .add(new VerifyBoxPreviewerFeature(inbox, getManualSDModel()))
                .add(new VerifyPIIAndRedactedDocumentSecurityFeature(getRedactedSDModel(), redactedSdDTO()))
                .add(new VerifyManuallyUploadedSecurityFeature(getManualSDModel(), manualSdDTO()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }

    private SDDto getManualSDModel() {
        return SDDto.builder()
                .documentValidity("ADVERSE REACTION REPORT")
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
