package web.beryllium.CI.whodd.v_8_1;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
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
import utils.UiStringUtils;
import web.salesforce.NoLoginWebTest;

public class ELEM_166773_CI_E2B_R3_ProductNameSubstanceNameEventOccurCountryFormulationMAHSingleMatchIsFound extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-166773 (1)-1")
            .build();

     private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166773_CI_E2B_R3() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ACOVAX_1007522.getProduct();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .countryWhereDrugWasObtained(vwRefWhodrugMpDetailsModel.getCountyName())
                .formulation(vwRefWhodrugMpDetailsModel.getFormulation())
                .concentration(UIStrings.EMPTY_STRING)
                .substances(UiStringUtils.convertDelimitedStringIntoList(vwRefWhodrugMpDetailsModel.getIngredients(), ","))
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.CONCOMITANT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166773")})
    @Test(groups = {"Beryllium", "ELEM-166773", "Formal",  "English", "V8.1"},
            description = "V8.1 | CI | WHODD | E2B R3 | 2nd step -> Product Name + Substance Name + Event Occur Country + Formulation + MAH = Single match is found-> Verify the product encoding")
    public void ELEM_166773_CI_E2B_R3_ProductNameSubstanceNameEventOccurCountryFormulationMAHSingleMatchIsFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();

    }

}