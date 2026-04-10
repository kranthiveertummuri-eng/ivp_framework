package web.beryllium.CI.whodd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.UiStringUtils;
import web.salesforce.NoLoginWebTest;

public class ELEM_166776_CI_E2B_R2_MultipleMatchesForSynonymOfSubstanceAndDrugAuthCountry extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-166776")
            .build();

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166776_CI_E2B_R2_MultipleMatchesForSynonymOfSubstanceAndDrugAuthCountry() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.CANESTEN_1470915.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.PRODUCT.toUpperCase())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .licenseCountryRegion(UiStringUtils.convertWhoCountryIntoCommonFormat(vwRefWhodrugMpDetailsModel.getCountyName()))
                .marketAuthorizationHolder(vwRefWhodrugMpDetailsModel.getMah())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166776")})
    @Test(groups = {"Beryllium", "ELEM-166776", "Formal", "Regression", "English", "V8.1"},
            description = "V8.1 | WHODD | E2B R2 | 9th step > Synonym of Substance Name + Country of Authorization | Multiple matches are found, match with Formulation = Unspecified and MAH = Not specified exist -> Verify product encoding")
    public void ELEM_166776_CI_E2B_R2_MultipleMatchesForSynonymOfSubstanceAndDrugAuthCountry() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}