package web.caseintake.inboxitems.ELEM_121552;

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
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeIntakeOwnerFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class ITriageSingleICSRManualAcceptedTest extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-124690")})
    @Description("CI | iTriage | Single ICSR | E2E | Triage Accepted -> Auto Accept -> General Worklist -> Intake -> Case Creation")
    @Test(groups = {"ELEM-124690", "Regression", "Formal", "ITriage", "Sanity", "SanityV7"})
    public void iTriageSingleICSRManualAcceptedTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3-ELEM-124690.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new VerifyInboxReassignmentWarningFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName(), "Owner cannot be changed for Triage Inprogress Inbox status."))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(pendingModel(), ItemsCategory.GENERAL))
                .add(new VerifySourceDocumentPresentInGridFeature(pendingSDModel()))
                .add(new ChangeOwnerFromRecordFeature(pendingModel(), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateTriageStatusFeature(pendingModel(), pendingSDModel(), acceptedSDModel(), true))
                .add(new VerifyInboxHeaderFeature(acceptedModel(), ItemsCategory.GENERAL))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .add(new VerifySourceGroupFeature(inboxItemModel, SourceGroup.GROUP1, true))
                .trigger();

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        add(new ChangeIntakeOwnerFeature(intakes.get(0).getId(), AppUser.CASE_INTAKE_EU_USER1))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .trigger();
    }

    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }

    private InboxComponentModel pendingModel() {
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

    private SDDto pendingSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .primaryReporterCountry("Great Britain")
                .build();
    }

    private SDDto acceptedSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .primaryReporterCountry("Great Britain")
                .build();
    }

}
