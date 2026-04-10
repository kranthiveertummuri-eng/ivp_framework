package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM125991_125992_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_125992_CI_Email_ProductNameLicenseCountryThatEqualsToCoiMultipleMatchesAreFoundEarliestLicenseActiveDateIsNotUnique extends CIBaseWebTest {
    SDDto sdDto;
    private static final String ATTACHMENT_FILE_NAME = "CIOMS_ELEM_125992_latest.pdf";

    @TmsLinks({@TmsLink("ELEM-125992")})
    @Test(groups = {"Beryllium", "ELEM-125992", "Regression", "English", "V7"},
            description = "CI | CIOMS | Email flow | CPD browser -> Product Name + License Country that equals to COI -> Multiple matches are found (Earliest License Active Date is NOT unique) -> Verify product variations/licenses")
    public void ELEM125992_CI() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdDto = getSdModelByFileName(ATTACHMENT_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ELEM125991_125992_Impl(
                        "Wonder Drug - US",
                        true,
                        "FDA-111111-US",
                        "PANDA-1234",
                        "United States",
                        "preANDA",
                        "Drugs R Us (France)"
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
