package web.caseintake.inboxitems.ELEM_77824;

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

import static data.enums.caseintake.StorageFileName.PNG_MSG;

public class CreateInboxUsingMSGFileTest extends CIBaseWebTest {

    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-83393")})
    @Description("Email Intake - Verify inbox gets created with attachments if we are sending email with body and png as attachment (L1,L2)")
    @Test(groups = {"ELEM-83393", "Sanity", "SanityV7", "SDTable", "Email"})
    public void createInboxUsingMSGFileTest() {
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(PNG_MSG);
        add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel2()))
                .trigger();
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .fileName(inbox.getEmailSubject().concat(".pdf"))
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .fileName("Capture.PNG")
                .storageFileType("PNG")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }
}
