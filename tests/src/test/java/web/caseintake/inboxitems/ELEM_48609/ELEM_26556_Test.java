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
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.DocProcessingHelper;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.*;

public class ELEM_26556_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-26556"))
    @Description("Mulesoft sent 4 requests to SF with documents extraction results (\"documentExtractionStatus\"=" +
            "\"Success\", \"Tranformation Failed\", \"Data Validation Failed\" and \"System Error\" on Source " +
            "Document level) for Inbox record with \"AS2 Gateway\" channel")
    @Test
    public void ELEM26556Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocDataValidationFailedRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getOriginalSDModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getDataValidationFailedSDModel()))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, INVALID_DOCUMENTS, List.of(getDataValidationFailedSDModel().getFileName()), true))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocTransformationFailedRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getTransformationFailedSDModel()))
                .add(new VerifyActionButtonExist(inbox, false))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(getTransformationFailedSDModel().getFileName()), true))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyDocumentNotDraggableFeature(inbox, UNGROUPED_DOCUMENTS, getTransformationFailedSDModel().getFileName()))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP1, getTransformationFailedSDModel().getFileName()))
                .add(new AddAllUngroupedDocsToSGFeature(inbox, GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getTransformationFailedSDModel().getFileName()), false))
                .add(new UngroupSDFeature(inbox, GROUP1, getOriginalSDModel().getFileName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocExtractedRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getExtractedSDModel()))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP2, List.of(getExtractedSDModel().getFileName()), true))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocSystemErrorRequest()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getSystemErrorSDModel()))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getExtractedSDModel(), false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getTransformationFailedSDModel(), false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getSystemErrorSDModel(), false))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(getSystemErrorSDModel().getFileName()), true))
                .add(new VerifyDocumentNotDraggableFeature(inbox, UNGROUPED_DOCUMENTS, getSystemErrorSDModel().getFileName()))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP1, getSystemErrorSDModel().getFileName()))
                .add(new AddAllUngroupedDocsToSGFeature(inbox, GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getSystemErrorSDModel().getFileName()), false))
                .trigger();
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inbox);
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(getInitialModel());
    }

    private SDDto getOriginalSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.COMPLETE.getName())
                .build();
    }

    private SDDto getDataValidationFailedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                .documentStatus(DocumentExtractionStatusCISD.DATA_VALIDATION_FAILED.getName())
                .build();
    }

    private SDDto getTransformationFailedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORT2.getName())
                .documentStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
                .build();
    }

    private SDDto getExtractedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .build();
    }

    private SDDto getSystemErrorSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORT3.getName())
                .documentStatus(DocumentExtractionStatusCISD.SYSTEM_ERROR.getName())
                .build();
    }

    private DocProcessingRequestModel getDocDataValidationFailedRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("4")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                        .documentExtractionStatus(DocumentExtractionStatusCISD.DATA_VALIDATION_FAILED.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }

    private DocProcessingRequestModel getDocTransformationFailedRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("4")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORT2.getName())
                        .documentExtractionGroup(2)
                        .documentExtractionStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }

    private DocProcessingRequestModel getDocExtractedRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("4")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .documentExtractionGroup(3)
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }

    private DocProcessingRequestModel getDocSystemErrorRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("4")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORT3.getName())
                        .documentExtractionGroup(4)
                        .documentExtractionStatus(DocumentExtractionStatusCISD.SYSTEM_ERROR.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }
}