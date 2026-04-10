package web.caseintake.inboxitems.ELEM_38806;

import data.dto.SDDto;
import data.enums.caseintake.StorageFileName;
import data.models.SourceDocumentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.docprocessing.DocProcessingRequestModel;
import data.picklists.DocumentExtractionStatusCISD;
import domain.web.featuresimpl.caseintake.inboxrecord.GetAS2DocProcessingResultsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxDocumentE2BFileType;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.DocProcessingHelper;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

public class VerifyE2BFileTypeNullificationTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-40140"))
    @Description("Verify that user is able to see 'Nullification' status in E2B File Type column for Inbox record")
    @Test(groups = {"ELEM-40140", "SanityV7", "SDTable"})
    public void verifyE2BFileTypeNullificationTest() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        SDDto sdModel = getSDModel();
        add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifyInboxDocumentE2BFileType(sdModel.getFileName(), sdModel.getE2bFileType()))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .e2bFileType("Nullification")
                .build();
    }

    private DocProcessingRequestModel getDocProcessingRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("1")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .E2BinitialFollowup("Followup")
                        .E2BnullificationAmendment("Nullification")
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }
}
