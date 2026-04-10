package web.beryllium.CP.whodd.v_9;

import data.constans.UIStrings;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaSave_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCompanyProductFlagForEncodedProductOnCaseFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_172601_CP_SaveEncoding_VerifyCompanyProductFlagIfConcomitantProductIsNotEncoded extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private CaseComponentModel caseModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_172601_CP_SaveEncoding_VerifyCompanyProductFlagIfConcomitantProductIsNotEncoded() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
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
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaSave_Impl(productsGridDto.getProductNameAsReported(), ProductTypeSnowflake.CONCOMITANT)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnCaseFeature(caseModel.getCaseId(), productsGridDto.getProductNameAsReported(), UIStrings.EMPTY_STRING)).trigger();
    }
}