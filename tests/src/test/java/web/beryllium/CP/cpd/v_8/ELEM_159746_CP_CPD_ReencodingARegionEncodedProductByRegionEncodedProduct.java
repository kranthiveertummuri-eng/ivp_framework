package web.beryllium.CP.cpd.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaSave_Impl;
import domain.web.featuresimpl.caseintake.product.ReEncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductEncoding_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_159746_CP_CPD_ReencodingARegionEncodedProductByRegionEncodedProduct extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private ProductComponentModel initialProductModel;
    private ProductComponentModel additionalProductModel;
    private RefProductHierarchyModel initialProductSnowflake;
    private RefProductHierarchyModel additionalProductSnowflake;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159746_CP_CPD_ReencodingARegionEncodedProductByRegionEncodedProduct() {
        initialProductSnowflake = RefProductSnowflake.WONDER_VACCINE_PV_011LIC_003V7.getProduct();
        additionalProductSnowflake = RefProductSnowflake.WONDER_DRUG_PV_014LIC_061_BE15.getProduct();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.PL)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
        initialProductModel = ProductComponentModel.builder()
                .productNameAsReported(initialProductSnowflake.getApprovalName())
                .licenseCountryRegion(initialProductSnowflake.getRegionLocalized())
                .countryWhereDrugWasObtained(UIStrings.EMPTY_STRING)
                .drugAuthorizationCountry(UIStrings.EMPTY_STRING)
                .build();
        additionalProductModel = ProductComponentModel.builder()
                .productNameAsReported(additionalProductSnowflake.getApprovalName())
                .licenseCountryRegion(additionalProductSnowflake.getRegionLocalized())
                .countryWhereDrugWasObtained(UIStrings.EMPTY_STRING)
                .drugAuthorizationCountry(UIStrings.EMPTY_STRING)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159746")})
    @Test(groups = {"Beryllium", "ELEM-159746", "English", "Formal", "Regression", "V8"},
            alwaysRun = true, description = "CP | CPD | Re-encoding a region-encoded product > a region-encoded product -> Verify 'Drug authorization country' and 'Country where drug was obtained'")
    public void ELEM_159746_CP_CPD_ReencodingARegionEncodedProductByRegionEncodedProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaSave_Impl(initialProductModel.getProductNameAsReported())).trigger();
        add(new VerifyProductEncoding_Impl(initialProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(initialProductModel)).trigger();
        add(new ReEncodeProductViaEnter_Impl(initialProductModel.getProductNameAsReported(), additionalProductModel.getProductNameAsReported())).trigger();
        add(new VerifyProductEncoding_Impl(additionalProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(additionalProductModel)).trigger();
    }
}