package web.beryllium.CI.cpd.v_8_2;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituentsDetails_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_174582_CI_R3_СombinationProductHasLicenseForCountryAndConstituentsDontHaveLicenseForTheSameCountryOrRegion extends NoLoginWebTest {
    private RefProductHierarchyModel refProductHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private RefProductHierarchyModel constituent2;
    private RefProductHierarchyModel constituent3;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentPart1;
    private ProductComponentModel constituentPart2;
    private ProductComponentModel constituentPart3;
    private ProductsGridDto productsGridDto;

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_174582.getName())
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174582_CI() {

        refProductHierarchyModel = RefProductSnowflake.WONDER_VACC_PV_099_COVID2LIC_0682_JP10.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .constituents(refProductHierarchyModel.getConstituentsPartNamesLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        constituent1 = RefProductSnowflake.ALCOHOL_PAD_PV_025LIC_PAD6.getProduct();
        constituent2 = RefProductSnowflake.PREFILLED_SYRINGE_PV_019LIC_SYRINGE16.getProduct();
        constituent3 = RefProductSnowflake.CREAM_PV_032LIC_CREAM8.getProduct();
        constituentPart1 = ProductComponentModel.builder()
                .productName(constituent1.getProductNameLocalized())
                .licenseCountryRegion(constituent1.getCountryRegionResultsLocalized())
                .approvalName(constituent1.getApprovalName())
                .licenseNumber(constituent1.getLicenseNumber())
                .licenseName(constituent1.getLicenseName())
                .build();

        constituentPart2 = ProductComponentModel.builder()
                .productName(constituent2.getProductNameLocalized())
                .licenseCountryRegion(constituent2.getCountryRegionResultsLocalized())
                .approvalName(constituent2.getApprovalName())
                .licenseNumber(constituent2.getLicenseNumber())
                .licenseName(constituent2.getLicenseName())
                .build();

        constituentPart3 = ProductComponentModel.builder()
                .productName(constituent3.getProductNameLocalized())
                .licenseCountryRegion(constituent3.getCountryRegionResultsLocalized())
                .approvalName(constituent3.getApprovalName())
                .licenseNumber(constituent3.getLicenseNumber())
                .licenseName(constituent3.getLicenseName())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-174582")})
    @Test(groups = {"Beryllium", "ELEM-174582", "Formal",  "English", "V8.2"},
            description = "v8.2 | E2B R3 CPD Encoding | Сombination Product has a license for a country and constituents don't have a license for the same country or region to which country belongs")
    public void ELEM_174582_CI_R3_СombinationProductHasLicenseForCountryAndConstituentsDontHaveLicenseForTheSameCountryOrRegion() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart1)).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart2)).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart3)).trigger();

    }

}