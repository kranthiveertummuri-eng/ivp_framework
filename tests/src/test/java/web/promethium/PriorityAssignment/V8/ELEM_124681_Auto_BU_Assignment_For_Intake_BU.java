package web.promethium.PriorityAssignment.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.changeBU.ChangeBUUsingAutoCalculateFeature;
import domain.web.featuresimpl.caseintake.changeBU.VerifyBUChangeHistoryValuesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyRecordBUColumnValue;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_124681_Auto_BU_Assignment_For_Intake_BU extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124681_CI() {
        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(UIStrings.AUTO_BU_ASSIGNED_US_CI)
                .build();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .countryOfIncidence(CountrySnowflake.US)
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124681")})
    @Test(groups = {"ELEM-124681", "Formal", "V8"}, description = "Security | CI | Verify that system should auto Change the Intake BU as per Priority assignment when user click on Auto-Calculate target BU.")
    public void ELEM_124681() {
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new ChangeBUUsingAutoCalculateFeature(UIStrings.AUTO_CALCULATE_BTN_ALERT_CI)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SearchForIntakeFeature(intake.getIntakeItem(), ItemsCategory.GENERAL, true)).trigger();
        add(new VerifyRecordBUColumnValue(intake.getIntakeItem(), BusinessUnit.BU_US_GBL.getName())).trigger();
        add(new NavigateToIntake_Impl(intake.getId())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
