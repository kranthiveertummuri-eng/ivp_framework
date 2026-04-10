package web.caseintake.inboxitems.ELEM_121552;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class ITriageSingleICSRManualRejectedTest extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-124692")})
    @Description("CI | iTriage | Single ICSR | E2E | Triage Pending -> Manual Reject -> Triage Worklist")
    @Test(groups = {"ELEM-124692", "Regression", "Formal", "ITriage", "Sanity", "SanityV7"})
    public void iTriageSingleICSRManualRejectedTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3-ELEM-124692.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new VerifyInboxReassignmentWarningFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName(), "Owner cannot be changed for Triage Inprogress Inbox status."))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triagePendingModel(), ItemsCategory.TRIAGE))
                .add(new VerifySourceDocumentPresentInGridFeature(triageRejectedModel(), pendingSDModel()))
                .add(new NavigateToInboxAndAssignToSelfFeature(inboxItemModel.getId()))
                .add(new UpdateTriageStatusFeature(triagePendingModel(), pendingSDModel(), rejectedSDModel(), false))
                .trigger();

        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(item -> StringUtils.replaceAll(item, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), 1, "Decoded PDF file should be created.");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem() + ". Existing records: " + e2bDecodedFileNames);

        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger();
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

    private InboxComponentModel triageRejectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_REJECTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto pendingSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .primaryReporterCountry("Great Britain")
                .build();
    }

    private SDDto rejectedSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .primaryReporterCountry("Great Britain")
                .build();
    }

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"));
    }
}
