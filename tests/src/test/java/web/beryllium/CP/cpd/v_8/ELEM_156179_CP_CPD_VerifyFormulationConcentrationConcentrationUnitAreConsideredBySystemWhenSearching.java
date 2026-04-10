package web.beryllium.CP.cpd.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
import domain.web.featuresimpl.caseintake.product.PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductCountInCpdBrowserFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_156179_CP_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching extends NoLoginWebTest {
    private final int recordsCountStep1 = 5;
    private CaseComponentModel caseModel;
    private ProductComponentModel productComponentModelStep1;
    private ProductComponentModel productComponentModelStep2;
    private ProductComponentModel productComponentModelStep3;
    private ProductComponentModel productComponentModelStep4;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156179_CP_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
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


    @TmsLinks({@TmsLink("ELEM-156179")})
    @Test(groups = {"Beryllium", "ELEM-156179", "English", "Formal", "Regression", "V8"},
            alwaysRun = true, description = "V8 | CP | CPD Browser after clicking on CPD icon | Verify Formulation, Concentration, Concentration Unit are considered by system when searching")
    public void ELEM_156179_CP_CPD_VerifyFormulationConcentrationConcentrationUnitAreConsideredBySystemWhenSearching() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep1)).trigger();
        add(new VerifyProductCountInCpdBrowserFeature(recordsCountStep1)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep2)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep3)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(productComponentModelStep4)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();

    }
}
