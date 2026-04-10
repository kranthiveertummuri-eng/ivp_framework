package web.caseintake.inboxitems.ELEM_48609;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.StorageFileName;
import data.models.SourceDocumentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.docprocessing.DocProcessingRequestModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.DocumentExtractionStatusCISD;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.GetAS2DocProcessingResultsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDDetailsInboxFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.DocProcessingHelper;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

public class ELEM_10248_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-10248"))
    @Description("Mulesoft sent request to SF with documents extraction results (\"documentExtractionStatus\": " +
            "\"Data Validation Failed\" on Source Document level) for Inbox record with \"AS2 Gateway\" Channel")
    @Test
    public void ELEM10248Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getOriginalSDModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getIndividualSDModel()))
                .trigger();
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.INVALID)
                .build().editOf(inbox);
    }

    private SDDto getOriginalSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.COMPLETE.getName())
                .build();
    }

    private SDDto getIndividualSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                .documentStatus(DocumentExtractionStatusCIIB.DATA_VALIDATION_FAILED.getName())
                .build();
    }

    private DocProcessingRequestModel getDocProcessingRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("1")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                        .documentExtractionStatus(DocumentExtractionStatusCISD.DATA_VALIDATION_FAILED.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }
}
