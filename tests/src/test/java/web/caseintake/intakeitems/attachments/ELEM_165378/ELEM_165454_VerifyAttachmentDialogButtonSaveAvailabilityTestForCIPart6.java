package web.caseintake.intakeitems.attachments.ELEM_165378;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.attachment.UploadAttachmentAndVerifySaveButtonAvailabilityFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ELEM_165454_VerifyAttachmentDialogButtonSaveAvailabilityTestForCIPart6 extends NoLoginWebTest {
    private String attachmentFilePathCIOMS;
    private String attachmentFilePathSpanishCIOMS;
    private String attachmentFilePathTakeda;
    private String attachmentFilePathE2B;    private AttachmentComponentModel attachmentE2BDecodedFile;
    private AttachmentComponentModel attachmentSourceICSR;
    private AttachmentComponentModel attachmentE2BAdditionalDoc;
    private AttachmentComponentModel attachmentEvaluationSummary;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165454_CI() {
        attachmentFilePathCIOMS = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        attachmentFilePathSpanishCIOMS = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.SPANISH_CIOMS.getName();
        attachmentFilePathTakeda = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.TAKEDA.getName();
        attachmentFilePathE2B = SystemProperties.DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH + StorageFileName.JPEG_SAMPLE.getName();

        LocalDateTime now = LocalDateTime.now();
        attachmentE2BAdditionalDoc = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.E2B_ADDITIONAL_DOCUMENTS)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentE2BDecodedFile = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .type(DocumentTypeSnowflake.E2B_DECODED_FILE)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentEvaluationSummary = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .type(DocumentTypeSnowflake.EVALUATION_SUMMARY)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentSourceICSR = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.JPEG_SAMPLE.getName())
                .type(DocumentTypeSnowflake.SOURCE_ICSR_XML)
                .validity(true)
                .dateAttached(now)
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

    @TmsLinks({@TmsLink("ELEM-165454")})
    @Test(groups = {"ELEM-165454", "Regression", "English", "V8"},
            description = "CI | Attachment | Verify if DOCUMENT TYPE is not 'Other' then attachment link will be mandatory and 'Save' , 'Save and New' buttons will be inactive -> Part 6\n")
    public void ELEM_165454_VerifyAttachmentDialogButtonAvailabilityTest_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentE2BAdditionalDoc, attachmentFilePathCIOMS)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentEvaluationSummary, attachmentFilePathTakeda)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentE2BDecodedFile, attachmentFilePathSpanishCIOMS)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSourceICSR, attachmentFilePathE2B)).trigger();
    }
}
