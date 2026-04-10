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

import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;

public class VerifyITriageForMultipleICSRELEM126129Test extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126129")})
    @Description("iTriage | Multiple ICSR | 1 ICSR = 'Triage Pending' | Remaining ICSR = 'Triage Accepted' | Inbox = 'Triage Accepted' | E2E")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void verifyITriageForMultipleICSRELEM126129Test() {
        File inputFile = getUniqueE2bEuTriageForm("R3-ELEM-126129.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triagePendingModel(), ItemsCategory.GENERAL))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triagePendingSDModel()))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateTriageStatusFeature(inboxItemModel, triagePendingSDModel(), triageAfterAcceptanceSDModel(), true))
                .add(new VerifyInboxHeaderFeature(acceptedModel(), ItemsCategory.GENERAL))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP1, true))
                .add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP2, true))
                .add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP3, true))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem() + ". Existing records: " + e2bDecodedFileNames);
        Assert.assertEquals(SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER).size(), 3, "3 Intake records should be created.");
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

    private InboxComponentModel acceptedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.ACCEPTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto triageAcceptedSDModel1() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private SDDto triageAcceptedSDModel2() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private SDDto triagePendingSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_003.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .build();
    }

    private SDDto triageAfterAcceptanceSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_003.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_002.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_003.pdf")
        );
    }
}
