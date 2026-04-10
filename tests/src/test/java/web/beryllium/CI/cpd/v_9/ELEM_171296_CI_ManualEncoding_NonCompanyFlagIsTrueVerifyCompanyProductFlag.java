package web.beryllium.CI.cpd.v_9;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCompanyProductFlagForEncodedProductOnIntakeFeature;
import domain.web.featuresimpl.caseintake.product.VerifyNonCompanyProductFlagForRefProductHierarchyFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_171296_CI_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;
    private RefProductHierarchyModel product;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171296_CI_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag() {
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
                .country(UIStrings.EMPTY_STRING)
                .productTypes(List.of(UIStrings.NON_COMPANY_PRODUCT))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171296")})
    @Test(groups = {"Beryllium", "ELEM-171296", "Formal", "English", "V9"},
            description = "V9 | CI/CP | Manual Encoding | CPD | Verify Company Product flag value when suspect product is encoded with Non Company flag value = ‘True’")
    public void ELEM_171296_CI_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeCPDProductViaManualFlow_Impl(productsGridDto.getProductNameAsReported(), cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyNonCompanyProductFlagForRefProductHierarchyFeature(product, true)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnIntakeFeature(intakeModel.getIntakeId(), productsGridDto.getProductNameAsReported(), YesNoUnknownNotApplicable.NO.getName())).trigger();
    }
}