package web.promethium.PriorityAssignment.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.changeBU.ChangeBUUsingAutoCalculateFeature;
import domain.web.featuresimpl.caseintake.changeBU.VerifyBUChangeHistoryValuesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseOwnerFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyAssigneeColumnValue;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Map;

@Listeners(utils.TestListener.class)
public class ELEM_124710_IntakeAssignedToQueueAfterAutoBUAssignment extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124710_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.DE.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(UIStrings.AUTO_BU_ASSIGNED_EU_CI)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124710")})
    @Test(groups = {"ELEM-124710", "Formal", "FormalV8", "V8"}, description = "Security | CI | Verify that Intake is assigned to Queue when same BU is selected as per Priority Assignment during Auto-calculate Target Bu is selected.")
    public void ELEM_124710() {

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CI_CP_EU_USER, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyCaseOwnerFeature(AppUser.CI_CP_EU_USER.getName())).trigger();
        add(new ChangeBUUsingAutoCalculateFeature(UIStrings.AUTO_CALCULATE_BTN_ALERT_CI)).trigger();
        add(new SearchForIntakeFeature(TestContext.getIntakeNumber(), ItemsCategory.GENERAL, true)).trigger();
        add(new VerifyAssigneeColumnValue(Map.of(TestContext.getIntakeNumber(), AppUserGroup.QU_EU_INTAKE.getName()))).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
