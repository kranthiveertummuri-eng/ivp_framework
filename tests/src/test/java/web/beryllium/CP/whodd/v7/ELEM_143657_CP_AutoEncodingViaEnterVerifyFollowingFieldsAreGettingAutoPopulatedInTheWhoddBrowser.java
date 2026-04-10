package web.beryllium.CP.whodd.v7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM143657_143660_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_143657_CP_AutoEncodingViaEnterVerifyFollowingFieldsAreGettingAutoPopulatedInTheWhoddBrowser extends NoLoginWebTest {

    private final String productNameAsReported = "Tussin cough";
    private final String ingredient = "Dextromethorphan hydrobromide";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_143657_CP() {
        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING);
                    add(new CreateCaseFeature(CaseComponentModel.builder()
                            .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                            .countryOfIncidence(CountrySnowflake.US)
                            .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                            .caseType(CaseTypeSnowflake.SOLICITED)
                            .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                            .businessUnit(BusinessUnit.BU_US_GBL)
                            .build())).trigger();
        });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_143657_CP() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToCaseByIdAndAssignToSelf(TestContext.getCaseId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-143657")})
    @Test(groups = {"Beryllium", "ELEM-143657", "Sanity", "English", "V7"},
            description = "CI/CP | WHODD | Auto Encoding via Enter | Verify following fields are getting auto populated in the WHODD browser")
    public void ELEM143657_CP() {
        add(new ELEM143657_143660_Impl(
                productNameAsReported,
                ingredient
        )).trigger();
    }
}
