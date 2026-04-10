package web.caseintake.smoke.emailintake;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySwitchOnProtectedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.JPEG_SAMPLE;

public class NewUploadedDocumentShouldBeUnprotectedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-27831"), @TmsLink("ELEM-27627")})
    @Description("Inbox status \"In Progress\" -> Inbox owner = Current User -> Upload new document -> The new document should be displayed in the Source document grid with \"Protected\" toggle = FALSE")
    @Test(groups = {"ELEM-27831", "ELEM-27627", "Sanity", "SanityV7"})
    public void newUploadedDocumentShouldBeUnprotectedTest() {
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(StorageFileName.CIOMS);
        File file = FileUtil.getDifferentExtensionFileByName(JPEG_SAMPLE);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inboxItemModel, List.of(file)))
                .add(new VerifySwitchOnProtectedFeature(inboxItemModel, getImageAttachment()))
                .add(new VerifySwitchOnProtectedFeature(inboxItemModel, getInitialSD()))
                .add(new VerifySwitchOnProtectedFeature(inboxItemModel, getEmailSubjectSD(inboxItemModel)))
                .trigger();
    }

    private SDDto getImageAttachment() {
        return SDDto.builder()
                .fileName(JPEG_SAMPLE.getName())
                .isProtected(false)
                .isEnabled(true)
                .build();
    }

    private SDDto getInitialSD() {
        return SDDto.builder()
                .fileName(CIOMS.getName())
                .isProtected(true)
                .isEnabled(true)
                .build();
    }

    private SDDto getEmailSubjectSD(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(inboxItemModel.getEmailSubject() + ".pdf")
                .isProtected(true)
                .isEnabled(true)
                .build();
    }
}
