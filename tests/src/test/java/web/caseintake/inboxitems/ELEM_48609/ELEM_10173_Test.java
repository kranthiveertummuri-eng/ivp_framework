package web.caseintake.inboxitems.ELEM_48609;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.SDGridInput;
import data.enums.caseintake.StorageFileName;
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

import static data.enums.caseintake.SDGridToggle.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SourceGroup.GROUP1;

public class ELEM_10173_Test extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-10173"), @TmsLink("ELEM-27864")})
    @Description("Mulesoft sent request to SF with documents extraction results (\"documentExtractionStatus\": " +
            "\"Success\" on Source Document level) for Inbox record with \"AS2 Gateway\" Channel")
    @Test
    public void ELEM10173Test() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifyInboxHeaderFeature(getInitialModel()))
                .add(new VerifyDocMissingInSDGrid(inbox, getOriginalSDModel()))
                .add(new VerifySDDetailsInboxFeature(inbox, getIndividualSDModel()))
                .add(new VerifySDGridInputsEnabledFeature(inbox, getIndividualSDModel(), getDisabledInputs(), false))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getIndividualSDModel(), false))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getIndividualSDModel().getFileName()), true))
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
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .build();
    }

    private List<SDGridInput> getDisabledInputs() {
        return List.of(ADD_TO_ALL_GROUPS);
    }

    private DocProcessingRequestModel getDocProcessingRequest() {
        return DocProcessingRequestModel
                .builder()
                .documentExtractionId(inbox.getId())
                .documentExtractionStatus(DocumentExtractionStatusCISD.SUCCESS.getName())
                .sourceGroupTotal("1")
                .sourceDocuments(List.of(DocProcessingHelper.getBaseSDModel()))
                .build();
    }
}
