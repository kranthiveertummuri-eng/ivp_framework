package web.beryllium.CI.study.v_8;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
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
public class ELEM_158938_CI_E2B_R2_BlindedStudyVerifyRelatedCountries extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.E2B_ELEM_158938_R2.getName())
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158938_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009.getStudy();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .drugAuthorizationCountry(CountrySnowflake.AM.getLabelLocalized())
                .countryWhereDrugWasObtained(CountrySnowflake.AM.getLabelLocalized())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158938")})
    @Test(groups = {"Beryllium", "ELEM-158938", "Regression", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI | Study Browser | E2B R2 | Blinded Study Product is encoded +" +
            " \"Obtain Drug Country\", \"Primary Reporter's Country\" are NOT present in XML + \"Event Occur Country\"," +
            " \"Drug Authorization Country\" is present -> Verify product-related countries")
    public void ELEM_158938_CI_E2B_R2_BlindedStudyVerifyRelatedCountries() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}

