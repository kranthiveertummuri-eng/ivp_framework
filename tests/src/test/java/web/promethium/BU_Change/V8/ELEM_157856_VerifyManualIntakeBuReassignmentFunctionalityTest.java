package web.promethium.BU_Change.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.globalheader.VerifyOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_157856_VerifyManualIntakeBuReassignmentFunctionalityTest extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157856() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-157856")})
    @Description("Security | CI -Intake BU Assignment | Verify Manual BU Assignment flow with \"Apply\" changes button click functionality")
    @Test(groups = {"ELEM-157856", "Smoke", "V8", "Promethium"})
    public void ELEM_157856_VerifyManualIntakeBuReassignmentFunctionalityTest() {
        add(new CreateIntakeFeature(AppUser.US_GLOBAL_INTAKE_USER_1, intakeModel)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW.getName(), UIStrings.CHANGE_INTAKE_BU_WARNING_MESSAGE)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.SAFETY_REVIEW_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyOwnerFeature(AppUserGroup.QU_SAFETY_INTAKE.getName())).trigger();
    }
}
