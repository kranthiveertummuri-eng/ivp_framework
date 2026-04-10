package web.beryllium.CI.cpd.v_8;

import data.constans.UIStrings;
import data.dto.AdditionalProductCategoriesGridDto;
import data.dto.CPDSearchFieldsForDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_159604_PartA_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_159604_PartB_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.*;

public class ELEM_159604_CI_CPD_VerifyNonComapnyProductVariationLicenses extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private final String productNameAsReported = PLACEBO_DOMINGO;
    private ProductsGridDto productsGridDto;
    private RefProductHierarchyModel product;
    private AdditionalProductCategoriesGridDto additionalProductCategoriesGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159604_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        product = RefProductSnowflake.PLACEBO_DOMINGO_PV_013LIC_0345.getProduct();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(product.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .productTypes(List.of(UIStrings.COMPANY_PRODUCT,UIStrings.NON_COMPANY_PRODUCT))
                .name(product.getApprovalName())
                .country(UIStrings.EMPTY_STRING)
                .build();

        additionalProductCategoriesGridDto=AdditionalProductCategoriesGridDto.builder()
                .productName(product.getProductNameLocalized())
                .licenseProductType(UIStrings.DEVICE)
                .build();


    }


    @TmsLinks({@TmsLink("ELEM-159604")})
    @Test(groups = {"Beryllium", "ELEM-159604", "English", "Formal", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | CPD Browser | Verify if Non-Company Product is selected, then " +
            "all associated product variation licenses will also be displayed as Non company Product")
    public void ELEM_159604_CI_CPD_VerifyNonComapnyProductVariationLicenses_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_159604_PartA_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productNameAsReported)).trigger();
        add(new ELEM_159604_PartB_Impl(additionalProductCategoriesGridDto)).trigger();

    }
}
