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

public class ELEM_144981_CI_E2B_R2_MedicinalProductNameEqualsAlternateSynonymName extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("CPD_Alt_name")
            .build();

    private final String medicinalAlternateSynonymUsedForEncoding = "ASCORBÍNSÝRA";
    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_144981_CI_E2B_R2() {
        refProductHierarchyModel = RefProductSnowflake.A_CEE_WHO_PP_2179322LIC_WHO_MP_21780325.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(medicinalAlternateSynonymUsedForEncoding)
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .countryWhereDrugWasObtained(refProductHierarchyModel.getCountryLocalized())
                .drugAuthorizationCountry(refProductHierarchyModel.getCountryLocalized())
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

    @TmsLinks({@TmsLink("ELEM-144981")})
    @Test(enabled = false, groups = {"Beryllium", "ELEM-144981"},
            description = "CI | CPD Auto Encoding | E2B R2 | Verify if product gets encoded with details when Medicinal Product Name = Alternate Synonym name")
    public void ELEM144981_CI_E2B_R2() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}