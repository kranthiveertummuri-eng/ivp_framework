package web.beryllium.CP.whodd.v_8;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyAllCellsInWHOSearchResults_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyWhoDrugProductPresentInResultsFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_156085_CP_VerifySeachResultsAreShownWhenMatchIsFound extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchInputsDto;
    private WHODDSearchFieldsDto whoddSearchFieldsDto1;
    private WHODDSearchFieldsDto whoddSearchFieldsDto2;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel1;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156085_CP() {

        vwRefWhodrugMpDetailsModel1 = WhoDrugSnowflake.ACNE_AID_36807.getProduct();
        vwRefWhodrugMpDetailsModel2 = WhoDrugSnowflake.ACNE_AID_1249211.getProduct();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.CA)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        whoddSearchInputsDto = WHODDSearchFieldsDto.builder()
                .productName(vwRefWhodrugMpDetailsModel1.getProductName())
                .country(caseModel.getCountryOfIncidence().getLabelLocalized())
                .build();

        whoddSearchFieldsDto1 = WHODDSearchFieldsDto.builder()
                .productName(vwRefWhodrugMpDetailsModel1.getProductName())
                .medicalProductId(vwRefWhodrugMpDetailsModel1.getMedicinalProdId())
                .build();
        
        whoddSearchFieldsDto2 = WHODDSearchFieldsDto.builder()
                .productName(vwRefWhodrugMpDetailsModel2.getProductName())
                .medicalProductId(vwRefWhodrugMpDetailsModel2.getMedicinalProdId())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-156085")})
    @Test(groups = {"Beryllium", "ELEM-156085", "Regression", "English", "V8", "Formal"},
            description = "V8 | CP | WHODD Browser after clicking on WHODD icon | Verify results grid is displayed if matches exist")
    public void ELEM_156085_CP_VerifySeachResultsAreShownWhenMatchIsFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchInputsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchInputsDto)).trigger();
        add(new VerifyWhoDrugProductPresentInResultsFeature(whoddSearchFieldsDto1)).trigger();
        add(new VerifyWhoDrugProductPresentInResultsFeature(whoddSearchFieldsDto2)).trigger();
    }
}
