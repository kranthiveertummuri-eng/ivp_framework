package web.beryllium.CI.cpd.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_128735_129672_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_128735_129672_CI_VerifySelectedProductIsEncodedSuccessfullyAlongWithTheConstituentsLinkedWithIt extends NoLoginWebTest {

    IntakeComponentModel intakeModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_128735_129672_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE);
                    add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();

                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_128735_129672_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToIntakeById(TestContext.getIntakeId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-128735"), @TmsLink("ELEM-129672")})
    @Test(groups = {"Beryllium", "ELEM-128735", "ELEM-129672", "Formal", "Sanity", "English", "V7"},
            description = "ELEM-128735 CI/CP | CPD Browser -> Verify Selected Product is encoded successfully along with the constituents linked with it\n" +
                    "ELEM-129672 CI/CP | CPD Browser -> Verify encoded product field values are matching with the values present in Snowflake DB")
    public void ELEM_128735_129672_CI() {
        add(new ELEM_128735_129672_Impl())
                .trigger();
    }

}
