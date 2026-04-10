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

public class ELEM_167484_CI_E2B_R2_SingleMatchForPartialMatchOnMoreThanFirstStep extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2-ELEM-167484")
            .build();

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167484_CI_E2B_R2_SingleMatchForPartialMatchOnMoreThanFirstStep() {
        refProductHierarchyModel = RefProductSnowflake.ASTHMA_INHALER_PV_012LIC_003D6.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DEVICE_16_MG)
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .licenseCodeType(refProductHierarchyModel.getLicenseCodeTypeLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167484")})
    @Test(groups = {"Beryllium", "ELEM-167484", "Formal", "Regression", "English", "V8.1"},
            description = "v8.1 | CPD | E2B R2 | 7th step > Country of Primary Reporter is provided, Single match is found for region to which country belongs + Approval Name(First Word - Partial Match) on more than the first step of the recursive search > Verify Product Encoding")
    public void ELEM_167484_CI_E2B_R2_SingleMatchForPartialMatchOnMoreThanFirstStep() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}