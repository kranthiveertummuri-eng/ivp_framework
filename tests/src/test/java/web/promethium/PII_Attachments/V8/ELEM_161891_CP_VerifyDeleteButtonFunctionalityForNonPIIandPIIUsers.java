package web.promethium.PII_Attachments.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.*;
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

public class ELEM_161891_CP_VerifyDeleteButtonFunctionalityForNonPIIandPIIUsers extends NoLoginWebTest {

    private InboxComponentModel inbox, intake;
    SDDto sdDto;
    private AttachmentComponentModel attachmentNonPiiComponentModel, attachmentNonPiiComponentModelUpdate,
            attachmentNonPiiComponentModel2, attachmentNonPiiComponentModelUpdate2;
    private String attachmentFilePathNonPii, attachmentFilePathNonPii2, originalFileName;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161891_CP() {

        attachmentFilePathNonPii = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_V0_SAMPLE_1.getName();
        attachmentFilePathNonPii2 = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.ELEM_161891.getName();

        originalFileName = "";

        attachmentNonPiiComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_V0_SAMPLE_1.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(false)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentNonPiiComponentModelUpdate = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_V0_SAMPLE_1.getName())
                .containsPII(true)
                .build();

        attachmentNonPiiComponentModel2 = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.ELEM_161891.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(false)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentNonPiiComponentModelUpdate2 = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.ELEM_161891.getName())
                .containsPII(true)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161891")})
    @Description("PII | CP attachments Section | Verify Delete button functionality for non-PII and PII Users.")
    @Test(groups = {"ELEM-161891", "Formal", "English", "FormalV8"})
    public void verifyInvalidDocumentsDisplayedOnlyOnDEStage() {
        //pre
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1)).trigger();
        intake = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();

        originalFileName = SOQLHelpers.getExtractedDocumentByInboxID(inbox.getId());

        //Step 1,2
        add(new LoginAnotherUserFeature(AppUser.DATA_ENTRY_USER_2)).trigger();
        add(new NavigateToCase(TestContext.getCaseId(), true)).trigger();
        add(new VerifyIsAttachmentPresentFeature(originalFileName, true)).trigger();

        //Step 3
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(originalFileName, false)).trigger();

        //Step 4
        add(new CreateAttachmentFromCasePageFeature(attachmentNonPiiComponentModel, attachmentFilePathNonPii)).trigger();

        //Step 5
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), true)).trigger();

        //Step 6
        //Edit attachments
        add(new EditAttachmentFromCasePageFeature(attachmentNonPiiComponentModelUpdate)).trigger();

        //Step 7
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();

        //Step 8
        add(new CreateAttachmentFromCasePageFeature(attachmentNonPiiComponentModel2, attachmentFilePathNonPii2)).trigger();

        //Step 9, 10
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(TestContext.getCaseId(), true)).trigger();
        add(new VerifyIsAttachmentPresentFeature(originalFileName, true)).trigger();
        add(new VerifyIsAttachmentPresentFeature(attachmentNonPiiComponentModel2.getAttachmentName(), true)).trigger();

        //Step 11
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(originalFileName, false)).trigger();

        //Step 12
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel2.getAttachmentName(), false)).trigger();

        //Step 13
        add(new EditAttachmentFromCasePageFeature(attachmentNonPiiComponentModelUpdate2)).trigger();

        //Step 14
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel2.getAttachmentName(), false)).trigger();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}