package web.caseintake.intakeitems.attachments.ELEM_165378;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.attachment.AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature;
import domain.web.featuresimpl.caseintake.attachment.UploadAttachmentAndVerifySaveButtonAvailabilityFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyAttachmentFieldsFromCasePageFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ELEM_165430_VerifyAttachmentDialogForDocumentTypeOtherTestForCI extends NoLoginWebTest {
    private String attachmentFilePath;
    private AttachmentComponentModel attachment;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165430_CI() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        attachment = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.OTHER)
                .description("Other type")
                .validity(true)
                .dateAttached(LocalDateTime.now())
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-165430")})
    @Test(groups = {"ELEM-165430", "SmokeV8", "English", "V8", "FullIVP"},
            description = "CI/CP | Attachment | Verify if DOCUMENT TYPE is 'Other' Then document validity and attachment date will be blank")
    public void ELEM_165430_VerifyAttachmentDialogForDocumentTypeOtherTestForCI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature(attachment)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachment, attachmentFilePath)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachment)).trigger();
    }
}
