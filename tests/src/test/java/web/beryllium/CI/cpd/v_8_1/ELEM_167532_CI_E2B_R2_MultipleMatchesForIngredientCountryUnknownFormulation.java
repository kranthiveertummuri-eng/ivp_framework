package web.beryllium.CI.cpd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_167532_CI_E2B_R2_MultipleMatchesForIngredientCountryUnknownFormulation extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-167532")
            .build();

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167532_CI_E2B_R2_MultipleMatchesForIngredientCountryUnknownFormulation() {
        refProductHierarchyModel = RefProductSnowflake.ASTHMA_INHALER_PV_012LIC_002D1.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.QQ)
                .genericName(refProductHierarchyModel.getGenericNameLocalized())
                .formulation(refProductHierarchyModel.getFormulationLocalized())
                .concentration(refProductHierarchyModel.getStrength())
                .concentrationUnit(refProductHierarchyModel.getStrengthUnitLocalized())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .approvalName(refProductHierarchyModel.getApprovalName())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .substances(List.of(refProductHierarchyModel.getIngredientNameLocalized()))
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167532")})
    @Test(groups = {"Beryllium", "ELEM-167532", "Formal", "Regression", "English", "V8.1"},
            description = "V8.1 | CI | CPD | E2B R2 | 8th step -> Medicinal Product name + Country + Ingredient + Formulation -> No match is found for the formulation but Unknown(nos) exist in config -> Verify product encoding")
    public void ELEM_167532_CI_E2B_R2_MultipleMatchesForIngredientCountryUnknownFormulation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}