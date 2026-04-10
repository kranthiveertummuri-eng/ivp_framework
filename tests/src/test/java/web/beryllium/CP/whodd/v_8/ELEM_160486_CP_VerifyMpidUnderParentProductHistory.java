package web.beryllium.CP.whodd.v_8;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateParentForCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.caseintake.product.SelectAndEncodeProductByMpIdOnWhoOverlay_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.caseintake.parent.ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_160486_CP_VerifyMpidUnderParentProductHistory extends NoLoginWebTest {
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160486_CP() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId()).build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160486")})
    @Test(groups = {"Beryllium", "ELEM-160486", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | Product(s) | Manual Encoding | Verify user is able to see field " +
            "labeled 'MPID' under Parent Product History sections with value populated against it")
    public void ELEM_160486_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new CreateParentForCaseFeature(TestContext.getCaseId(),"")).trigger();
        add(new OpenParentRelatedListFeature()).trigger();
        add(new ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl(productModel.getProductNameAsReported())).trigger();
        add(new SelectAndEncodeProductByMpIdOnWhoOverlay_Impl(vwRefWhodrugMpDetailsModel.getMedicinalProdId())).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();
    }
}

