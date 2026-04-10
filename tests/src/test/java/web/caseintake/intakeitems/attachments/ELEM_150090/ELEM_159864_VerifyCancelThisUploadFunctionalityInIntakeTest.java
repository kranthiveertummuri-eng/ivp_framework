package web.caseintake.intakeitems.attachments.ELEM_150090;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.attachment.UploadAttachmentCancelFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_159864_VerifyCancelThisUploadFunctionalityInIntakeTest extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String attachmentFilePath;
    private AttachmentComponentModel attachmentOriginalComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159868_CI() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        attachmentOriginalComponentModel= AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .type(DocumentTypeSnowflake.CT)
                .description("Desc")
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-159868")})
    @Description("Intake | Verify user is able to remove added file from Upload popup")
    @Test(groups = {"ELEM-159868", "FormalV8", "RegressionV8"})

    public void eLEM_159864_VerifyCancelThisUploadFunctionalityInIntakeTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new UploadAttachmentCancelFeature(attachmentOriginalComponentModel, attachmentFilePath, true)).trigger();
    }
}