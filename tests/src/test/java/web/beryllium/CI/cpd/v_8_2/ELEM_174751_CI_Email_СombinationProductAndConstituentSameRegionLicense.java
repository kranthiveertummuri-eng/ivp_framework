package web.beryllium.CI.cpd.v_8_2;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituentsDetails_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

public class ELEM_174751_CI_Email_СombinationProductAndConstituentSameRegionLicense extends NoLoginWebTest {
    private EmailDto emailDto;

    private RefProductHierarchyModel refProductHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentPart1;
    private ProductsGridDto productsGridDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174751_CI_Email_СombinationProductAndConstituentSameRegionLicense() {
        emailDto = EmailDto.builder().attachmentFileName(StorageFileName.CIOMS_ELEM_174751.getName()).build();

        refProductHierarchyModel = RefProductSnowflake.WONDER_DRUG_PV_018_TESTLIC_0681_EU_BE10.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .constituents(refProductHierarchyModel.getConstituentsPartNamesLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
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

    @TmsLinks({@TmsLink("ELEM-174751")})
    @Test(groups = {"Beryllium", "ELEM-174751", "Formal",  "English", "V8.2"},
            description = "v8.2 | CIOMS CPD Encoding | Сombination Product has a license for a region and constituents have a license for the same region")
    public void ELEM_174751_CI_Email_СombinationProductAndConstituentSameRegionLicense_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(),true,true)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentPart1)).trigger();

    }

}