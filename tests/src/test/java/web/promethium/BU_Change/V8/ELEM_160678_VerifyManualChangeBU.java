package web.promethium.BU_Change.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.ChangeBusinessUnitCPFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseOwnerAndCurrentStageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseprocessing.CaseOwner.QU_SAFETY_DE;
import static data.enums.caseprocessing.CaseStage.DATA_ENTRY;

public class ELEM_160678_VerifyManualChangeBU extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160678_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160678")})
    @Description("Security | Change BU|Verify Manual BU assignment flow with ''Apply' button click functionality & validations.")
    @Test(groups = {"ELEM-160678", "SanityV8", "V8", "Promethium"})
    public void verifyBusinessUnitChangeHistoryTest() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ChangeBusinessUnitCPFeature(BusinessUnit.BU_SAFETY_REVIEW.getName())).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.ALL_BU_FULL_IVP_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();

        add(new VerifyCaseOwnerAndCurrentStageFeature(DATA_ENTRY.getName(), QU_SAFETY_DE.getName())).trigger();
    }
}
