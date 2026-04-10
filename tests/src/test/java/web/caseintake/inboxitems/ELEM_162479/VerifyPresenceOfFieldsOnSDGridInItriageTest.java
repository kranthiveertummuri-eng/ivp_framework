package web.caseintake.inboxitems.ELEM_162479;

import data.constans.UIStrings;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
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

import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;
import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class VerifyPresenceOfFieldsOnSDGridInItriageTest extends CIBaseWebTest {
    InboxComponentModel triageAcceptInboxItemModel;
    InboxComponentModel triageAutoAcceptInboxItemModel;
    InboxComponentModel triageRejectInboxItemModel;
    InboxComponentModel triageAutoRejectInboxItemModel;

    @TmsLinks({@TmsLink("ELEM-163885")})
    @Description("CI | iTriage Inbox | Source Document Grid | Attachment Details Page | Validate presence of fields on SD Grid & Details view")
    @Test(groups = {"ELEM-163885", "Regression","Family", "SanityV7"})
    public void verifyPresenceOfFieldsOnSDGridInItriageTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        triageAcceptInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(triageAcceptInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triageModel(ItemStatus.TRIAGE_PENDING, triageAcceptInboxItemModel), ItemsCategory.TRIAGE))
                .add(new VerifySDTableColumnsFeature(triageAcceptInboxItemModel, getSDModel(triageAcceptInboxItemModel), getColumns()))
                .add(new ChangeOwnerFromRecordFeature(triageAcceptInboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageAcceptInboxItemModel).getFileName(), getFields()))
                .add(new UpdateTriageStatusFeature(triageAcceptInboxItemModel, getTriageSDModel(triageAcceptInboxItemModel), getTriageSDModelAfterAccept(), true))
                .add(new VerifySDTableColumnsFeature(triageAcceptInboxItemModel, getTriageSDModelAfterAccept(), getColumns()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageAcceptInboxItemModel).getFileName(), getFields()))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        File autoAcceptFile = getUniqueE2bEuTriageForm("R3-ELEM-124691.xml");
        triageAutoAcceptInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(autoAcceptFile);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(triageAutoAcceptInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triageModel(ItemStatus.ACCEPTED, triageAutoAcceptInboxItemModel), ItemsCategory.GENERAL))
                .add(new VerifySDTableColumnsFeature(triageAcceptInboxItemModel, getSDModel(triageAutoAcceptInboxItemModel), getColumns()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageAcceptInboxItemModel).getFileName(), getFields()))
                .triggerWithoutLogin();
        File rejectFile = getUniqueE2bR3FormWithUniqueProduct(1, "R3-ELEM-124692.xml");
        triageRejectInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(rejectFile);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(triageRejectInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triageModel(ItemStatus.TRIAGE_PENDING, triageRejectInboxItemModel), ItemsCategory.TRIAGE))
                .add(new VerifySDTableColumnsFeature(triageRejectInboxItemModel, getSDModel(triageRejectInboxItemModel), getColumns()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageRejectInboxItemModel).getFileName(), getFields()))
                .add(new ChangeOwnerFromRecordFeature(triageRejectInboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifySDTableColumnsFeature(triageRejectInboxItemModel, getSDModel(triageRejectInboxItemModel), getColumns()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageRejectInboxItemModel).getFileName(), getFields()))
                .add(new UpdateTriageStatusFeature(triageRejectInboxItemModel, pendingSDModel(), rejectedSDModel(), false))
                .triggerWithoutLogin();
        File autoRejectfile = getUniqueE2bEuTriageForm("R3-ELEM-124693.xml");
        triageAutoRejectInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(autoRejectfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(triageAutoRejectInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triageModel(ItemStatus.TRIAGE_REJECTED, triageAutoRejectInboxItemModel), ItemsCategory.TRIAGE))
                .add(new VerifySDTableColumnsFeature(triageAutoRejectInboxItemModel, getSDModel(triageAutoRejectInboxItemModel), getColumns()))
                .add(new VerifyFieldsInDocumentViewerPageFeature(getTriageSDModel(triageAutoRejectInboxItemModel).getFileName(), getFields()))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel(InboxComponentModel inboxModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inboxModel.getFileName(), ".xml", "_001.xml"))
                .documentValidity("case safety report")
                .triageStatus("Triage Pending")
                .build();
    }
    private SDDto getTriageSDModel(InboxComponentModel inboxModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace("Unredacted_"+ inboxModel.getFileName(), ".xml", "_001.xml"))
                .build();
    }
    private SDDto getTriageSDModelAfterAccept() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(triageAcceptInboxItemModel.getFileName(), ".xml", "_001.xml"))
                .triageStatus("Triage Accepted")
                .build();
    }
    private SDDto pendingSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(triageRejectInboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .primaryReporterCountry("Great Britain")
                .build();
    }
    private SDDto rejectedSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(triageRejectInboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .primaryReporterCountry("Great Britain")
                .build();
    }
    private InboxComponentModel triageModel(ItemStatus itemStatus, InboxComponentModel inboxItemModel) {
        return InboxComponentModel.builder()
                .itemStatus(itemStatus)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }
    private List<String> getColumns() {
        return List.of(
                UIStrings.FILE_NAME,
                UIStrings.SAFETY_REPORT_ID,
                UIStrings.COMPANY_NUMBER,
                UIStrings.PRIMARY_EVENT,
                UIStrings.PRIMARY_SUSPECT_PRODUCT,
                UIStrings.FORMULATION,
                UIStrings.GENERIC_NAME,
                UIStrings.PRIMARY_REPORTER_COUNTRY,
                UIStrings.DOCUMENT_STATUS,
                UIStrings.TRIAGE_STATUS);
    }
    private List<String> getFields() {
        return List.of(
                UIStrings.STORAGE_FILE_TYPE,
                UIStrings.FILE_NAME,
                UIStrings.SAFETY_REPORT_ID,
                UIStrings.COMPANY_NUMBER,
                UIStrings.PRIMARY_EVENT,
                UIStrings.PRIMARY_SUSPECT_PRODUCT,
                UIStrings.FORMULATION,
                UIStrings.GENERIC_NAME,
                UIStrings.PRIMARY_REPORTER_COUNTRY,
                UIStrings.DOCUMENT_STATUS,
                UIStrings.TRIAGE_STATUS,
                UIStrings.AUTO_REJECT_REASON,
                UIStrings.REJECTION_JUSTIFICATION);
    }
}