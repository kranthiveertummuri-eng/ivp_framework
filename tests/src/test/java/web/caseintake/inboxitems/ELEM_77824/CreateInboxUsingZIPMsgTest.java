package web.caseintake.inboxitems.ELEM_77824;

import data.enums.caseintake.StorageFileName;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDDetailsInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceDocumentPresentInGridFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class CreateInboxUsingZIPMsgTest extends CIBaseWebTest {

    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-83802")})
    @Description("(2021-R2) Email Intake (EML) - Verify inbox gets created with SD on sending email with zip and 7z attachments (L1,L2,L3)")
    @Test(groups = {"ELEM-83802", "SanityV7", "SDTable", "Email"})
    public void createInboxUsingZIPMsgTest() {
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(StorageFileName.ZIP_7Z_MSG);
        add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel3()))
                .trigger();
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .fileName(inbox.getEmailSubject().concat(".pdf"))
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .storageFileType("PDF")
                .build();
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .fileName("CIOMS-1.zip")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .storageFileType("ZIP")
                .build();
    }

    private SDDto getSDModel3() {
        return SDDto.builder()
                .fileName("CIOMS-1.7z")
                .storageFileType("7Z")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }
}
