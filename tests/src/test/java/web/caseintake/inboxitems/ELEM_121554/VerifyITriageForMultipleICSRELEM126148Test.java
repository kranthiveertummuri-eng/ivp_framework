package web.caseintake.inboxitems.ELEM_121554;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static utils.E2bFormUtil.getUniqueE2bR3EUTriageFormWithUniqueProduct;

public class VerifyITriageForMultipleICSRELEM126148Test extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126148")})
    @Description("iTriage | Multiple ICSR | E2E | 1 ICSR = 'Triage Pending' | Other ICSR = Triage Accepted, Rejected | Extraction = Data Validation Failed & Extracted | Inbox = 'Triage Pending' | User Marks the Pending ICSR -> 'Triage Rejected' | Inbox = 'Triage Completed'")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void verifyITriageForMultipleICSRELEM126148Test() {
        File file = getUniqueE2bR3EUTriageFormWithUniqueProduct(5, "R3-ELEM-126151.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triagePendingModel(), ItemsCategory.TRIAGE))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, autoAcceptedModel()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, autoRejectedModel()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, pendingModel()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR2()))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateTriageStatusFeature(inboxItemModel, pendingModel(), rejectedPendingModel(), false))
                .add(new VerifyInboxHeaderFeature(completetedModel(), ItemsCategory.GENERAL))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem() + ". Existing records: " + e2bDecodedFileNames);
        Assert.assertEquals(SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER).size(), 1, "Intake record should be created.");

        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP1, true))
                .triggerWithoutLogin();
    }

    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }

    private InboxComponentModel triagePendingModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_PENDING)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private InboxComponentModel completetedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_COMPLETED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto autoAcceptedModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private SDDto pendingModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_005.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .build();
    }

    private SDDto rejectedPendingModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_005.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto autoRejectedModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_003.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto rejectedModelByDVR1() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto rejectedModelByDVR2() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_004.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
               // StringUtils.replace("E2B_Decoded_" + inboxItemModel.getFileName(), ".xml", "_003.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_005.pdf")
        );
    }

}
