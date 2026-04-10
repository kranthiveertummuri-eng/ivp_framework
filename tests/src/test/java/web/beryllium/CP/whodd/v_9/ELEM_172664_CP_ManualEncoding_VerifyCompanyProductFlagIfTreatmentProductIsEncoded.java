package web.beryllium.CP.whodd.v_9;

import data.constans.UIStrings;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundWhoProductViaManualFlow_Impl;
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

public class ELEM_172664_CP_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private CaseComponentModel caseModel;
    private VwRefWhodrugMpDetailsModel product;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_172664_CP_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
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
    public void ELEM_172664_CP_ManualEncoding_VerifyCompanyProductFlagIfTreatmentProductIsEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeFirstFoundWhoProductViaManualFlow_Impl(product.getProductName(), ProductTypeSnowflake.TREATMENT)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnCaseFeature(caseModel.getCaseId(), productsGridDto.getProductNameAsReported(), UIStrings.EMPTY_STRING)).trigger();
    }
}