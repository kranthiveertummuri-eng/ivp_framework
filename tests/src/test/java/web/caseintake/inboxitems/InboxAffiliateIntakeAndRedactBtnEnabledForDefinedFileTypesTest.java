package web.caseintake.inboxitems;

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
import static utils.FileUtil.getFileType;


public class InboxAffiliateIntakeAndRedactBtnEnabledForDefinedFileTypesTest extends CIBaseWebTest {
    private File pdfFile, jpegFile, pngFile, xmlFile;

    @TmsLinks({@TmsLink("ELEM-27924"), @TmsLink("ELEM-28092")})
    @Description("Inbox record with \"Email\" channel > \"Redact\" button is displayed and enabled on the page " +
            "layout for Inbox record with Status = \"Affiliate Intake\"")
    @Test(groups = {"ELEM-27924", "ELEM-28092", "SanityV7", "Email", "Affiliate", "Inbox"}, enabled = false)
    public void inboxAffiliateIntakeAndRedactBtnEnabledForDefinedFileTypesTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        pdfFile = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        jpegFile = FileUtil.getDifferentExtensionFileByName(JPEG_SAMPLE);
        pngFile = FileUtil.getDifferentExtensionFileByName(PNG_SAMPLE);
        xmlFile = FileUtil.getE2BFileByName(E2B_R2);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inbox, getUploadedFiles()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel(pdfFile), getSDModel(jpegFile)))
                .add(new VerifyRedactBtnEnabledFeature(inbox, getSDSupportedRedaction(), true))
                .add(new VerifyRedactBtnEnabledFeature(inbox, getSDNotSupportedRedaction(), false))
                .add(new VerifyRedactBtnTooltipFeature(inbox, getSDNotSupportedRedaction(), true))
                .add(new MarkSDAsInvalidFromSDGridFeature(inbox, getSDSupportedRedaction().get(0)))
                .add(new VerifyRedactBtnEnabledFeature(inbox, List.of(getSDSupportedRedaction().get(0)), false))
                .add(new VerifyRedactBtnTooltipFeature(inbox, List.of(getSDSupportedRedaction().get(0)), false))
                .trigger();
    }

    private List<File> getUploadedFiles() {
        return List.of(pngFile, xmlFile);
    }

    private List<SDDto> getSDSupportedRedaction() {
        return List.of(getSDModel(pdfFile), getSDModel(jpegFile),
                getSDModel(pngFile));
    }

    private List<SDDto> getSDNotSupportedRedaction() {
        return List.of(getSDModel(xmlFile));
    }

    private SDDto getSDModel(File file) {
        return SDDto.builder()
                .fileName(file.getName())
                .storageFileType(getFileType(file.getName()))
                .build();
    }
}

