package web.beryllium.CI.study.v_8_4;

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
import db.models.RefStudyHierarchyModel;
import db.objects.RefProductSnowflake;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituentsDetails_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_180313_CI_E2B_R2_OST_3_OpenLabelStudyProductSWithMatchedProductNameFormulationFromStudyBrowser extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_180313.getName()).build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentPart1;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_180313_CI_E2B_R2() {


        refStudyHierarchyModel = RefStudySnowflake.OXYGEN_MASK_ARM_WHO_PRO_002_PV_018_TEST.getStudy();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModel.getProductNameLocalized())
                .formulation(refStudyHierarchyModel.getFormulationLocalized())
                .clinicalName(refStudyHierarchyModel.getClinicalNameLocalized())
                .genericName(refStudyHierarchyModel.getGenericNameLocalized())
                .productName(refStudyHierarchyModel.getProductNameLocalized())
                .approvalName(refStudyHierarchyModel.getApprovalNameLocalized())
                .licenseProductType(refStudyHierarchyModel.getLicenseProductType())
                .licenseName(refStudyHierarchyModel.getLicenseName())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        constituent1 = RefProductSnowflake.WONDER_DRUG_PV_018_MASKLIC_0681_EU_DS6.getProduct();
        constituentPart1 = ProductComponentModel.builder()
                .productName(constituent1.getProductNameLocalized())
                .licenseCountryRegion(constituent1.getCountryRegionResultsLocalized())
                .approvalName(constituent1.getApprovalName())
                .licenseNumber(constituent1.getLicenseNumber())
                .licenseName(constituent1.getLicenseName())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-180313")})
    @Test(groups = {"Beryllium", "ELEM-180313", "Formal", "English", "V8.4"}, alwaysRun = true,
            description = "v8.4 | CI | Study Combination Product | E2B R2 | OST - 3 | Study match found | Open label study product/s with matched Product name & formulation from study browser -> Verify encoding of the study product")
    public void ELEM_180313_CI_E2B_R2_OST_3_OpenLabelStudyProductSWithMatchedProductNameFormulationFromStudyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart1)).trigger();

    }
}

