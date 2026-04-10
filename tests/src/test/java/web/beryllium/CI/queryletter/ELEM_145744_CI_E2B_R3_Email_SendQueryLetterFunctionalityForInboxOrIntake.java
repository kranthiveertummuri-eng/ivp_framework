package web.beryllium.CI.queryletter;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.*;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.queryletter.SendQueryLetterAndVerifyThatQueryLetterStatusIsSentFeature;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ELEM_145744_CI_E2B_R3_Email_SendQueryLetterFunctionalityForInboxOrIntake extends NoLoginWebTest {

    private E2bDto e2bDto;
    private static final String ATTACHMENT_FILE_NAME = "ELEM_125832.pdf";

    IntakeComponentModel intakeNewCaseCreated;
    IntakeComponentModel intakeArchived;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_145744_CI_E2B_R3() {
        e2bDto = E2bDto.builder()
                .e2bType(E2bType.R3)
                .xmlName("R3_ELEM_130525")
                .build();
        intakeNewCaseCreated = IntakeComponentModel.builder()
                .status(ItemStatus.NEW_CASE_CREATED.getApiName())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        intakeArchived = IntakeComponentModel.builder()
                .status(ItemStatus.ARCHIVED.getApiName())
                .archiveDate(LocalDateTime.now())
                .archiveJustification(ArchiveJustificationSnowflake.NON_COMPANY_PRODUCT_RELATED_REPORTS.getLabelLocalized())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-145744")})
    @Test(groups = {"Beryllium", "ELEM-145744", "English", "UAT", "V7.2"},
            description = "Send query letter functionality for inbox or intake")
    public void ELEM_145744_CI_E2B_R3_Email() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(false)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId(), false)).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(false)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();
        add(new SendQueryLetterAndVerifyThatQueryLetterStatusIsSentFeature());
        add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName())).trigger();
        add(new Logout_Impl()).trigger();

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(inbox.getId())).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(false)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(inbox.getId(), ATTACHMENT_FILE_NAME, false)).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(false)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();
        add(new SendQueryLetterAndVerifyThatQueryLetterStatusIsSentFeature());
        add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName())).trigger();

        add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, false)).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();
        add(new SendQueryLetterAndVerifyThatQueryLetterStatusIsSentFeature());

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeNewCaseCreated)).trigger();
        add(new NavigateToIntake_Impl(intakeNewCaseCreated.getIntakeId())).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeArchived)).trigger();
        add(new NavigateToIntake_Impl(intakeArchived.getIntakeId())).trigger();
        add(new VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(true)).trigger();

    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }


}
