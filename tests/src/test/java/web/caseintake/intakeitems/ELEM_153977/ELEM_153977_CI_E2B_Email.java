package web.caseintake.intakeitems.ELEM_153977;

import data.dto.E2bDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyAssigneeColumnValue;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.EnumUtil;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ItemsCategory.ARCHIVED;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_153977_CI_E2B_Email extends NoLoginWebTest {


    private IntakeComponentModel intakeModel;
    private ArchiveJustificationSnowflake justification;
    SDDto sdModel;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153977_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getLabelLocalized())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getValueKey())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);

    }


    @TmsLinks({@TmsLink("ELEM-153977")})
    @Description("Case Intake | Mark Intake as Archived | Verify Assignee/Owner should reflect the user that marked the record as Archived.")
    @Test(groups = {"ELEM-153977", "SanityV8", "Regression", "Formal", "V8", "English"})
    public void ELEM_153977_CI_E2B_Email() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(intakeModel.getIntakeId())).trigger();
        add(new ArchiveIntakeFeature(justification, false, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new VerifyOwnerFeature(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIntakeStatus(Status.ARCHIVED.getName())).trigger();
        add(new NavigateToWorkListForIntake(ARCHIVED)).trigger();
        add(new VerifyAssigneeColumnValue(Map.of(intakeModel.getIntakeNumber(), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new UnarchiveIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdModel = getSdModelByFileName(StorageFileName.CIOMS.getName());
        add(new NavigateToInbox_Impl(inbox.getId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(inbox.getId(), StorageFileName.CIOMS.getName(), true)).trigger();

        add(new ArchiveIntakeFeature(justification, false, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new VerifyOwnerFeature(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIntakeStatus(Status.ARCHIVED.getName())).trigger();
        add(new NavigateToWorkListForIntake(ARCHIVED)).trigger();
        add(new VerifyAssigneeColumnValue(Map.of(TestContext.getIntakeNumber(), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new UnarchiveIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new ArchiveIntakeFeature(justification, false, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new VerifyOwnerFeature(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIntakeStatus(Status.ARCHIVED.getName())).trigger();
        add(new NavigateToWorkListForIntake(ARCHIVED)).trigger();
        add(new VerifyAssigneeColumnValue(Map.of(TestContext.getIntakeNumber(), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new UnarchiveIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();


    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdModel.getStorageFileType())
                .build();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(StorageFileName.CIOMS.getName()), "application/pdf");
        return ciomsAttachment;
    }

}
