package web.caseprocessing.attachments.ELEM_159251;

import data.SystemProperties;
import data.dto.AttachmentFieldsBooleanDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.*;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_159251_E2B_R2 extends NoLoginWebTest {

    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;
    private AttachmentComponentModel attachmentUploadedModifiedComponentModel;
    private AttachmentComponentModel attachmentSourceModifiedComponentModel;
    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto;
    private String attachmentFilePath;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159251_CI() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        attachmentUploadedOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(false)
                .build();

        attachmentUploadedModifiedComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(true)
                .build();

        attachmentSourceModifiedComponentModel = AttachmentComponentModel.builder()
                .attachmentName(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized())
                .containsPII(false)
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

    @TmsLinks({@TmsLink("ELEM-159251")})
    @Test(groups = {"ELEM-159251", "Smoke", "English", "V8"},
            description = "[U] CP | Attachments | Verify the PII unrestricted user for the attachments section")
    public void ELEM111856_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        // Uploaded attachment
        add(new CreateAttachmentFromCasePageFeature(attachmentUploadedOriginalComponentModel, attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();

        add(new EditAttachmentFromCasePageFeature(attachmentUploadedModifiedComponentModel)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentUploadedModifiedComponentModel)).trigger();
        add(new VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), attachmentFieldsBooleanDto)).trigger();
        add(new DeleteAttachmentAndVerifyItIsDeletedFromCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName())).trigger();

        // Source attachment
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), false)).trigger();
        add(new VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), attachmentFieldsBooleanDto)).trigger();
        add(new EditAttachmentFromCasePageFeature(attachmentSourceModifiedComponentModel)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSourceModifiedComponentModel)).trigger();

    }

}