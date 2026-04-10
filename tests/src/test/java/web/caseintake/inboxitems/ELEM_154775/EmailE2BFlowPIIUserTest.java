package web.caseintake.inboxitems.ELEM_154775;

import data.dto.PIISecurityBooleanDto;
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
import static utils.E2bFormUtil.getUniqueEmailE2bForm;

public class EmailE2BFlowPIIUserTest extends NoLoginWebTest {
    File manualSdDto;
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-159407")})
    @Description("CI | Email E2B | PII User | Verify Contains PII checkbox is checked by default for Email sources and unchecked by default for SD files uploaded manually")
    @Test(groups = {"ELEM-159407", "SmokeV8", "Formal", "Regression"})
    public void emailE2BFlowPIIUserTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueEmailE2bForm();
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(file);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new UploadUniqueFileFeature(inbox, List.of(manualSdDto)))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyBoxPreviewerFeature(inbox, getSDModel()))
                .add(new VerifyPIIAndRedactedDocumentSecurityFeature(getSDModel(),sdDTO()))
                .add(new VerifyPIIAndRedactedDocumentSecurityFeature(getRedactedSDModel(), redactedSdDTO()))
                .add(new VerifyManuallyUploadedSecurityFeature(getManualSDModel(), manualSdDTO()))
                .trigger();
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
    private PIISecurityBooleanDto sdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPII(true)
                .containsPIIAfterEdit(false)
                .containsPIIEnabled(true)
                .addToAllEnabled(true)
                .addToAll(true)
                .build();
    }
    private PIISecurityBooleanDto redactedSdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPII(false)
                .containsPIIAfterEdit(false)
                .containsPIIEnabled(true)
                .addToAllEnabled(false)
                .addToAll(false)
                .build();
    }
    private PIISecurityBooleanDto manualSdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPIIEnabled(true)
                .containsPIIAfterEdit(true)
                .addToAllEnabled(true).build();
    }
}
