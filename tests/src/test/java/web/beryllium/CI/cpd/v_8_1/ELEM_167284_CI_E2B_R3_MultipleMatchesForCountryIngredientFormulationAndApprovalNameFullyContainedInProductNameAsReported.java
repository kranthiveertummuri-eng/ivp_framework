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
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_167284_CI_E2B_R3_MultipleMatchesForCountryIngredientFormulationAndApprovalNameFullyContainedInProductNameAsReported extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM__167284_latest")
            .build();

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167284_CI_E2B_R3_MultipleMatchesForCountryIngredientFormulationAndApprovalNameFullyContainedInProductNameAsReported() {
        refProductHierarchyModel = RefProductSnowflake.MMR_VACCINE_PV_010LIC_002V3.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE_US_30_MG)
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .genericName(refProductHierarchyModel.getGenericNameLocalized())
                .formulation(refProductHierarchyModel.getFormulationLocalized())
                .concentration("")
                .concentrationUnit("")
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .approvalName(refProductHierarchyModel.getApprovalName())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167284")})
    @Test(groups = {"Beryllium", "ELEM-167284", "Formal", "English", "V8.1"},
            description = "V8.1 | CI | CPD | E2B R3 | 2nd step -> Approval Name fully contained in the received medicinal product name + Country + Ingredient + Formulation -> Multiple matches are found -> Verify product is encoded with blank strength")
    public void ELEM_167284_CI_E2B_R3_MultipleMatchesForCountryIngredientFormulationAndApprovalNameFullyContainedInProductNameAsReported() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}