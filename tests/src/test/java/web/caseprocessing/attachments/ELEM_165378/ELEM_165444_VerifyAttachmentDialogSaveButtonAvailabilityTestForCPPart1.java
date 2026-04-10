package web.caseprocessing.attachments.ELEM_165378;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.attachment.UploadAttachmentAndVerifySaveButtonAvailabilityFeature;
import domain.web.featuresimpl.caseintake.attachment.VerifyAttachmentFieldsFromCasePageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDateTime;

import static data.SystemProperties.*;

public class ELEM_165444_VerifyAttachmentDialogSaveButtonAvailabilityTestForCPPart1 extends NoLoginWebTest {
    private String attachmentFilePathCIOMS;
    private String attachmentFilePathCIOMSJP;
    private String attachmentFilePathSpanishCIOMS;
    private String attachmentFilePathTakeda;
    private String attachmentFilePathE2B;
    private AttachmentComponentModel attachmentE2BDifferences;
    private AttachmentComponentModel attachmentAutopsyReport;
    private AttachmentComponentModel attachmentECGStrip;
    private AttachmentComponentModel attachmentChestXRay;
    private AttachmentComponentModel attachmentPhotograph;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_165444_CP() {

        attachmentFilePathCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();
        attachmentFilePathCIOMSJP = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS_JP.getName();
        attachmentFilePathSpanishCIOMS = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.SPANISH_CIOMS.getName();
        attachmentFilePathTakeda = EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.TAKEDA.getName();
        attachmentFilePathE2B = DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH + StorageFileName.JPEG_SAMPLE.getName();
        LocalDateTime now = LocalDateTime.now();

        attachmentE2BDifferences = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .validity(true)
                .dateAttached(now)
                .type(DocumentTypeSnowflake.E2B_DIFFERENCES_REPORT)
                .build();

        attachmentAutopsyReport = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.SPANISH_CIOMS.getName())
                .type(DocumentTypeSnowflake.AUTOPSY_REPORT)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentECGStrip = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS_JP.getName())
                .type(DocumentTypeSnowflake.ECG_STRIP)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentChestXRay = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.TAKEDA.getName())
                .type(DocumentTypeSnowflake.CHEST_X_RAY)
                .validity(true)
                .dateAttached(now)
                .build();

        attachmentPhotograph = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.JPEG_SAMPLE.getName())
                .type(DocumentTypeSnowflake.PHOTOGRAPH)
                .validity(true)
                .dateAttached(now)
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.DATA_ENTRY_USER_2)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-165444")})
    @Test(groups = {"ELEM-165444", "SanityV8", "English", "V8"},
            description = "CP | Attachment | Verify if DOCUMENT TYPE is not 'Other' then attachment link will be mandatory and 'Save' , 'Save and New' buttons will be inactive -> Part 5")
    public void ELEM_165444_VerifyAttachmentDialogButtonAvailabilityTest_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentE2BDifferences, attachmentFilePathCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentE2BDifferences)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentAutopsyReport, attachmentFilePathSpanishCIOMS)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentAutopsyReport)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentECGStrip, attachmentFilePathCIOMSJP)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentECGStrip)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentChestXRay, attachmentFilePathTakeda)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentChestXRay)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachmentPhotograph, attachmentFilePathE2B)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentPhotograph)).trigger();
    }
}
