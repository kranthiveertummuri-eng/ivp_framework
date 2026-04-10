package web.caseintake.intakeitems.ELEM_158299;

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
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_158299_CI_E2BR2 extends NoLoginWebTest {


    private AttachmentComponentModel attachmentOriginalComponentModel;
    private AttachmentComponentModel attachmentModifiedComponentModel;
    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto;
    private String attachmentFilePath;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158299_CI() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        attachmentOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.CT)
                .description("Desc")
                .build();

        attachmentModifiedComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.X_RAY)
                .description("Desc Updated")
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


    @TmsLinks({@TmsLink("ELEM-158299")})
    @Description("[U] inbox & Intake | Verify the new changes into intake Attachments section")
    @Test(groups = {"ELEM-158299", "SmokeV8", "Regression", "Formal", "V8", "V7.2", "English"})
    public void ELEM_158299_CI_E2B_Email() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.E2B_DECODED_FILE.getLabelLocalized(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.E2B_DECODED_FILE.getLabelLocalized(), false)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), false)).trigger();
        add(new CreateAttachmentFromCasePageFeature(attachmentOriginalComponentModel, attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new EditAttachmentFromCasePageFeature(attachmentModifiedComponentModel)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentModifiedComponentModel)).trigger();
        add(new VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), attachmentFieldsBooleanDto)).trigger();
        add(new DeleteAttachmentAndVerifyItIsDeletedFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName())).trigger();
    }

}
