package web.beryllium.CI.whodd.V_9;

import data.constans.UIStrings;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundWhoProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCompanyProductFlagForEncodedProductOnIntakeFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_172664_CI_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;
    private VwRefWhodrugMpDetailsModel product;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_172664_CI_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        product = WhoDrugSnowflake.ONE_DAY_2868576.getProduct();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(product.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productType(ProductTypeSnowflake.TREATMENT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-172664")})
    @Test(groups = {"Beryllium", "ELEM-172664", "Formal", "English", "V9"},
            description = "V9 | CI/CP | Manual encoding | WHODD | Verify Company Product flag value when treatment product is encoded")
    public void ELEM_172664_CI_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeFirstFoundWhoProductViaManualFlow_Impl(product.getProductName(), ProductTypeSnowflake.TREATMENT)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnIntakeFeature(intakeModel.getIntakeId(), productsGridDto.getProductNameAsReported(), UIStrings.EMPTY_STRING)).trigger();
    }
}