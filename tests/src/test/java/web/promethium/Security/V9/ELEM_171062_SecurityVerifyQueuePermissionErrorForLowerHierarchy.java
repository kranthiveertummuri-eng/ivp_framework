package web.promethium.Security.V9;

import data.constans.UIErrors;
import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.OwnerType;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxitems.ChangeOwnerThroughWorklistActionsMenuFeature;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyChangeOwnerErrorMessageAndCloseFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseprocessing.ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmail_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_171062_SecurityVerifyQueuePermissionErrorForLowerHierarchy extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private InboxComponentModel inbox;
    private String inboxNumber;

    private final EmailDto emailDto = EmailDto.builder()
            .attachmentFileName(StorageFileName.CIOMS.getName())
            .build();


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171062() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(1))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171062")})
    @Description("Security | CP & CI | Verify system is showing an permission error when lower hierarchy user is trying to assign higher hierarchy user's records to QU")
    @Test(groups = {"ELEM-171062", "Formal", "V9", "Promethium"})
    public void ELEM_171062_SecurityIntakeVerifyUserShouldNotBeAbleToChangeIntakeQueueAndSystemShouldShowAnErrorMessageWhileSubmitTheQueueChangeOwnership() {

        //Inbox 1
        add(new LoginAndSendEmail_Impl(emailDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(emailDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();

        //Intake 1
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();

        //Case 1
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();

        //Step 1-4
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_1, SfAppName.CASE_PROCESSING)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new ChangeCaseOwnerQueueFromWorklistPageAndVerifyErrorMessageFeature(caseModel.getCaseNumber(), AppUserGroup.QU_US_DATA_ENTRY.getName(),OwnerType.QUEUES.getName())).trigger();

        //Step 5-8
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new SearchForIntakeFeature(InboxComponentModel.builder().intakeItem(TestContext.getIntakeNumber()).build())).trigger();
        add(new ChangeOwnerThroughWorklistActionsMenuFeature(intakeModel.getIntakeNumber(), AppUserGroup.QU_US_INTAKE.getName(), OwnerType.QUEUES.getName())).trigger();
        add(new VerifyChangeOwnerErrorMessageAndCloseFeature(UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_PERMISSIONS)).trigger();

        //Step 9-11
        inboxNumber = APIPageFactory.getInboxQuery().getInboxNameByInboxID(emailDto.getInboxId());
        add(new SearchForInboxFeature(InboxComponentModel.builder().inboxItem(inboxNumber).build(), ItemsCategory.GENERAL, true)).trigger();
        add(new ChangeOwnerThroughWorklistActionsMenuFeature(inboxNumber, AppUserGroup.QU_US_INBOX.getName(), OwnerType.QUEUES.getName())).trigger();
        add(new VerifyChangeOwnerErrorMessageAndCloseFeature(UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_PERMISSIONS)).trigger();
    }
}
