package web.beryllium.CP.whodd.v6;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM102836_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_102836_CP_AutoEncodingOnHitOfEnterCoiSubstanceIngredientNameProductNameAsReported1ResultsVerifyProductIsEncodedWithMahNotSpecified extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_102836_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-102836")})
    @Test(groups = {"Beryllium", "ELEM-102836", "Sanity", "English", "V6"},
            description = "V6 | CI/CP | WHODD | Manual Flow | Auto-encoding on hit of Enter | COI + Substance/Ingredient Name (Product Name as Reported) > 1 results -> Verify Product is encoded with MAH - Not Specified")
    public void ELEM102836_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM102836_Impl()).trigger();
    }
}