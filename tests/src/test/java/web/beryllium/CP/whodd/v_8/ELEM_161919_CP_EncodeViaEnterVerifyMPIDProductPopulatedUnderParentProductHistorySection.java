package web.beryllium.CP.whodd.v_8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EncodeParentProductHistoryProductViaEnter;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.parent.CreateParentRecordToCaseWithEmptyDetailsWithAPI_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_161919_CP_EncodeViaEnterVerifyMPIDProductPopulatedUnderParentProductHistorySection extends NoLoginWebTest {
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161919_CP() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId()).build();
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161919")})
    @Test(groups = {"Beryllium", "ELEM-161919", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | WHODD | Autoencoding via Enter/Save | Verify user is able to see field labeled 'MPID' under Parent Product History section with value populated against it")
    public void ELEM_161919_CP_EncodeViaEnterVerifyMPIDProductPopulatedUnderParentProductHistorySection() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new CreateParentRecordToCaseWithEmptyDetailsWithAPI_Impl()).trigger();
        add(new OpenParentRelatedListFeature()).trigger();
        add(new EncodeParentProductHistoryProductViaEnter(productModel.getProductNameAsReported())).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();
    }
}

