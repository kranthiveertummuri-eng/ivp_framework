package web.caseintake.inboxitems.ELEM_92114;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;
import static utils.FileUtil.getSdModelByFileName;

public class EmailCompletedStatusReplaceCreateNewDocumentInvalidTest extends CIBaseWebTest {

    private InboxComponentModel inbox;
    SDDto sdDto;
    private final static String WARNING = "Document with same name already exists. Do you wish to continue replacing the existing document?";

    @TmsLinks({@TmsLink("ELEM-92694")})
    @Description("CI | Inbox | Channel -> Email OR E2B | SD Grid | Document Status -> Completed | Document Validity -> Invalid")
    @Test(groups = {"V6", "Regression"})
    public void emailCompletedStatusReplaceCreateNewDocumentInvalidTest() {
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new MarkSDAsInvalidWithoutVerificationFeature(inbox, getCompleteSDModel()))
                .add(new CreateNewFileFromExistingInboxMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new ReplaceExistingFileInboxMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new VerifySDDetailsInboxFeature(inbox, getSDModel(), newSDModel()))
                .add(new VerifySDInboxDocumentValidityFeature(inbox, getSDModel(), newSDModel()))
                .trigger();

        assertEquals(SOQLHelpers.getDocumentCountByInboxID(inbox.getId()), 4, "Count of documents is wrong!");
    }

    private SDDto getCompleteSDModel() {
        return SDDto.builder()
                .storageFileType(sdDto.getStorageFileType())
                .fileName("CIOMS.pdf")
                .build();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName("Takeda.pdf")
                .invalidJustification("")
                .documentValidity("true")
                .build();
    }

    private SDDto newSDModel() {
        return SDDto.builder()
                .fileName("Takeda_v2.pdf")
                .invalidJustification("")
                .documentValidity("true")
                .build();
    }
}
