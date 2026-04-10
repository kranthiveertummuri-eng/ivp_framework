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

import static data.enums.caseintake.StorageFileName.NOMENCLATURE_MSG;

public class CreateInboxUsingNomenclatureMsgTest extends CIBaseWebTest {

    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-83808")})
    @Description("Email Intake - Verify inbox gets created and Nomenclature of duplicate files File name_n is happening correctly (L1,L2)")
    @Test(groups = {"ELEM-83808", "Sanity", "SanityV7", "Email", "SDTable"})
    public void createInboxUsingNomenclatureMsgTest() {
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(NOMENCLATURE_MSG);
        add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel3()))
                .add(new VerifySourceDocumentPresentInGridFeature(inbox, getSDModel4()))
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
                .fileName("CIOMS-1.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }

    private SDDto getSDModel3() {
        return SDDto.builder()
                .fileName("CIOMS-1_1.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }

    private SDDto getSDModel4() {
        return SDDto.builder()
                .fileName("CIOMS-1_2.pdf")
                .storageFileType("PDF")
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .build();
    }
}
