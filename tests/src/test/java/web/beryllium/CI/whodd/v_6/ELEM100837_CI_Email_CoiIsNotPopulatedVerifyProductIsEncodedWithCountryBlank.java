package web.beryllium.CI.whodd.v_6;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM100837_100841_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM100837_CI_Email_CoiIsNotPopulatedVerifyProductIsEncodedWithCountryBlank extends CIBaseWebTest {
    SDDto sdDto;
    private static final String ATTACHMENT_FILE_NAME = "CIOMS_ELEM100837.pdf";

    @TmsLinks({@TmsLink("ELEM-100837")})
    @Test(groups = {"Beryllium", "ELEM-100837", "Regression", "English", "V6"},
            alwaysRun = true, description = "V6 | CI | WHODD - Auto-encoding | Email Flow > CIOMS | COI is not populated -> Verify Product is encoded with Country = Blank")
    public void ELEM100837_CI() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdDto = getSdModelByFileName(ATTACHMENT_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ELEM100837_100841_Impl(
                        "Ventress",
                        "Ventress",
                        "Salbutamol sulfate",
                        true,
                        "",
                        "",
                        "",
                        "Not specified"
                )).trigger();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }

}
