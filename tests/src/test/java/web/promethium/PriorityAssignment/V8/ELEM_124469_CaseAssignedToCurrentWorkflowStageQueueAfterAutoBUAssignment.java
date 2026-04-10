package web.promethium.PriorityAssignment.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.changeBU.ChangeBUUsingAutoCalculateFeature;
import domain.web.featuresimpl.caseintake.changeBU.VerifyBUChangeHistoryValuesFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyCaseOwnerAndCurrentStageFeature;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseprocessing.CaseStage.DATA_ENTRY;

@Listeners(utils.TestListener.class)
public class ELEM_124469_CaseAssignedToCurrentWorkflowStageQueueAfterAutoBUAssignment extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124469_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_EU_GBL.getName())
                .assignedBy(UIStrings.SYSTEM)
                .justification(UIStrings.AUTO_BU_ASSIGNED_EU_CP)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124469")})
    @Test(groups = {"ELEM-124469", "Formal", "FormalV8", "V8"}, description = "Security | CP | Verify that Case is assigned to Current Workflow stage Queue when same BU is selected as per Priority Assignment during Auto-calculate Target Bu is selected.")
    public void ELEM_124469() {

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId(), true)).trigger();
        add(new VerifyCaseOwnerAndCurrentStageFeature(DATA_ENTRY.getName(), AppUser.CI_CP_EU_USER.getName())).trigger();
        add(new ChangeBUUsingAutoCalculateFeature(UIStrings.AUTO_CALCULATE_BTN_ALERT_CP)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new NavigateToCase(caseModel.getCaseId(), false)).trigger();
        add(new VerifyCaseOwnerAndCurrentStageFeature(DATA_ENTRY.getName(), AppUserGroup.QU_EU_DATA_ENTRY.getName())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
