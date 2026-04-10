package web.beryllium.CI.cpd.v_7_2;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import db.objects.RefProductSnowflake;
import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_147080_E2B_R2_VerifyDifferentCountryConditionsWithDifferentFormulationStrengthMedicinalNameSubstance extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    private ProductComponentModel productComponentModel1;
    private ProductComponentModel productComponentModel2;
    private ProductComponentModel productComponentModel3;
    private ProductComponentModel productComponentModel4;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_147080_E2B_R2() {
        RefProductHierarchyModel product1 = RefProductSnowflake.VAXZEVRIA_PV_011_COVID1LIC_003_COVID1_FR7.getProduct();
        productComponentModel1 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.VAXZEVRIA)
                .formulation(product1.getFormulationLocalized())
                .concentration(product1.getStrength())
                .licenseName(product1.getLicenseName())
                .licenseNumber(product1.getLicenseNumber())
                .concentrationUnit(product1.getStrengthUnitLocalized())
                .countryWhereDrugWasObtained(product1.getCountryLocalized())
                .drugAuthorizationCountry(product1.getCountryLocalized())
                .build();
        RefProductHierarchyModel product2 = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0645.getProduct();
        productComponentModel2 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.IVP_GENERIC_1)
                .formulation(product2.getFormulationLocalized())
                .concentration(product2.getStrength())
                .licenseName(product2.getLicenseName())
                .licenseNumber(product2.getLicenseNumber())
                .concentrationUnit(product2.getStrengthUnitLocalized())
                .countryWhereDrugWasObtained(product2.getCountryLocalized())
                .drugAuthorizationCountry(product2.getCountryLocalized())
                .substances(List.of(product2.getIngredientNameLocalized().split("; ")))
                .build();
        RefProductHierarchyModel product3 = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0515.getProduct();
        productComponentModel3 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_IT_WITH_DASH)
                .formulation(product3.getFormulationLocalized())
                .concentration(product3.getStrength())
                .licenseName(product3.getLicenseName())
                .licenseNumber(product3.getLicenseNumber())
                .concentrationUnit(product3.getStrengthUnitLocalized())
                .countryWhereDrugWasObtained(product3.getCountryLocalized())
                .drugAuthorizationCountry(product3.getCountryLocalized())
                .substances(List.of(product3.getIngredientNameLocalized().split("; ")))
                .build();
        RefProductHierarchyModel product4 = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D_FR6.getProduct();
        productComponentModel4 = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.FLOSSING_SYRUP)
                .licenseName(product4.getLicenseName())
                .licenseNumber(product4.getLicenseNumber())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-147080")})
    @Test(groups = {"Beryllium", "ELEM-147080", "UAT", "English", "V7.2"},
            description = "UAT | E2B | Verify different Country Where the Drug Was Obtained, Country of Authorization, Country of Primary Reporter, Event Occur Country conditions with different formulation , Strength , Medicinal Name, Substance")
    public void ELEM147080_CI_E2B_R2() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productComponentModel1))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productComponentModel2))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productComponentModel3))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(productComponentModel4))).trigger();
    }
}
