package web.promethium.PII_Attachments.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.CreateAttachmentFromCasePageFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyIsAttachmentPresentFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyThatAttachmentCanBeMarkedAsInvalidFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromReviewToFinalization;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;
import static data.SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_161747_CP_VerifyInvalidDocumentsDisplayedOnlyOnDEStage extends NoLoginWebTest {

    private InboxComponentModel inbox, intake;
    SDDto sdDto;
    private AttachmentComponentModel attachmentNonPiiComponentModel;
    private String attachmentFilePathNonPii;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161747_CP() {

        attachmentFilePathNonPii = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_V0_SAMPLE_1.getName();

        attachmentNonPiiComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_V0_SAMPLE_1.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(false)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161747")})
    @Description("PII | CP attachments Section | CP | Verify that invalid documents displayed only on Data Entry stage.")
    @Test(groups = {"ELEM-161747", "Formal", "English", "FormalV8"})
    public void verifyInvalidDocumentsDisplayedOnlyOnDEStage() {
        sdDto = getSdModelByFileName(CIOMS);
        //Step 1
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1)).trigger();
        intake = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();

        //Step 2
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(TestContext.getCaseId(), true)).trigger();

        //Step 3
        add(new CreateAttachmentFromCasePageFeature(attachmentNonPiiComponentModel, attachmentFilePathNonPii)).trigger();
        add(new VerifyIsAttachmentPresentFeature(attachmentNonPiiComponentModel.getAttachmentName(), true)).trigger();

        //Step 4,5,6
        add(new VerifyThatAttachmentCanBeMarkedAsInvalidFeature(attachmentNonPiiComponentModel.getAttachmentName()))
                .trigger();

        //Step 7
        add(new RouteCaseFromDataEntryToReview()).trigger();

        //Step 8
        add(new NavigateToCase(TestContext.getCaseId(), true)).trigger();
        add(new VerifyIsAttachmentPresentFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();

        //Step 9, 10
        add(new RouteCaseFromReviewToFinalization()).trigger();
        add(new NavigateToCase(TestContext.getCaseId(), true)).trigger();
        add(new VerifyIsAttachmentPresentFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}