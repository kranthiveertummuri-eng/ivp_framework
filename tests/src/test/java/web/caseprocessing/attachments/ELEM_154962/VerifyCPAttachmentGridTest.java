package web.caseprocessing.attachments.ELEM_154962;

import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.*;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import java.io.File;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyCPAttachmentGridTest extends CIBaseWebTest {

    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;
    private AttachmentComponentModel attachmentUploadedModifiedComponentModel;
    private AttachmentComponentModel attachmentSourceRedactedOriginalStateComponentModel;
    private AttachmentComponentModel attachmentSourceUnRedactedOriginalStateComponentModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_verifyCPAttachmentGridTest() {

        attachmentUploadedOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(false)
                .build();

        attachmentUploadedModifiedComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(true)
                .build();

        attachmentSourceRedactedOriginalStateComponentModel = AttachmentComponentModel.builder()
                .attachmentName(UIStrings.REDACTED)
                .containsPII(false)
                .build();

        attachmentSourceUnRedactedOriginalStateComponentModel = AttachmentComponentModel.builder()
                .attachmentName(UIStrings.UNREDACTED)
                .containsPII(true)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-158916")})
    @Test(groups = {"ELEM-158916", "SanityV8", "Formal", "Regression"},
            description = "[U]CP | Attachments | Verify the attachments section as per new requirement into CP App")
    public void verifyCPAttachmentGridTest() {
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
                .add(new VerifyIfSourceDocumentGridIsPresentFeature(false))
                .triggerWithoutLogin();

        // Source attachment
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), true))
                .add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), false))
                .add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.REDACTED, true))
                .add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.UNREDACTED, true))
                .add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSourceRedactedOriginalStateComponentModel))
                .add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSourceUnRedactedOriginalStateComponentModel))
                .triggerWithoutLogin();

        // Uploaded attachment
        add(new CreateAttachmentFromCasePageFeature(attachmentUploadedOriginalComponentModel, attachmentFilePath))
                .add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true))
                .add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true))
                .add(new VerifyThatAttachmentCanBeMarkedAsInvalidFeature(attachmentUploadedModifiedComponentModel.getAttachmentName()))
                .triggerWithoutLogin();
    }

}