package web.promethium.Security.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.ELEM_122617_SecurityCaseChangeBUVerifyUIOfBusinessUnitAssignmentModalWindow_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_122617_SecurityCPVerifyThatAssignBackToCurrentBusinessUnitOptionShouldBeDisabledWhenTheCaseIsAlreadyAssignedToQueue extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_122617() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-122617")})
    @Description("Security | CP | Verify that Assign Back to current Business Unit Option should be disabled when the case is already assigned to Queue")
    @Test(groups = {"ELEM-122617", "Sanity", "V8", "Promethium"})
    public void ELEM_122617_SecurityCPVerifyThatAssignBackToCurrentBusinessUnitOptionShouldBeDisabledWhenTheCaseIsAlreadyAssignedToQueue() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new ELEM_122617_SecurityCaseChangeBUVerifyUIOfBusinessUnitAssignmentModalWindow_Impl()).trigger();
    }

}
