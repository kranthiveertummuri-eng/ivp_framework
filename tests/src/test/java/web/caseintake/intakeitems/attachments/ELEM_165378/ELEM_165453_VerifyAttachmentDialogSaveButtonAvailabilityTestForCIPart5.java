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
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static data.SystemProperties.*;

public class ELEM_165453_VerifyAttachmentDialogSaveButtonAvailabilityTestForCIPart5 extends NoLoginWebTest {
    private String attachmentFilePathCIOMS;
    private String attachmentFilePathCIOMSJP;
    private String attachmentFilePathSpanishCIOMS;
    private String attachmentFilePathTakeda;
    private String attachmentFilePathE2B;
    private AttachmentComponentModel attachmentSaeReport;
    private AttachmentComponentModel attachmentEMADocument;
    private AttachmentComponentModel attachmentFDADocument;
    private AttachmentComponentModel attachmentPDMA;
    private AttachmentComponentModel attachmentSummary;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165453_CI() {

        attachmentFilePathCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        attachmentFilePathCIOMSJP = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_JP.getName();
        attachmentFilePathSpanishCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.SPANISH_CIOMS.getName();
        attachmentFilePathTakeda = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.TAKEDA.getName();
        attachmentFilePathE2B = DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH + StorageFileName.JPEG_SAMPLE.getName();

        LocalDateTime now = LocalDateTime.now();
        attachmentSaeReport = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.SAE_REPORT)
                .build();

        attachmentPDMA = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_JP.getName())
                .type(DocumentTypeSnowflake.PMDA_ATTACHMENT)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentFDADocument = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.JPEG_SAMPLE.getName())
                .type(DocumentTypeSnowflake.FDA_REQUESTED_DOCUMENT)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentSummary = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .type(DocumentTypeSnowflake.SUMMARY_OF_FOLLOW_UP_MERGING)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentEMADocument = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .type(DocumentTypeSnowflake.EMA_REQUESTED_DOCUMENT)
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

    @TmsLinks({@TmsLink("ELEM-165453")})
    @Test(groups = {"ELEM-165453", "Formal", "English", "V8"},
            description = "CI | Attachment | Verify if DOCUMENT TYPE is not 'Other' then attachment link will be mandatory and 'Save' , 'Save and New' buttons will be inactive -> Part 5")
    public void ELEM_165453_VerifyAttachmentDialogButtonAvailabilityTest_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSaeReport, attachmentFilePathCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSaeReport)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentPDMA, attachmentFilePathCIOMSJP)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentPDMA)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentSummary, attachmentFilePathTakeda)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSummary)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentEMADocument, attachmentFilePathSpanishCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentEMADocument)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentFDADocument, attachmentFilePathE2B)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentFDADocument)).trigger();
    }
}
