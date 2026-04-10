package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158349_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;
@Listeners(utils.TestListener.class)
public class ELEM_158349_Verify_UI_Fields_update_for_Vaccine_details_section extends NoLoginWebTest {
    private String productName = ProductEncodingTerms.COVISHIELD;
    private CaseComponentModel caseModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158349_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-158349")})
    @Test(description = "V8 | CP |  Vaccines | Verify UI fields updates for Vaccination details section",
            groups = {"Actinium_Sanity","Actinium_Formal","Actinium_v8"})
    public void ELEM_158349_Verify_UI_Fields_update_for_Vaccine_details_section() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM158349_Impl(productName)).trigger();
    }
}
