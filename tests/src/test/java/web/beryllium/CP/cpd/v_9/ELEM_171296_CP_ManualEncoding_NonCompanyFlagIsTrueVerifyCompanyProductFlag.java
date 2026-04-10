package web.beryllium.CP.cpd.v_9;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeCPDProductViaManualFlow_Impl;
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

import java.util.List;

public class ELEM_171296_CP_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private CaseComponentModel caseModel;
    private RefProductHierarchyModel product;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171296_CP_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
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
    public void ELEM_171296_CP_ManualEncoding_NonCompanyFlagIsTrueVerifyCompanyProductFlag() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeCPDProductViaManualFlow_Impl(productsGridDto.getProductNameAsReported(), cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyNonCompanyProductFlagForRefProductHierarchyFeature(product, true)).trigger();
        add(new VerifyCompanyProductFlagForEncodedProductOnCaseFeature(caseModel.getCaseId(), productsGridDto.getProductNameAsReported(), YesNoUnknownNotApplicable.NO.getName())).trigger();
    }
}