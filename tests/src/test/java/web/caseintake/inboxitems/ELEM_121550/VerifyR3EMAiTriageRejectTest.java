package web.caseintake.inboxitems.ELEM_121550;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class VerifyR3EMAiTriageRejectTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-123388")})
    @Description("iTriage | E2B R3 - Verify inbox status is moved to 'Triage Rejected' after we rejected the processed ICSR file from user options")
    @Test(groups = {"Regression"})
    public void verifyR3EMAiTriageRejectTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(getExpectedModel1(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, getSDModel()))
                .add(new VerifySDTableColumnsFeature(inboxItemModel, getSDModel(), getColumns()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel2(), ItemsCategory.TRIAGE))
                .add(new TriageButtonAvailabilityFeature(inboxItemModel, getSDModel(), false))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new TriageButtonAvailabilityFeature(inboxItemModel, getSDModel(), true))
                .add(new UpdateTriageStatusFeature(inboxItemModel, getSDModelBeforeReject(), getSDModelAfterReject(), false))
                .add(new VerifySDTableColumnsFeature(inboxItemModel, getSDModel(), getColumns()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel3(), ItemsCategory.TRIAGE))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentValidity("case safety report")
                .triageStatus("Triage Pending")
                .build();
    }
    private InboxComponentModel getExpectedModel1() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }
    private InboxComponentModel getExpectedModel2() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_PENDING)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private InboxComponentModel getExpectedModel3() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_REJECTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private SDDto getSDModelBeforeReject() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Pending")
                .build();
    }
    private SDDto getSDModelAfterReject() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Rejected")
                .build();
    }

    private List<String> getColumns() {
        return List.of("Preview",
                "Storage File Type",
                "File Name",
                "Saftey Report Id",
                "Company Number",
                "Primary_event",
                "Primary Suspect Product",
                "Generic Name",
                "Primary Reporter Country",
                "Document Status",
                "Triage status",
                "Auto Rejection Reason",
                "Rejection Justification");
    }
}