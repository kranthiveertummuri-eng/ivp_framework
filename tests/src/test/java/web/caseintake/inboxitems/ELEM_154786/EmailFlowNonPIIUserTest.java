package web.caseintake.inboxitems.ELEM_154786;

import data.dto.PIISecurityBooleanDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.*;
import static utils.FileUtil.getSdModelByFileName;

public class EmailFlowNonPIIUserTest extends CIBaseWebTest {
    SDDto sdDto;
    File manualSdDto;

    @TmsLinks({@TmsLink("ELEM-158747")})
    @Description("CI | Email Flow | Non-PII User | Verify the Contains PII checkbox's functionality for redacted, Manually uploaded and source documents.")
    @Test(groups = {"ELEM-158747", "SmokeV8"})
    public void emailFlowNonPIIUserTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS_JP);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new VerifyNonPIIUserOriginalDocumentFeature(sdDto))
                .add(new UploadUniqueFileFeature(inbox, List.of(manualSdDto)))
                .add(new VerifyBoxPreviewerFeature(inbox, getSDModel()))
                .add(new VerifyManuallyUploadedSecurityFeature(getSDModel(), manualSdDTO()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(manualSdDto.getName())
                .build();
    }

    private PIISecurityBooleanDto manualSdDTO(){
        return PIISecurityBooleanDto.builder()
                .containsPIIEnabled(false)
                .containsPIIAfterEdit(false)
                .addToAllEnabled(true).build();
    }
}
