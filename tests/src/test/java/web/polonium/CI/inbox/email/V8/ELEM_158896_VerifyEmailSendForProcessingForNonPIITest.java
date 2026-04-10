package web.polonium.CI.inbox.email.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.*;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_158896_VerifyEmailSendForProcessingForNonPIITest extends CIBaseWebTest {
    SDDto sdDto;
    File manualSdDto;
    SDDto getSDModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158896_CI() {
        sdDto = getSdModelByFileName(CIOMS);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS_JP);
        getSDModel =SDDto.builder().fileName(sdDto.getFileName()).build();
    }

    @TmsLinks({@TmsLink("ELEM-158896")})
    @Description("CI | Email Flow | Non-PII | Verify the NON-PII user will be unable to send documents for processing and translation.")
    @Test(groups = {"ELEM-158896", "FormalV8", "RegressionV8", "V8", "English"})
    public void ELEM_158896_VerifyEmailSendForProcessingForNonPIITest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new ValidateSendForProcessingNonPIIFeature(manualSdDto, 1))
                .add(new VerifyNonPIIUserOriginalDocumentFeature(getSDModel))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);
    }
}
