package web.beryllium.CI.cpd.v_8;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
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

public class ELEM_148380_CI_E2B_R3_SubstanceNameEqualsAlternateSynonymName extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3-ELEM-148380")
            .build();

    private final String medicinalAlternateSynonymUsedForEncoding = "ASCORBÍNSÝRA";
    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_148380_CI_E2B_R3() {
        refProductHierarchyModel = RefProductSnowflake.A_CEE_WHO_PP_2179325LIC_WHO_MP_21780355.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(medicinalAlternateSynonymUsedForEncoding)
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .countryWhereDrugWasObtained(refProductHierarchyModel.getCountryLocalized())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .licenseCodeType(refProductHierarchyModel.getLicenseCodeTypeLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(medicinalAlternateSynonymUsedForEncoding)
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-148380")})
    @Test(groups = {"Beryllium", "ELEM-148380", "Formal", "Regression", "English", "V8"},
            description = "CI | CPD Auto Encoding | E2B R3 | Verify if product gets encoded with details when Substance Name = Alternate Synonym name")
    public void ELEM148380_CI_E2B_R3() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}