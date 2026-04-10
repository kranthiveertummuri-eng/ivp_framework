package singlethread.promethium.PriorityAssignment.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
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
import domain.web.featuresimpl.caseintake.listviews.VerifyRecordBUColumnValue;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_124763_Auto_BU_Assignment_when_no_match_found_Auto_Calculate extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156233_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS.getLabelLocalized())
                .caseType(CaseTypeSnowflake.UNSOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_NS_CASES.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(UIStrings.INTAKE_AUTO_ASSIGNED_ROW_BU)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124763")})
    @Test(groups = {"ELEM-124763", "Formal", "SanityV8", "Sanity", "V8"}, description = "Security | CI | Verify that Intake are assigned to ROW BU When there is no match found during auto-calculate target button is clicked.")
    public void ELEM_124763() {
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CI_SUPER_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
        add(new CreateIntakeFeature(AppUser.MULTIBU_CI_SUPER_USER, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new ChangeBUUsingAutoCalculateFeature(UIStrings.AUTO_CALCULATE_BTN_ALERT_CI)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SearchForIntakeFeature(TestContext.getIntakeNumber(), ItemsCategory.GENERAL, true)).trigger();
        add(new VerifyRecordBUColumnValue(TestContext.getIntakeNumber(), BusinessUnit.BU_US_GBL.getName())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
