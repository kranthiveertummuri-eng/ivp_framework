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
import web.salesforce.NoLoginWebTest;

public class ELEM_167471_CI_E2B_R3_CountryWhereTheDrugWasObtainedIsProvidedSingleMatchIsFoundForCountryApprovalNameFirstWordPartialMatch extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3-ELEM-167471-1")
            .build();

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167471_CI_E2B_R3_CountryWhereTheDrugWasObtainedIsProvidedSingleMatchIsFoundForCountryApprovalNameFirstWordPartialMatch() {
        refProductHierarchyModel = RefProductSnowflake.COMIRNATY_PV_011_COVID2LIC_003_COVID2_US3.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.COVID19_12_mg)
                .countryWhereDrugWasObtained(refProductHierarchyModel.getCountryLocalized())
                .drugAuthorizationCountry(refProductHierarchyModel.getCountryLocalized())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .licenseCodeType(refProductHierarchyModel.getLicenseCodeTypeLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167471")})
    @Test(groups = {"Beryllium", "ELEM-167471", "Formal",  "English", "V8.1"},
            description = "v8.1 | CPD | E2B R3 | 6th step > Country Where the Drug Was Obtained is provided, Single match is found for country + Approval Name(First Word - Partial Match) in the first step of the recursive search > Verify Product Encoding")
    public void ELEM_167471_CI_E2B_R3_CountryWhereTheDrugWasObtainedIsProvidedSingleMatchIsFoundForCountryApprovalNameFirstWordPartialMatch() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}