package web.beryllium.CI.whodd.v_7_2;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM143657_143660_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_143657_CI_AutoEncodingViaEnterVerifyFollowingFieldsAreGettingAutoPopulatedInTheWhoddBrowser extends NoLoginWebTest {

    private final String productNameAsReported = "Tussin cough";
    private final String ingredient = "Dextromethorphan hydrobromide";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_143657_CI() {
        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE);
                    add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, IntakeComponentModel.builder()
                            .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                            .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                            .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                            .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                            .localReceiptDate(LocalDate.now().minusDays(2))
                            .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                            .build())).trigger();
                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_143657_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToIntakeById(TestContext.getIntakeId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-143657")})
    @Test(groups = {"Beryllium", "ELEM-143657", "Sanity", "English", "V7"},
            description = "CI/CP | WHODD | Auto Encoding via Enter | Verify following fields are getting auto populated in the WHODD browser")
    public void ELEM143657_CI() {
        add(new ELEM143657_143660_Impl(
                productNameAsReported,
                ingredient
        )).trigger();
    }
}
