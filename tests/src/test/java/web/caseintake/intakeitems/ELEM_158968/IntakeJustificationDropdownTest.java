package web.caseintake.intakeitems.ELEM_158968;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class IntakeJustificationDropdownTest extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private ArchiveJustificationSnowflake justification;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155176_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getLabelLocalized())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);
    }

    @TmsLinks({@TmsLink("ELEM-155176")})
    @Description("CI | Intake Record | Verify drop down values from 'Justification' column on Intake UI for all statuses")
    @Test(groups = {"ELEM-155176", "SmokeV8", "Polonium"})
    public void intakeInvalidJustificationTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(intakeModel.getIntakeId())).trigger();
        add(new ArchiveIntakeFeature(justification, false, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new UnarchiveIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, true)).trigger();
        add(new MarkIntakeValidFeature(InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED)).trigger();
        add(new PutIntakeOnHoldFeature()).trigger();
        add(new ReleaseHoldIntakeFeature(intakeModel.getIntakeNumber())).trigger();
    }
}