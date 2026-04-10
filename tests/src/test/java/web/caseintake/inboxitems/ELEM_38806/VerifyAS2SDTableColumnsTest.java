package web.caseintake.inboxitems.ELEM_38806;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.models.docprocessing.DocProcessingRequestModel;
import data.picklists.DocumentExtractionStatusCISD;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.GetAS2DocProcessingResultsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDTableColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.DocProcessingHelper;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;

public class VerifyAS2SDTableColumnsTest extends CIBaseWebTest {

    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-25802"))
    @Description("Page layout of Inbox record with \"AS2 Gateway\" channel has appropriate fields/columns " +
            "from the \"Source Document\" object")
    @Test(groups = {"SDTable"})
    public void verifyAS2SDTableColumnsTest() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDocProcessingRequest()))
                .add(new VerifySDTableColumnsFeature(inbox, getSDModel(), getColumnsBeforeAccept()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifySDTableColumnsFeature(inbox, getSDModel(), getColumnsAfterAccept()))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_E2B_REPORTS_CONTAINER.getName())
                .e2bFileType("Amendment")
                .build();
    }

    private List<String> getColumnsBeforeAccept() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "E2B File Type",
                "Reason",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Group Name");
    }

    private List<String> getColumnsAfterAccept() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "E2B File Type",
                "Reason",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Intake item#");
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
