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

public class ELEM_166821_CI_E2B_R2_MultipleMatchesForProductNameEventOccurCountryFormulationMah extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-166821")
            .build();

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166821_CI_E2B_R2_MultipleMatchesForProductNameEventOccurCountryFormulationMah() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.PARACETAMOL_2933351.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .countryWhereDrugWasObtained(UiStringUtils.convertWhoCountryIntoCommonFormat(vwRefWhodrugMpDetailsModel.getCountyName()))
                .formulation(FormulationSnowflake.getByCode(vwRefWhodrugMpDetailsModel.getIvpFormulationId()).getLabelLocalized())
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

    @TmsLinks({@TmsLink("ELEM-166821")})
    @Test(groups = {"Beryllium", "ELEM-166821", "Formal", "English", "V8.1"},
            description = "V8.1.1 | CI | WHODD | E2B R2 | 5th step -> Medicinal Product Name + Event Occur country + Formulation + MAH -> More than one match is found -> Verify the product encoding")
    public void ELEM_166821_CI_E2B_R2_MultipleMatchesForProductNameEventOccurCountryFormulationMah() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}