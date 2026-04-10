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
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.caseintake.study.EncodeInactiveStudyManualFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_181542_CI_OpenLabelCombinationProductHasLicenseForRegionAndConstituentsHaveLicenseForTheSameRegion extends NoLoginWebTest {

    private RefStudyHierarchyModel studyHierarchyModel;
    private RefProductHierarchyModel productHierarchyModel;
    private RefProductHierarchyModel constituent;
    private IntakeComponentModel intakeModel;
    private ProductsGridDto productsGridDto;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_181542_CI_OpenLabelCombinationProductHasLicenseForRegionAndConstituentsHaveLicenseForTheSameRegion() {

        studyHierarchyModel = RefStudySnowflake.WHO_PRO_001_ARM_WHO_PRO_001_PV_018_TEST.getStudy();
        productHierarchyModel = RefProductSnowflake.WONDER_DRUG_PV_018_TESTLIC_0681_EU_BE10.getProduct();


        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.IT.getLabelLocalized())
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
                .licenseCountryRegion(productHierarchyModel.getRegionLocalized())
                .licenseProductType(productHierarchyModel.getLicenseProductTypeLocalized())
                .build();


        constituent = RefProductSnowflake.WONDER_DRUG_PV_018_MASKLIC_0681_EU_DS6.getProduct();
        constituentModel = ProductComponentModel.builder()
                .productName(constituent.getProductNameLocalized())
                .licenseCountryRegion(constituent.getCountryRegionResultsLocalized())
                .licenseNumber(constituent.getLicenseNumber())
                .licenseName(constituent.getLicenseName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-181542")})
    @Test(groups = {"Beryllium", "ELEM-181542", "Formal", "English", "V8.4"},
            alwaysRun = true, description = "v8.4 | CI | Study Combination Product | Manual Flow | Open Label | Сombination Product has a license for a region and constituents have a license for the same region")
    public void ELEM_181542_CI_OpenLabelCombinationProductHasLicenseForRegionAndConstituentsHaveLicenseForTheSameRegion() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeInactiveStudyManualFeature(studyHierarchyModel.getProtocolNum(), studyHierarchyModel.getStudyArmNameLocalized(), studyHierarchyModel.getProductNameLocalized())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new VerifyLinkedConstituents_Impl(productsGridDto, productHierarchyModel.getConstituentsPartNamesLocalized())).trigger();
        add(new VerifyLinkedConstituentsDetails_Impl(constituentModel)).trigger();

    }
}
