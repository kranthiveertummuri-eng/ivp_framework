package web.caseintake.inboxitems.ELEM_48609;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.models.docprocessing.DocProcessingRequestModel;
import data.picklists.ACKStatus;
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
import web.caseintake.helpers.InboxItemsHelper;


public class ELEM_10184_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-10184"))
    @Description("Mulesoft sent request to SF with documents extraction results " +
            "(\"documentExtractionStatus\": \"Fail\" on Inbox level) for Inbox record with \"AS2 Gateway\" Channel")
    @Test
    public void ELEM10184Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new VerifySDDetailsInboxFeature(getInitialModel(), getSDModel()))
                .trigger();
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .inboxItem(inbox.getInboxItem())
                .itemStatus(ItemStatus.INVALID)
                .build();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .ackStatus(ACKStatus.NEGATIVE_ACK)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.E2B_DTD_XSD_VALIDATION_FAILED)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .build().editOf(getInitialModel());
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.COMPLETE.getName())
                .build();
    }

    private DocProcessingRequestModel getDocProcessingRequest() {
        return DocProcessingRequestModel.builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.FAIL.getName())
                .build();
    }
}
