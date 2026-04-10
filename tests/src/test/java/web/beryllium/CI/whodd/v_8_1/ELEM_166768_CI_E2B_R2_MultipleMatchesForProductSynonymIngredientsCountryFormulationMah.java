package web.beryllium.CI.whodd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.FormulationSnowflake;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.StrengthUnitSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.UiStringUtils;
import web.salesforce.NoLoginWebTest;

public class ELEM_166768_CI_E2B_R2_MultipleMatchesForProductSynonymIngredientsCountryFormulationMah extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-166768_latest")
            .build();

    private ProductsGridDto productsGridDto;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166768_CI_E2B_R2() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.PARACETAMOL_2933351.getProduct();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .countryWhereDrugWasObtained(vwRefWhodrugMpDetailsModel.getCountyName())
                .formulation(FormulationSnowflake.getByCode(vwRefWhodrugMpDetailsModel.getIvpFormulationId()).getLabelLocalized())
                .concentration(vwRefWhodrugMpDetailsModel.getIvpStrength())
                .concentrationUnit(StrengthUnitSnowflake.getByValueKey(vwRefWhodrugMpDetailsModel.getIvpStrengthUnit()).getLabelLocalized())
                .licenseCountryRegion(vwRefWhodrugMpDetailsModel.getCountyName())
                .marketAuthorizationHolder(vwRefWhodrugMpDetailsModel.getMah())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .substances(UiStringUtils.convertDelimitedStringIntoList(vwRefWhodrugMpDetailsModel.getIngredients(), ","))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166768")})
    @Test(groups = {"Beryllium", "ELEM-166768", "Formal", "English", "V8.1"},
            description = "V8.1 | CI | WHODD | E2B R2 | 2nd step -> Product Name + Synonym Substance Name + Country of Primary Reporter + Formulation + MAH = multiple matches are found-> Verify the product encoding")
    public void ELEM_166768_CI_E2B_R2_MultipleMatchesForProductSynonymIngredientsCountryFormulationMah() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();

    }
}