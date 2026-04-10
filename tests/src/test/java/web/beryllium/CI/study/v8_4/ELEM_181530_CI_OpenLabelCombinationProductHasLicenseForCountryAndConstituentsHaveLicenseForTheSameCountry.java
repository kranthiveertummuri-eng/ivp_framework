package web.beryllium.CI.study.v8_4;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.models.RefStudyHierarchyModel;
import db.objects.RefProductSnowflake;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituentsDetails_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituents_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.study.EncodeInactiveStudyManualFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_181530_CI_OpenLabelCombinationProductHasLicenseForCountryAndConstituentsHaveLicenseForTheSameCountry extends NoLoginWebTest {

    private RefStudyHierarchyModel studyHierarchyModel;
    private RefProductHierarchyModel productHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private RefProductHierarchyModel constituent2;
    private RefProductHierarchyModel constituent3;
    private IntakeComponentModel intakeModel;
    private ProductsGridDto productsGridDto;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentModel1;
    private ProductComponentModel constituentModel2;
    private ProductComponentModel constituentModel3;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_181530_CI_OpenLabelCombinationProductHasLicenseForCountryAndConstituentsHaveLicenseForTheSameCountry() {

        studyHierarchyModel = RefStudySnowflake.WHO_PRO_001_ARM_WHO_PRO_001_PV_099_COVID2.getStudy();
        productHierarchyModel = RefProductSnowflake.WONDER_VACC_PV_099_COVID2LIC_0682_US_COSM10.getProduct();


        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();


        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productHierarchyModel.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(productHierarchyModel.getClinicalNameLocalized())
                .licenseCountryRegion(productHierarchyModel.getCountryLocalized())
                .licenseProductType(productHierarchyModel.getLicenseProductTypeLocalized())
                .build();


        constituent1 = RefProductSnowflake.PREFILLED_SYRINGE_PV_019LIC_SYRINGE16.getProduct();
        constituentModel1 = ProductComponentModel.builder()
                .productName(constituent1.getProductNameLocalized())
                .licenseCountryRegion(constituent1.getCountryRegionResultsLocalized())
                .licenseNumber(constituent1.getLicenseNumber())
                .licenseName(constituent1.getLicenseName())
                .build();

        constituent2 = RefProductSnowflake.ALCOHOL_PAD_PV_025LIC_PAD6.getProduct();
        constituentModel2 = ProductComponentModel.builder()
                .productName(constituent2.getProductNameLocalized())
                .licenseCountryRegion(constituent2.getCountryRegionResultsLocalized())
                .licenseNumber(constituent2.getLicenseNumber())
                .licenseName(constituent2.getLicenseName())
                .build();

        constituent3 = RefProductSnowflake.CREAM_PV_032LIC_CREAM8.getProduct();
        constituentModel3 = ProductComponentModel.builder()
                .productName(constituent3.getProductNameLocalized())
                .licenseCountryRegion(constituent3.getCountryRegionResultsLocalized())
                .licenseNumber(constituent3.getLicenseNumber())
                .licenseName(constituent3.getLicenseName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-181530")})
    @Test(groups = {"Beryllium", "ELEM-181530", "Formal", "English", "V8.4"},
            alwaysRun = true, description = "v8.4 | CI | Study Combination Product | Manual Flow | Open Label | Сombination Product has a license for a country and constituents have a license for the same country")
    public void ELEM_181530_CI_OpenLabelCombinationProductHasLicenseForCountryAndConstituentsHaveLicenseForTheSameCountry() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeInactiveStudyManualFeature(studyHierarchyModel.getProtocolNum(), studyHierarchyModel.getStudyArmNameLocalized(), studyHierarchyModel.getProductNameLocalized())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new VerifyLinkedConstituents_Impl(productsGridDto, productHierarchyModel.getConstituentsPartNamesLocalized())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentModel1)).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentModel2)).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentModel3)).trigger();

    }
}
