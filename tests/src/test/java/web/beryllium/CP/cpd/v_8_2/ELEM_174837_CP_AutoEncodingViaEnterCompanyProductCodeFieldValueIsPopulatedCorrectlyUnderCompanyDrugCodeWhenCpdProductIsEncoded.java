package web.beryllium.CP.cpd.v_8_2;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.VerifyProductValueOfCompanyProductCodeFieldFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_174837_CP_AutoEncodingViaEnterCompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded extends NoLoginWebTest {
    private ProductsGridDto productsGridDto;
    private RefProductHierarchyModel refProductHierarchyModel;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174837_CP() {

        refProductHierarchyModel = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D6.getProduct();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-174837")})
    @Test(groups = {"Beryllium", "ELEM-174837", "Formal", "English", "V8.2"},
            description = "v8.2 | CI/CP | Auto encoding via enter | CPD | Verify 'Company Product code' field value is populated correctly under company drug code when CPD product is encoded")
    public void ELEM_174837_CP_AutoEncodingViaEnterCompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaEnter_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductValueOfCompanyProductCodeFieldFeature(
                APIPageFactory.getCaseQuery().getCaseNumberByCSRId(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR),
                productsGridDto.getProductNameAsReported(),
                refProductHierarchyModel.getCompanyProductCode()
        )).trigger();
    }

}
