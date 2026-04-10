package web.beryllium.CP.whodd.v_8_2;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyAllCellsInWHOSearchResults_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_174221_CP_VerifyWhoddSearchWithMahAndOtherFilters extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174221_CP() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ABILIFY_4036736.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName(product.getProductName())
                .country(CountrySnowflake.DE.getLabelLocalized())
                .mah(product.getMah())
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174221")})
    @Test(groups = {"ELEM-174221", "English", "V8.2", "Formal", "Regression"},
            description = "V8.2 | CI/CP | WHODD | Verify search result will provide exact match for the selected MAH value")
    public void ELEM_174221_CP_VerifyWhoddSearchWithMahAndOtherFilters() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto)).trigger();
    }
}