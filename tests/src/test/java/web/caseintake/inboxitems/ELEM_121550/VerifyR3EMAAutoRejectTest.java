package web.caseintake.inboxitems.ELEM_121550;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;

public class VerifyR3EMAAutoRejectTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-123091")})
    @Description("iTriage | Verify that file is moved to auto-reject SD triage status with inbox status as iTriage Rejected")
    @Test(groups = {"Regression"})
    public void verifyR3EMAAutoRejectTest() {
        File file = getUniqueE2bEuTriageForm("R3_Auto_Reject.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new VerifyInboxHeaderFeature(getExpectedModel1(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySDTableColumnsFeature(inboxItemModel, getSDModel(), getColumns()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel2(), ItemsCategory.TRIAGE))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateTriageStatusFeature(inboxItemModel, getSDModelBeforeAccept(), getSDModelAfterAccept(), true))
                .add(new VerifyInboxHeaderFeature(getExpectedModel3(), ItemsCategory.GENERAL))
                .add(new VerifyAutoIntakeCreatedFeature(inboxItemModel, GROUP1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentValidity("case safety report")
                .triageStatus("Triage Rejected")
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
                .itemStatus(ItemStatus.TRIAGE_REJECTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private InboxComponentModel getExpectedModel3() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.ACCEPTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private SDDto getSDModelBeforeAccept() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Rejected")
                .build();
    }
    private SDDto getSDModelAfterAccept() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Accepted")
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