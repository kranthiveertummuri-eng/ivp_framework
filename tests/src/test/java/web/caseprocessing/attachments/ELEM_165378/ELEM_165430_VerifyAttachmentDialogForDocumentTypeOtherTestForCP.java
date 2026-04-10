package web.caseprocessing.attachments.ELEM_165378;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.attachment.AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature;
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

public class ELEM_165430_VerifyAttachmentDialogForDocumentTypeOtherTestForCP extends NoLoginWebTest {
    private String attachmentFilePath;
    private AttachmentComponentModel attachment;

    private CaseComponentModel caseModel;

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

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.DATA_ENTRY_USER_2)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-165430")})
    @Test(groups = {"ELEM-165430", "SmokeV8", "English", "V8", "FullIVP"},
            description = "CI/CP | Attachment | Verify if DOCUMENT TYPE is 'Other' Then document validity and attachment date will be blank")
    public void ELEM_165430_VerifyAttachmentDialogForDocumentTypeOtherTestForCP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature(attachment)).trigger();
        add(new UploadAttachmentAndVerifySaveButtonAvailabilityFeature(attachment, attachmentFilePath)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachment)).trigger();
    }
}
