package web.beryllium.CI.cpd.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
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

public class ELEM_156175_CI_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching extends NoLoginWebTest {
    private final int recordsCountStep1 = 5;
    private IntakeComponentModel intakeModel;
    private ProductComponentModel productComponentModelStep1;
    private ProductComponentModel productComponentModelStep2;
    private ProductComponentModel productComponentModelStep3;
    private ProductComponentModel productComponentModelStep4;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156175_CI_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        productComponentModelStep1 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .build();
        productComponentModelStep2 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .concentration("600")
                .build();
        productComponentModelStep3 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .concentrationUnit(StrengthUnitSnowflake.IU.getLabelLocalized())
                .build();
        productComponentModelStep4 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .formulation(FormulationSnowflake.SUBLINGUAL_SPRAY_PFT.getLabelLocalized())
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-156175")})
    @Test(groups = {"Beryllium", "ELEM-156175", "English", "Formal", "Regression", "V8"},
            alwaysRun = true, description = "V8 | CI | CPD Browser after clicking on CPD icon | Verify Formulation, Concentration, Concentration Unit are considered by system when searching")
    public void ELEM_156175_CI_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep1)).trigger();
        add(new VerifyProductCountInCpdBrowserFeature(recordsCountStep1)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep2)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep3)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep4)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();

    }
}
