package web.caseprocessing.attachments.ELEM_165378;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.attachment.ELEM_167177_UploadAttachmentAndVerifySaveButtonAvailabilityFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ELEM_167177_VerifyAttachmentDialogForDocumentTypeOtherTestForCP extends NoLoginWebTest {
    private String attachmentFilePath;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167177_CP() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167177")})
    @Test(groups = {"ELEM-167177", "SanityV8", "English", "V8"},
            description = "CI/CP | Attachment | Verify 'Save' , 'Save and New' buttons When Attachment type is other and remaining picklist values")
    public void ELEM_167177_VerifyAttachmentDialogForDocumentTypeOtherTestForCP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ELEM_167177_UploadAttachmentAndVerifySaveButtonAvailabilityFeature(DocumentTypeSnowflake.ACK_OF_RECEIPT, attachmentFilePath)).trigger();
    }
}
