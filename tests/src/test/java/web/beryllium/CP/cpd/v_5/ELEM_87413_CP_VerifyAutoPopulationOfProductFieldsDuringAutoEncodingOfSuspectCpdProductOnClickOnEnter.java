package web.beryllium.CP.cpd.v_5;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_87413_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_87413_CP_VerifyAutoPopulationOfProductFieldsDuringAutoEncodingOfSuspectCpdProductOnClickOnEnter extends NoLoginWebTest {
private CaseComponentModel caseModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_87413_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-87413")})
    @Test(groups = {"Beryllium", "ELEM-87413", "Sanity", "English", "V5"}, description = "Verify auto-population of product fields during auto-encoding of \"Suspect\" CPD product (on click on Enter) for solicited cases from configured Non-clinical trials/studies")
    public void ELEM_87413_CPD_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_87413_Impl())
                .trigger();

    }

}