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

public class CreateInboxUsingEmlFileTest extends CIBaseWebTest {

    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-83800")})
    @Description("Email Intake(EML) - Verify inbox gets created if we are sending email with body and pdf as attachment (L1,L2)")
    @Test(groups = {"ELEM-83800", "SanityV7", "SDTable", "Email"})
    public void createInboxUsingEmlFileTest() {
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(StorageFileName.EML_FILE);
        add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel3()))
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
                .fileName("test -1.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }

    private SDDto getSDModel3() {
        return SDDto.builder()
                .fileName("Form -Spanish_2.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }
}
