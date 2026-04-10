package web.caseintake.inboxitems.ELEM_121554;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceDocumentPresentInGridFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;

public class VerifyITriageForMultipleICSRELEM126124Test extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126124")})
    @Description("iTriage | Multiple ICSR | All ICSR = \"Triage Accepted\" | Inbox = \"Triage Accepted\" | E2E")
    @Test(groups = {"ELEM-126124", "Regression", "Formal", "ITriage", "SmokeV7"})
    public void verifyITriageForMultipleICSRELEM126124Test() {
        File inputFile = getUniqueE2bEuTriageForm("R3_ELEM_126124.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true)).trigger();
        add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel1())).trigger();
        add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel2())).trigger();
        add(new VerifyInboxHeaderFeature(acceptedModel(), ItemsCategory.GENERAL)).trigger();
        add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP1, true)).trigger();
        add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP2, true)).trigger();
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false)).trigger();
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true)).trigger();

        List<SDDto> sdDtos = SOQLHelpers.getSourceDocumentsByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        List<String> e2bDecodedFileNames = sdDtos.stream()
                .map(SDDto::getFileName)
                .filter(fileName -> fileName.contains("Unredacted") && fileName.contains(".pdf"))
                .map(file -> StringUtils.replaceAll(file, "\\-(.*)\\.", "."))
                .collect(Collectors.toList());
        Assert.assertEquals(e2bDecodedFileNames.size(), expectedE2BDecodedPDFFileNames(inboxItemModel).size(), "E2B Decoded files count doesn't match expected one");
        Assert.assertTrue(expectedE2BDecodedPDFFileNames(inboxItemModel).containsAll(e2bDecodedFileNames), expectedE2BDecodedPDFFileNames(inboxItemModel) + " not present in the inbox record " + inboxItemModel.getInboxItem());
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_SUPERVISOR_USER);
        Assert.assertEquals(intakes.size(), 2, "2 Intake records should be created.");

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(0))).trigger();

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(1))).trigger();
    }

    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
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

    private List<String> expectedE2BDecodedPDFFileNames(InboxComponentModel inboxItemModel) {
        return Arrays.asList(
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_001.pdf"),
                StringUtils.replace("Unredacted_" + inboxItemModel.getFileName(), ".xml", "_002.pdf")
        );
    }
}
