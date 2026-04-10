package web.beryllium.CI.cpd.v_7;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.picklists.ProductIdentifierSnowflake;
import data.enums.salesforce.SfAppName;
import db.objects.RefProductSnowflake;
import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_130525_CI_E2B_R3_SingleSubstanceCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductsGridDto productsGridDto;
    private ProductComponentModel productModel;
    private E2bDto e2bDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_130525_CI_E2B_R3() {
        e2bDto = E2bDto.builder()
                .e2bType(E2bType.R3)
                .xmlName("R3_ELEM_130525")
                .build();
        refProductHierarchyModel = RefProductSnowflake.MARVELLOUS_MARMITE_PV_008LIC_0325.getProduct();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(refProductHierarchyModel.getIngredientNameLocalized())
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .genericName(refProductHierarchyModel.getGenericNameLocalized())
                .formulation(refProductHierarchyModel.getFormulationLocalized())
                .countryWhereDrugWasObtained(refProductHierarchyModel.getCountryLocalized())
                .drugAuthorizationCountry(refProductHierarchyModel.getCountryLocalized())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .substances(List.of(refProductHierarchyModel.getIngredientNameLocalized()))
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getIngredientNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-130525")})
    @Test(groups = {"Beryllium", "ELEM-130525", "English", "Regression", "Formal", "Sanity", "V7"},
            description = "CI | CPD | E2B R3 | Single Substance + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM130525_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}
