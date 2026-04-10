package web.polonium.CI.attachments.V9;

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
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static data.SystemProperties.*;

public class ELEM_169350_VerifyEMLAndXMLFileUploadCICPTest extends NoLoginWebTest {
    private String attachmentFilePathEML;
    private String attachmentFilePathEML2;
    private String attachmentFilePathR2PVI;
    private String attachmentFilePathR2EMA;
    private AttachmentComponentModel attachmentEMLCI;
    private AttachmentComponentModel attachmentXMLCI;
    private AttachmentComponentModel attachmentEMLCP;
    private AttachmentComponentModel attachmentXMLCP;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169350_CI_CP() {

        attachmentFilePathEML = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.EML_FILE.getName();
        attachmentFilePathEML2 = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.EML_FILE2.getName();
        attachmentFilePathR2PVI = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_PVI.getName();
        attachmentFilePathR2EMA = E2B_ATTACHMENTS_FOLDER_PATH + StorageFileName.E2B_R2_EMA.getName();

        LocalDateTime now = LocalDateTime.now();

        attachmentEMLCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.EML_FILE.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.ACK_OF_RECEIPT)
                .build();

        attachmentXMLCI = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_PVI.getName())
                .type(DocumentTypeSnowflake.X_RAY)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentEMLCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.EML_FILE2.getName())
                .type(DocumentTypeSnowflake.MRI)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentXMLCP = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.E2B_R2_EMA.getName())
                .type(DocumentTypeSnowflake.MRI)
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

    @TmsLinks({@TmsLink("ELEM-169350")})
    @Description("[U] CI/CP | Manual Attachment | Attachment section | Verify that Attachments section Allow File Types as .EML & .XML for Manual Upload")
    @Test(groups = {"ELEM-169350", "FormalV9", "RegressionV9", "SanityV9", "English"})

    public void eLEM_169350_VerifyEMLAndXMLFileUploadCICPTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentEMLCI, attachmentFilePathEML)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentEMLCI)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentXMLCI, attachmentFilePathR2PVI)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentXMLCI)).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new ChangeCaseOwnerFeature(TestContext.getCaseId() , AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentEMLCP, attachmentFilePathEML2)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentEMLCP)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentXMLCP, attachmentFilePathR2EMA)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentXMLCP)).trigger();
    }
}
