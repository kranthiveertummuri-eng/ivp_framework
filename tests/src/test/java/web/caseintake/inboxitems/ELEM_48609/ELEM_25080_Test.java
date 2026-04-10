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

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;

public class ELEM_25080_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-25080"))
    @Description("Mulesoft sent request to SF with Document Extraction Results (\"documentExtractionStatus\": " +
            "\"Transformation Failed\" on Source Document level) for Inbox record with \"AS2 Gateway\" Channel")
    @Test
    public void ELEM25080Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getOriginalSDModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getIndividualSDModel()))
                .add(new VerifyActionButtonExist(inbox, false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getIndividualSDModel(), false))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(getIndividualSDModel().getFileName()), true))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyDocumentNotDraggableFeature(inbox, UNGROUPED_DOCUMENTS, getIndividualSDModel().getFileName()))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP1, getIndividualSDModel().getFileName()))
                .add(new AddAllUngroupedDocsToSGFeature(inbox, GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getIndividualSDModel().getFileName()), false))
                .trigger();
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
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
                .documentStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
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
                        .documentExtractionStatus(DocumentExtractionStatusCISD.TRANSFORMATION_FAILED.getName())
                        .build()
                        .editOf(DocProcessingHelper.getBaseSDModel())))
                .build();
    }
}
