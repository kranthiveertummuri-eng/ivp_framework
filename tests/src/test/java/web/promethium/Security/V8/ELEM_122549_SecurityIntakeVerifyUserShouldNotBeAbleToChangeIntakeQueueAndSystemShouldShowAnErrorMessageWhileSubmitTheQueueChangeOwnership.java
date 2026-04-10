package web.promethium.Security.V8;

import data.constans.UIErrors;
import data.constans.UIMessages;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.OwnerType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxitems.ChangeOwnerThroughWorklistActionsMenuFeature;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyChangeOwnerErrorMessageAndCloseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.globalheader.VerifyToasterPopupDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_122549_SecurityIntakeVerifyUserShouldNotBeAbleToChangeIntakeQueueAndSystemShouldShowAnErrorMessageWhileSubmitTheQueueChangeOwnership extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_122549() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(1))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-122549")})
    @Description("Security | Intake | Verify User should not be able to change Intake Queue and system should show an error message while submit the Queue change ownership")
    @Test(groups = {"ELEM-122549", "Sanity", "V8", "Promethium"})
    public void ELEM_122549_SecurityIntakeVerifyUserShouldNotBeAbleToChangeIntakeQueueAndSystemShouldShowAnErrorMessageWhileSubmitTheQueueChangeOwnership() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new SearchForIntakeFeature(InboxComponentModel.builder().intakeItem(TestContext.getIntakeNumber()).build())).trigger();
        add(new ChangeOwnerThroughWorklistActionsMenuFeature(TestContext.getIntakeNumber(), AppUserGroup.QU_EU_INTAKE.getName(), OwnerType.QUEUES.getName())).trigger();
        add(new VerifyChangeOwnerErrorMessageAndCloseFeature(UIErrors.BUSINESS_UNIT_CANNOT_BE_UPDATED)).trigger();
        add(new ChangeOwnerThroughWorklistActionsMenuFeature(TestContext.getIntakeNumber(), AppUser.CASE_INTAKE_US_SUPERVISOR.getName(), OwnerType.USERS.getName())).trigger();
        add(new VerifyToasterPopupDisplayedFeature(
                ToasterPopupDto.builder().message(UIMessages.nameOwnsTheRecord(AppUser.CASE_INTAKE_US_SUPERVISOR.getName(),
                TestContext.getIntakeNumber())).build())).trigger();
    }
}
