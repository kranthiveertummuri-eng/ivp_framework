package web.caseintake.inboxitems.ELEM_121550;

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
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class VerifyR3EMAiTriageAcceptedTest extends NoLoginWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-122848"), @TmsLink("ELEM-123087"), @TmsLink("ELEM-123089"), @TmsLink("ELEM-123090")})
    @Description("iTriage | E2B R3 - Verify E2B file is getting processed successfully and intake created after iTriage Accepted")
    @Test(groups = {"ELEM-122848", "ELEM-123087","ELEM-123089", "ELEM-123090", "Regression","Smoke", "Sanity", "SmokeV7", "SanityV7"})
    public void verifyR3EMAiTriageAcceptedTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new VerifyInboxHeaderFeature(getExpectedModel1(), ItemsCategory.TRIAGE))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, getSDModel()))
                .add(new VerifySDTableColumnsFeature(inboxItemModel, getSDModel(), getColumns()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel2(), ItemsCategory.TRIAGE))
                .add(new TriageButtonAvailabilityFeature(inboxItemModel, getTriageSDModelBeforeAccept(), false))
                .add(new NavigateToInboxAndAssignToSelfFeature(inboxItemModel.getId()))
                .add(new TriageButtonAvailabilityFeature(inboxItemModel, getTriageSDModelBeforeAccept(), true))
                .add(new UpdateTriageStatusFeature(inboxItemModel, getTriageSDModelBeforeAccept(), getTriageSDModelAfterAccept(), true))
                .add(new VerifyInboxHeaderFeature(getExpectedModel3(), ItemsCategory.TRIAGE))
                .add(new VerifySDTableColumnsFeature(inboxItemModel, getTriageSDModelAfterAccept(), getColumns()))
                .add(new VerifyBoxPreviewerFeature(inboxItemModel, getTriageSDModelAfterAccept()))
                .add(new VerifyAutoIntakeCreatedFeature(inboxItemModel, GROUP1))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .trigger();
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .trigger();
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
                .itemStatus(ItemStatus.ACCEPTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private SDDto getTriageSDModelBeforeAccept() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace("Unredacted_"+inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Pending")
                .build();
    }
    private SDDto getTriageSDModelAfterAccept() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Accepted")
                .build();
    }

    private List<String> getColumns() {
        return List.of(
                "File Name",
                "Safety Report Id",
                "Company Number",
                "Primary Event",
                "Primary Suspect Product",
                "Formulation",
                "Generic Name",
                "Primary Reporter Country",
                "Document Status",
                "Triage Status");
    }
}