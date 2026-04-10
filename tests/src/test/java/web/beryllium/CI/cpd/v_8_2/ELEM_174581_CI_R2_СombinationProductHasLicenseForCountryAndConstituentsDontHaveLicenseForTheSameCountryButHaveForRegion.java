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
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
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

public class ELEM_174581_CI_R2_СombinationProductHasLicenseForCountryAndConstituentsDontHaveLicenseForTheSameCountryButHaveForRegion extends NoLoginWebTest {
    private RefProductHierarchyModel refProductHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentPart1;
    private ProductsGridDto productsGridDto;

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R3_ELEM_174581.getName())
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174581_CI() {

        refProductHierarchyModel = RefProductSnowflake.WONDER_DRUG_PV_018_TESTLIC_0681_DE_BE10.getProduct();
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

        constituent1 = RefProductSnowflake.OXYGEN_MASK_PV_018_MASKLIC_0681_WW_DS6.getProduct();
        constituentPart1 = ProductComponentModel.builder()
                .productName(constituent1.getProductNameLocalized())
                .licenseCountryRegion(constituent1.getCountryRegionResultsLocalized())
                .approvalName(constituent1.getApprovalName())
                .licenseNumber(constituent1.getLicenseNumber())
                .licenseName(constituent1.getLicenseName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174581")})
    @Test(groups = {"Beryllium", "ELEM-174581", "Formal",  "English", "V8.2"},
            description = "v8.2 | E2B R2 CPD Encoding | Сombination Product has a license for a country and constituents don't have a license for the same country, but have for a region to which country belongs")
    public void ELEM_174581_CI_R2_СombinationProductHasLicenseForCountryAndConstituentsDontHaveLicenseForTheSameCountryButHaveForRegion() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart1)).trigger();

    }

}