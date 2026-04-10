package web.caseintake.intakeitems.ELEM_153414;

import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.AttachmentFieldsBooleanDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.CreateAttachmentFromCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyFieldsArePresentInAttachmentPageFromCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyCPAttachmentGridSpecificationsTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-158554")})
    @Description("[UI]Intake | Attachments | Verify the presence of Attachment Grid Specifications in CP app")
    @Test(groups = {"ELEM-158554", "SanityV8", "Formal"})

    public void verifyCPAttachmentGridSpecificationsTest() {
        String attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        File file = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inboxItemModel.getId()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake)).triggerWithoutLogin();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getId()))
                .add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.E2B_DECODED_FILE.getLabelLocalized(), true))
                .add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.E2B_DECODED_FILE.getLabelLocalized(), false))
                .add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), true))
                .add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), false))
                .add(new CreateAttachmentFromCasePageFeature(attachmentOriginalComponentModel(), attachmentFilePath))
                .add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentOriginalComponentModel().getAttachmentName(), true))
                .add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentOriginalComponentModel().getAttachmentName(), true))
                .add(new VerifyAttachmentsColumnFeature(listOfColumns()))
                .add(new VerifyFieldsArePresentInAttachmentPageFromCasePageFeature(attachmentOriginalComponentModel().getAttachmentName(), attachmentFieldsBooleanDto()))
                .triggerWithoutLogin();
    }

    private List<String> listOfColumns() {
        return Arrays.asList(
                LocalizationUtils.translate(UIStrings.ATTACHMENT_NAME),
                LocalizationUtils.translate(UIStrings.TYPE),
                LocalizationUtils.translate(UIStrings.DATE_ATTACHED),
                LocalizationUtils.translate(UIStrings.DESCRIPTION));
    }
    private AttachmentComponentModel attachmentOriginalComponentModel(){
       return AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.CT)
                .description("Desc")
                .build();
    }
    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto() {
       return AttachmentFieldsBooleanDto.builder()
                .type(true)
                .dateAttached(false)
                .description(true)
                .literatureArticle(false)
                .invalidJustification(false)
                .invalidJustificationOther(false)
                .validJustificationOther(false)
                .containsPII(true)
                .documentValidity(false)
                .build();
    }
}