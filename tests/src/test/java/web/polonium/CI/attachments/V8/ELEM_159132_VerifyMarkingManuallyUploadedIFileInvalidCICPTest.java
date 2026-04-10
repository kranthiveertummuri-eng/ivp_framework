package web.polonium.CI.attachments.V8;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.attachment.*;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

import static data.SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH;
import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class ELEM_159132_VerifyMarkingManuallyUploadedIFileInvalidCICPTest extends NoLoginWebTest {
    private String attachmentFilePath;
    private AttachmentComponentModel attachment;
    private File ciomsSdDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159132_CI_CP() {
        ciomsSdDto= FileUtil.getFileFromEmailAttachmentsByName(CIOMS);

        attachmentFilePath = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        LocalDateTime now = LocalDateTime.now();

        attachment = AttachmentComponentModel.builder()
                .attachmentName(CIOMS.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.ACK_OF_RECEIPT)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159132")})
    @Description("E2B Flow | PII User | Intake/Case | Verify source documents marked as invalid should not be taken downstream when creating intake/case record")
    @Test(groups = {"ELEM-159132", "FormalV8", "RegressionV8", "V8", "English"})
    public void ELEM_159132_VerifyMarkingManuallyUploadedIFileInvalidCICPTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviForm(E2B_PVI_FULL);
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()));
        add(new UploadUniqueFileFeature(List.of(ciomsSdDto)));
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIsAttachmentPresentFeature(ciomsSdDto.getName(), false)).trigger();
        add(new CreateAttachmentFromCasePageFeature(attachment, attachmentFilePath)).trigger();
        add(new VerifyThatAttachmentCanBeMarkedAsInvalidFeature(attachment.getAttachmentName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId() , AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).trigger();
        add(new VerifyIsAttachmentPresentFeature(attachment.getAttachmentName(), false)).trigger();
    }
}
