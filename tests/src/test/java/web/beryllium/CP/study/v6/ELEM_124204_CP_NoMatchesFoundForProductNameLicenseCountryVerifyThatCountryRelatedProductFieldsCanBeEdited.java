package web.beryllium.CP.study.v6;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.study.ELEM_124204_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_124204_CP_NoMatchesFoundForProductNameLicenseCountryVerifyThatCountryRelatedProductFieldsCanBeEdited extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124204_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124204")})
    @Test(groups = {"Beryllium", "English", "Sanity", "ELEM-124204", "V6"},
            alwaysRun = true, description = "CI/CP | Manual Encoding from Study Browser | No matches found for Product Name & License Country that equals to COI + Single match for Product Name -> Verify product variations/licenses and verify that country-related product fields can be edited")
    public void ELEM_124204_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_124204_Impl(
                "WNDG002",
                "WNDG002 Run-In",
                "SODIUM FLUORIDE 1.1% TOOTHPASTE - DENTAL",
                List.of("Flouride"),
                "",
                "United States",
                "FDA-2020-MKT-00033",
                ""
        )).trigger();
    }

}