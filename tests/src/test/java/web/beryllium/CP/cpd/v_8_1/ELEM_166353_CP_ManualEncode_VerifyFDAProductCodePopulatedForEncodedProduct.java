package web.beryllium.CP.cpd.v_8_1;

import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_166353_CP_ManualEncode_VerifyFDAProductCodePopulatedForEncodedProduct extends NoLoginWebTest {

    private ProductComponentModel productComponentModel;
    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166353_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        RefProductHierarchyModel product = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D_FR6.getProduct();
        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_FR)
                .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_FR)
                .procode(product.getFdaProductCode())
                .build();
        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .country(product.getCountryRegionResultsLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-166353")})
    @Test(groups = {"Beryllium", "ELEM-166353", "Formal", "English", "V8.1"},
            description = "CI/CP | CPD | Manual encoding | Verify when device product is encoded from CPD browser then system should auto populate the field 'FDA Product Code'")
    public void ELEM_166353_CP_CPD_VerifyFDAProductCodePopulatedForEncodedProduct() {
        Assert.assertFalse(productComponentModel.getProcode().isEmpty());
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeFirstFoundCPDProductViaManualFlow_Impl(productComponentModel.getProductNameAsReported(), cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();
    }
}