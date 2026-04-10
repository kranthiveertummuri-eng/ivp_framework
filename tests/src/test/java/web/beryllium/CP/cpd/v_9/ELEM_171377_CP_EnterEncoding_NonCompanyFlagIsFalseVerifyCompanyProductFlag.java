package web.beryllium.CP.cpd.v_9;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCompanyProductFlagForEncodedProductOnCaseFeature;
import domain.web.featuresimpl.caseintake.product.VerifyNonCompanyProductFlagForRefProductHierarchyFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_171377_CP_EnterEncoding_NonCompanyFlagIsFalseVerifyCompanyProductFlag extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private CaseComponentModel caseModel;
    private RefProductHierarchyModel product;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171377_CP_EnterEncoding_NonCompanyFlagIsFalseVerifyCompanyProductFlag() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        product = RefProductSnowflake.FRESH_AND_MINTY_TOOTHPASTE_PV_009LIC_0335.getProduct();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(product.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171377")})
    @Test(groups = {"Beryllium", "ELEM-171377", "Formal", "Regression", "English", "V9"},
            description = "V9 | CI/CP | Autoencoding via Enter | CPD | Verify Company Product flag value when suspect product is encoded with Non Company flag value = ‘False’")
    public void ELEM_171377_CP_EnterEncoding_NonCompanyFlagIsFalseVerifyCompanyProductFlag() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaEnter_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyNonCompanyProductFlagForRefProductHierarchyFeature(product, false)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnCaseFeature(caseModel.getCaseId(), productsGridDto.getProductNameAsReported(), YesNoUnknownNotApplicable.YES.getName())).trigger();
    }
}