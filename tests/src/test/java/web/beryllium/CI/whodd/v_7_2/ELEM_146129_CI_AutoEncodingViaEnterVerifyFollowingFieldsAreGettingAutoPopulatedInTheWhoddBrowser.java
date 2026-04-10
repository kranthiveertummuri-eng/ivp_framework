package web.beryllium.CI.whodd.v_7_2;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM_146129_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_146129_CI_AutoEncodingViaEnterVerifyFollowingFieldsAreGettingAutoPopulatedInTheWhoddBrowser extends NoLoginWebTest {
    private final ProductComponentModel product = ProductComponentModel.builder()
            .productNameAsReported("Ketazon")
            .genericName("Kebuzone")
            .productName("Ketazon")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_146129_CI() {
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
    public void beforeMethod_ELEM_146129_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToIntakeById(TestContext.getIntakeId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-146129")})
    @Test(groups = {"Beryllium", "ELEM-146129", "Sanity", "Formal", "English", "V7.2"},
            description = "CI | WHODD > Hybrid encoding via Save button | Population of Approval Name, Clinical Name, Product Name post encoding of WHODD products")
    public void ELEM_146129_CI() {
        add(new ELEM_146129_Impl(
                product,
                true
        )).trigger();
    }

}