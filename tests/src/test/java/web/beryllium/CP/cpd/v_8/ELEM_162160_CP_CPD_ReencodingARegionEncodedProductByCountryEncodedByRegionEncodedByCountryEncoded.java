package web.beryllium.CP.cpd.v_8;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_162160_CP_CPD_ReencodingARegionEncodedProductByCountryEncodedByRegionEncodedByCountryEncoded extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private ProductComponentModel regionProductModel1;
    private ProductComponentModel regionProductModel2;
    private ProductComponentModel countryProductModel1;
    private ProductComponentModel countryProductModel2;
    private RefProductHierarchyModel regionProductSnowflake1;
    private RefProductHierarchyModel regionProductSnowflake2;
    private RefProductHierarchyModel countryProductSnowflake1;
    private RefProductHierarchyModel countryProductSnowflake2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_162160_CP_CPD_ReencodingARegionEncodedProductByCountryEncodedByRegionEncodedByCountryEncoded() {
        regionProductSnowflake1 = RefProductSnowflake.WONDER_VACCINE_PV_011LIC_003V7.getProduct();
        countryProductSnowflake1 = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0085.getProduct();
        regionProductSnowflake2 = RefProductSnowflake.WONDER_DRUG_PV_014LIC_061_BE15.getProduct();
        countryProductSnowflake2 = RefProductSnowflake.WONDER_DRUG_PV_014LIC_0095.getProduct();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.PL)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .country(UIStrings.EMPTY_STRING)
                .formulation(UIStrings.EMPTY_STRING)
                .ingredient(UIStrings.EMPTY_STRING)
                .companyProductCode(UIStrings.EMPTY_STRING)
                .build();

        regionProductModel1 = ProductComponentModel.builder()
                .productNameAsReported(regionProductSnowflake1.getApprovalName())
                .licenseCountryRegion(regionProductSnowflake1.getRegionLocalized())
                .countryWhereDrugWasObtained(UIStrings.EMPTY_STRING)
                .drugAuthorizationCountry(UIStrings.EMPTY_STRING)
                .build();
        countryProductModel1 = ProductComponentModel.builder()
                .productNameAsReported(countryProductSnowflake1.getApprovalName())
                .licenseCountryRegion(countryProductSnowflake1.getCountryLocalized())
                .countryWhereDrugWasObtained(countryProductSnowflake1.getCountryLocalized())
                .drugAuthorizationCountry(countryProductSnowflake1.getCountryLocalized())
                .build();
        regionProductModel2 = ProductComponentModel.builder()
                .productNameAsReported(regionProductSnowflake2.getApprovalName())
                .licenseCountryRegion(regionProductSnowflake2.getRegionLocalized())
                .countryWhereDrugWasObtained(countryProductSnowflake1.getCountryLocalized())
                .drugAuthorizationCountry(countryProductSnowflake1.getCountryLocalized())
                .build();
        countryProductModel2 = ProductComponentModel.builder()
                .productNameAsReported(countryProductSnowflake2.getApprovalName())
                .licenseCountryRegion(countryProductSnowflake2.getCountryLocalized())
                .countryWhereDrugWasObtained(countryProductSnowflake2.getCountryLocalized())
                .drugAuthorizationCountry(countryProductSnowflake2.getCountryLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-162160")})
    @Test(groups = {"Beryllium", "ELEM-162160", "English", "Formal", "Regression", "V8"},
            alwaysRun = true, description = "CP | CPD | Re-encoding a region-encoded product > a country-encoded product >a region-encoded product > a country-encoded product -> Verify 'Drug authorization country' and 'Country where drug was obtained'")
    public void ELEM_162160_CP_CPD_ReencodingARegionEncodedProductByCountryEncodedByRegionEncodedByCountryEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaSave_Impl(regionProductModel1.getProductNameAsReported())).trigger();
        add(new VerifyProductEncoding_Impl(regionProductModel1.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(regionProductModel1)).trigger();
        add(new ReEncodeProductViaManualFlow_Impl(regionProductModel1.getProductNameAsReported(), countryProductModel1.getProductNameAsReported(), cpdSearchFieldsForDto, List.of(regionProductSnowflake1.getIngredientNameLocalized()))).trigger();
        add(new VerifyProductEncoding_Impl(countryProductModel1.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(countryProductModel1)).trigger();
        add(new ReEncodeProductViaEnter_Impl(countryProductModel1.getProductNameAsReported(), regionProductModel2.getProductNameAsReported())).trigger();
        add(new VerifyProductEncoding_Impl(regionProductModel2.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(regionProductModel2)).trigger();
        add(new ReEncodeProductViaEnter_Impl(regionProductModel2.getProductNameAsReported(), countryProductModel2.getProductNameAsReported())).trigger();
        add(new VerifyProductEncoding_Impl(countryProductModel2.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(countryProductModel2)).trigger();

    }
}