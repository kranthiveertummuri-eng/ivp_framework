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
import domain.web.featuresimpl.caseintake.attachment.VerifyAttachmentFieldsFromCasePageFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static data.SystemProperties.*;

public class ELEM_165450_VerifyAttachmentDialogSaveButtonAvailabilityTestForCICPPart3 extends NoLoginWebTest {
    private String attachmentFilePathCIOMS;
    private String attachmentFilePathCIOMSJP;
    private String attachmentFilePathSpanishCIOMS;
    private String attachmentFilePathTakeda;
    private String attachmentFilePathE2B;
    private String attachmentFilePathJPEG;
    private String attachmentFilePathR3;
    private String attachmentFilePathR2Plus;
    private String attachmentFilePathR2PLUSEU;
    private String attachmentFilePathJPG;
    private String attachmentFilePathR2PVI;
    private String attachmentFilePathR2EMA;
    private AttachmentComponentModel attachmentACKOfReceiptCI;
    private AttachmentComponentModel attachmentSDRedactedCI;
    private AttachmentComponentModel attachmentSDTranslatedCI;
    private AttachmentComponentModel attachmentPTCInvestigationCI;
    private AttachmentComponentModel attachmentXRayCI;
    private AttachmentComponentModel attachmentMRICI;
    private AttachmentComponentModel attachmentSDRedactedCP;
    private AttachmentComponentModel attachmentSDTranslatedCP;
    private AttachmentComponentModel attachmentPTCInvestigationCP;
    private AttachmentComponentModel attachmentXRayCP;
    private AttachmentComponentModel attachmentMRICP;
    private AttachmentComponentModel attachmentACKOfReceiptCP;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165450_CI_CP() {

        attachmentFilePathCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        attachmentFilePathCIOMSJP = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_JP.getName();
        attachmentFilePathSpanishCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.SPANISH_CIOMS.getName();
        attachmentFilePathTakeda = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.TAKEDA.getName();
        attachmentFilePathE2B = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R2.getName();
        attachmentFilePathJPEG = DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH + StorageFileName.JPEG_SAMPLE.getName();
        attachmentFilePathJPG = DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH + StorageFileName.JPG_SAMPLE.getName();
        attachmentFilePathR2PLUSEU = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R2_PLUS_EU.getName();
        attachmentFilePathR2Plus = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R2_PLUS.getName();
        attachmentFilePathR3 = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R3.getName();
        attachmentFilePathR2PVI = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_PVI.getName();
        attachmentFilePathR2EMA = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R2_EMA.getName();

        LocalDateTime now = LocalDateTime.now();

        attachmentACKOfReceiptCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.ACK_OF_RECEIPT)
                .build();

        attachmentSDRedactedCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .type(DocumentTypeSnowflake.SOURCE_DOCUMENT_REDACTED)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentSDTranslatedCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_JP.getName())
                .type(DocumentTypeSnowflake.SOURCE_DOCUMENT_TRANSLATED)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentPTCInvestigationCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .type(DocumentTypeSnowflake.PTC_INVESTIGATION)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentXRayCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R2.getName())
                .type(DocumentTypeSnowflake.X_RAY)
                .validity(true)
                .dateAttached(now)
                .build();
        attachmentMRICI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_PVI.getName())
                .type(DocumentTypeSnowflake.MRI)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentSDRedactedCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.JPG_SAMPLE.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.SOURCE_DOCUMENT_REDACTED)
                .build();

        attachmentSDTranslatedCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R2_PLUS_EU.getName())
                .type(DocumentTypeSnowflake.SOURCE_DOCUMENT_TRANSLATED)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentPTCInvestigationCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R2_PLUS.getName())
                .type(DocumentTypeSnowflake.PTC_INVESTIGATION)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentXRayCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R3.getName())
                .type(DocumentTypeSnowflake.X_RAY)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentMRICP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.JPEG_SAMPLE.getName())
                .type(DocumentTypeSnowflake.MRI)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentACKOfReceiptCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R2_EMA.getName())
                .type(DocumentTypeSnowflake.ACK_OF_RECEIPT)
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

    @TmsLinks({@TmsLink("ELEM-165450")})
    @Test(groups = {"ELEM-165450", "FormalV8", "RegressionV8", "V8"},
            description = "CI/CP | Attachment | Verify if DOCUMENT TYPE is not 'Other' then attachment link will be mandatory and 'Save' , 'Save and New' buttons will be inactive -> Part 3")
    public void eLEM_165450_VerifyAttachmentDialogSaveButtonAvailabilityTestForCICPPart3() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentACKOfReceiptCI, attachmentFilePathCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentACKOfReceiptCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSDRedactedCI, attachmentFilePathSpanishCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSDRedactedCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSDTranslatedCI, attachmentFilePathCIOMSJP)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSDTranslatedCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentPTCInvestigationCI, attachmentFilePathTakeda)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentPTCInvestigationCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentXRayCI, attachmentFilePathE2B)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentXRayCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentMRICI, attachmentFilePathR2PVI)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentMRICI)).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId() , AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentACKOfReceiptCP, attachmentFilePathR2EMA)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentACKOfReceiptCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSDRedactedCP, attachmentFilePathJPG)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSDRedactedCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSDTranslatedCP, attachmentFilePathR2PLUSEU)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSDTranslatedCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentPTCInvestigationCP, attachmentFilePathR2Plus)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentPTCInvestigationCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentXRayCP, attachmentFilePathR3)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentXRayCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentMRICP, attachmentFilePathJPEG)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentMRICP)).trigger();
    }
}
