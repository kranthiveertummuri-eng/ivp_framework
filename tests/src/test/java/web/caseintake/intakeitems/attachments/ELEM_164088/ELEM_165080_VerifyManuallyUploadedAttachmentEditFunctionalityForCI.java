package web.caseintake.intakeitems.attachments.ELEM_164088;

import data.SystemProperties;
import data.dto.AttachmentFieldsBooleanDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.*;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeIntakeOwnerFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH;
import static data.SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class ELEM_165080_VerifyManuallyUploadedAttachmentEditFunctionalityForCI extends NoLoginWebTest {

    private AttachmentComponentModel attachmentPiiComponentModel;
    private AttachmentComponentModel attachmentNonPiiComponentModel;
    private AttachmentComponentModel attachmentPiiComponentModelUpdated;
    private AttachmentComponentModel attachmentNonPiiComponentModelUpdated;
    private AttachmentComponentModel attachmentPiiComponentModelUpdatedSecond;
    private AttachmentComponentModel attachmentNonPiiComponentModelUpdatedSecond;
    private AttachmentComponentModel attachmentPiiComponentModelSecond;
    private AttachmentComponentModel attachmentNonPiiComponentModelSecond;
    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto;
    private String attachmentFilePathPii;
    private String attachmentFilePathNonPii;
    private String attachmentFilePathPiiSecond;
    private String attachmentFilePathNonPiiSecond;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165080_CI() {
        attachmentFilePathPii = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        attachmentFilePathNonPii = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.TAKEDA.getName();
        attachmentFilePathPiiSecond = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.SPANISH_CIOMS.getName();
        attachmentFilePathNonPiiSecond = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_V0_SAMPLE_1.getName();

        attachmentPiiComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(true)
                .build();

        attachmentNonPiiComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .containsPII(false)
                .build();

        attachmentPiiComponentModelSecond = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .containsPII(true)
                .build();

        attachmentNonPiiComponentModelSecond = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_V0_SAMPLE_1.getName())
                .containsPII(false)
                .build();

        attachmentPiiComponentModelUpdated = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(false)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentNonPiiComponentModelUpdated = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(true)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentPiiComponentModelUpdatedSecond = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(false)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentNonPiiComponentModelUpdatedSecond = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_V0_SAMPLE_1.getName())
                .description(RandomStringUtils.randomAlphabetic(10))
                .containsPII(true)
                .type(DocumentTypeSnowflake.X_RAY)
                .build();

        attachmentFieldsBooleanDto = AttachmentFieldsBooleanDto.builder()
                .type(true)
                .dateAttached(false)
                .description(true)
                .literatureArticle(false)
                .invalidJustification(false)
                .invalidJustificationOther(false)
                .validJustificationOther(false)
                .containsPII(true)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-165080")})
    @Test(groups = {"ELEM-165080", "SanityV8", "English", "V8"},
            description = "CI | Intake | Manually Uploaded Attachment | Edit Function Alignment for CI")
    public void ELEM_165080_VerifyAttachmentEditFunctionalityForCI() {
        File file = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_2.getName())).trigger();

        // Uploaded pii attachment with user 2
        add(new CreateAttachmentFromCasePageFeature(attachmentPiiComponentModel, attachmentFilePathPii)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), false)).trigger();

        // Uploaded non pii attachment with user 2
        add(new CreateAttachmentFromCasePageFeature(attachmentNonPiiComponentModel, attachmentFilePathNonPii)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), attachmentFieldsBooleanDto)).trigger();

        //Verify for user 1
        add(new ChangeIntakeOwnerFeature(TestContext.getIntakeId(), AppUser.US_GLOBAL_INTAKE_USER_1, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();

        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), false)).trigger();

        //Edit attachments
        add(new EditAttachmentFromCasePageFeature(attachmentPiiComponentModelUpdated)).trigger();
        add(new EditAttachmentFromCasePageFeature(attachmentNonPiiComponentModelUpdated)).trigger();

        // Upload pii attachment with user 1
        add(new CreateAttachmentFromCasePageFeature(attachmentPiiComponentModel, attachmentFilePathPiiSecond)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModelSecond.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModelSecond.getAttachmentName(), true)).trigger();
        add(new EditAttachmentFromCasePageFeature(attachmentPiiComponentModelUpdatedSecond)).trigger();


        // Upload non pii attachment with user 1
        add(new CreateAttachmentFromCasePageFeature(attachmentNonPiiComponentModelSecond, attachmentFilePathNonPiiSecond)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModelSecond.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModelSecond.getAttachmentName(), true)).trigger();
        add(new EditAttachmentFromCasePageFeature(attachmentNonPiiComponentModelUpdatedSecond)).trigger();


        //Verify for user 2
        add(new ChangeIntakeOwnerFeature(TestContext.getIntakeId(), AppUser.US_GLOBAL_INTAKE_USER_2, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_2)).trigger();

        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModel.getAttachmentName(), false)).trigger();

        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModelSecond.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentPiiComponentModelSecond.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModelSecond.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentNonPiiComponentModelSecond.getAttachmentName(), false)).trigger();

    }

}