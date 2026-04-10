package web.caseintake.inboxitems.ELEM_92114;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;

public class EmailReplaceCreateNewDocumentInvalidTest extends CIBaseWebTest {

    private final static String WARNING = "Document with same name already exists. Do you wish to continue replacing the existing document?";

    @TmsLinks({@TmsLink("ELEM-92693")})
    @Description("CI | Inbox | Channel -> Email | SD Grid | Document Status -> Not Started | Document Validity -> Invalid")
    @Test(groups = {"V6"})
    public void emailReplaceCreateNewDocumentValidTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel()))
                .add(new MarkSDAsInvalidWithoutVerificationFeature(inbox, getSDModel()))
                .add(new ReplaceExistingFileInboxMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new CreateNewFileFromExistingInboxMessageFeature(inbox, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new VerifySDDetailsInboxFeature(inbox, replacedDocumentModel(), newSDModel()))
                .add(new VerifySDInboxDocumentValidityFeature(inbox, replacedDocumentModel(), newSDModel()))
                .trigger();

        assertEquals(SOQLHelpers.getDocumentCountByInboxID(inbox.getId()), 4, "Count of documents is wrong!");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .build();
    }

    private SDDto replacedDocumentModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .invalidJustification("")
                .documentValidity("true")
                .build();
    }


    private SDDto newSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.replace(TAKEDA.getName(), ".pdf", "_v2.pdf"))
                .invalidJustification("")
                .documentValidity("true")
                .build();
    }
}
