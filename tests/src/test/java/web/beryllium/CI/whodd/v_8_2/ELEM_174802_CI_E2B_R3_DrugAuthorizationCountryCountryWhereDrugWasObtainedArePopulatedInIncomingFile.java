package web.beryllium.CI.whodd.v_8_2;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.ProductIdentifierSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_174802_CI_E2B_R3_DrugAuthorizationCountryCountryWhereDrugWasObtainedArePopulatedInIncomingFile extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_174802.getName())
            .build();
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174802_CI_E2B_R3() {
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.ASPIRIN_DIREKT)
                .countryWhereDrugWasObtained(CountrySnowflake.AM.getLabelLocalized())
                .drugAuthorizationCountry(CountrySnowflake.PL.getLabelLocalized())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174802")})
    @Test(groups = {"Beryllium", "ELEM-174802", "Formal", "English", "V8.2"},
            alwaysRun = true, description = "v8.2 | CI | WHODD | E2B R3 | Product is encoded with 'Unspecified' country | 'Drug authorization country' , 'Country where drug was obtained' are populated in incoming file -> Verify 'Drug authorization country' and 'Country where drug was obtained'")
    public void ELEM_174802_CI_E2B_R3_DrugAuthorizationCountryCountryWhereDrugWasObtainedArePopulatedInIncomingFile() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}

