package web.beryllium.CI.cpd.v_8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductCountInCpdBrowserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_156173_CI_CPD_VerifyResultsGridIsDisplayedIfMatchesExist extends NoLoginWebTest {
    private final int recordsCount = 2;
    private IntakeComponentModel intakeModel;
    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156173_CI_CPD_VerifyResultsGridIsDisplayedIfMatchesExist() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .concentration("75")
                .concentrationUnit(StrengthUnitSnowflake.MG.getLabelLocalized())
                .formulation(FormulationSnowflake.TABLET.getLabelLocalized())
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-156173")})
    @Test(groups = {"Beryllium", "ELEM-156173", "English", "Formal", "Regression", "V8"},
            alwaysRun = true, description = "V8 | CI | CPD Browser after clicking on CPD icon | Verify results grid is displayed if matches exist")
    public void ELEM_156173_CI_CPD_VerifyResultsGridIsDisplayedIfMatchesExist() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModel)).trigger();
        add(new VerifyProductCountInCpdBrowserFeature(recordsCount)).trigger();

    }
}
