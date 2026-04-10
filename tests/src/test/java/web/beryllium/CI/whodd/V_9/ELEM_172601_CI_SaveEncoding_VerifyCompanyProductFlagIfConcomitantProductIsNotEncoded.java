package web.beryllium.CI.whodd.V_9;

import data.constans.UIStrings;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaSave_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCompanyProductFlagForEncodedProductOnIntakeFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_172601_CI_SaveEncoding_VerifyCompanyProductFlagIfConcomitantProductIsNotEncoded extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_172601_CP_SaveEncoding_VerifyCompanyProductFlagIfConcomitantProductIsNotEncoded() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.PRODUCT)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productType(ProductTypeSnowflake.CONCOMITANT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-172601")})
    @Test(groups = {"Beryllium", "ELEM-172601", "Formal", "English", "V9"},
            description = "V9 | CI/CP | Autoencoding via Save | WHODD | Verify Company Product flag value when concomitant product encoding is failed")
    public void ELEM_172601_CP_SaveEncoding_VerifyCompanyProductFlagIfConcomitantProductIsNotEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaSave_Impl(productsGridDto.getProductNameAsReported(), ProductTypeSnowflake.CONCOMITANT)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnIntakeFeature(intakeModel.getIntakeId(), productsGridDto.getProductNameAsReported(), UIStrings.EMPTY_STRING)).trigger();
    }
}