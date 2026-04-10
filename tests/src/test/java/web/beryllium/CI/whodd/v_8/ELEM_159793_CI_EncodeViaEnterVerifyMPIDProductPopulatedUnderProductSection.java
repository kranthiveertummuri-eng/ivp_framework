package web.beryllium.CI.whodd.v_8;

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
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeWHODDProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Log
public class ELEM_159793_CI_EncodeViaEnterVerifyMPIDProductPopulatedUnderProductSection extends NoLoginWebTest {
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159793_CI() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId()).build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159793")})
    @Test(groups = {"Beryllium", "ELEM-159793", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | WHODD | Autoencoding via Enter/Save | Verify user is able to see field labeled 'MPID' under Product Section with value populated against it")
    public void ELEM_159793_CI_EncodeViaEnterVerifyMPIDProductPopulatedUnderProductSection() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeWHODDProductViaEnter_Impl(vwRefWhodrugMpDetailsModel.getProductName())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}

