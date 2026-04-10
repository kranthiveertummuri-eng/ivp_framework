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

public class ELEM_10245_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-10245"))
    @Description("Mulesoft sent two requests to SF with documents extraction results (\"documentExtractionStatus\"=" +
            "\"Success\" and \"Tranformation Failed\" on Source Document level) for Inbox record with \"AS2 Gateway\" channel")
    @Test
    public void ELEM10245Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocExtractedRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getOriginalSDModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getExtractedSDModel()))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getExtractedSDModel().getFileName()), true))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocTransformationFailedRequest()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new VerifyActionButtonExist(inbox, false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getExtractedSDModel(), false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getTransformationFailedSDModel(), false))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(getTransformationFailedSDModel().getFileName()), true))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyDocumentNotDraggableFeature(inbox, UNGROUPED_DOCUMENTS, getTransformationFailedSDModel().getFileName()))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP2, getTransformationFailedSDModel().getFileName()))
                .add(new AddAllUngroupedDocsToSGFeature(inbox, GROUP2))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP2, List.of(getTransformationFailedSDModel().getFileName()), false))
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

    private SDDto getExtractedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .build();
    }

    private SDDto getTransformationFailedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                .documentStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
                .build();
    }

    private DocProcessingRequestModel getDocExtractedRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("2")
                .sourceDocuments(List.of(DocProcessingHelper.getBaseSDModel()))
                .build();
    }

    private DocProcessingRequestModel getDocTransformationFailedRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("2")
                .sourceDocuments(List.of(SourceDocumentModel.builder()
                        .storageFileName(StorageFileName.DUMMY_E2B_REPORT1.getName())
                        .documentExtractionGroup(2)
                        .documentExtractionStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }
}
