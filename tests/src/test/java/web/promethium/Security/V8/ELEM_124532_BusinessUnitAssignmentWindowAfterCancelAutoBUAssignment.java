package web.promethium.Security.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.changeBU.ChangeBUUsingAutoCalculateFeature;
import domain.web.featuresimpl.caseintake.changeBU.ChangeBUUsingAutoCalculateFeatureCancel;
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
public class ELEM_124532_BusinessUnitAssignmentWindowAfterCancelAutoBUAssignment extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124532_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124532")})
    @Test(groups = {"ELEM-124532", "Formal", "FormalV8", "V8"}, description = "Security | CP | Verify that 'Business Unit Assignment' window is displayed by click on Cancel Button in pop up message.")
    public void ELEM_124532() {
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId(), true)).trigger();
        add(new VerifyCaseOwnerAndCurrentStageFeature(DATA_ENTRY.getName(), AppUser.CI_CP_EU_USER.getName())).trigger();
        add(new ChangeBUUsingAutoCalculateFeatureCancel(UIStrings.AUTO_CALCULATE_BTN_ALERT_CP)).trigger();
    }
}
