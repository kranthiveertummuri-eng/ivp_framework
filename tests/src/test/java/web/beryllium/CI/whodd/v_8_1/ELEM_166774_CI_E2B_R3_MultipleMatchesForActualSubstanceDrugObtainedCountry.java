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
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.UiStringUtils;
import web.salesforce.NoLoginWebTest;

public class ELEM_166774_CI_E2B_R3_MultipleMatchesForActualSubstanceDrugObtainedCountry extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-166774")
            .build();

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166774_CI_E2B_R3_MultipleMatchesForActualSubstanceDrugObtainedCountry() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.REVLIMID_2250860.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.PACEMOLLOMECAP)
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

    @TmsLinks({@TmsLink("ELEM-166774")})
    @Test(groups = {"Beryllium", "ELEM-166774", "Formal", "Regression", "English", "V8.1"},
            description = "V8.1 | WHODD | E2B R3 | 9th step > Actual Substance Name + Country Where the Drug Was Obtained | Multiple matches are found, match with Formulation = Unspecified and MAH = Not specified exist -> Verify product encoding")
    public void ELEM_166774_CI_E2B_R3_MultipleMatchesForActualSubstanceDrugObtainedCountry() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}