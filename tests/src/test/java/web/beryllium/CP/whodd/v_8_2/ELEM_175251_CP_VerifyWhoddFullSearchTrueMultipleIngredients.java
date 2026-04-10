package web.beryllium.CP.whodd.v_8_2;

import data.constans.UIStrings;
import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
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

import java.util.List;

public class ELEM_175251_CP_VerifyWhoddFullSearchTrueMultipleIngredients extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    private WHODDSearchFieldsDto whoddSearchFieldsDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175251_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .IngredientsList(List.of(IngredientTerms.BROMPHENIRAMINE_MALEATE,IngredientTerms.DEXTROMETHORPAN_HYDROBROMIDE))
                .fullSearch(true)
                .build();

        whoddSearchFieldsDto2 = WHODDSearchFieldsDto.builder()
                .IngredientsList(List.of(IngredientTerms.ABACAVIR))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-175251")})
    @Test(groups = {"ELEM-175251", "English", "V8.2", "Formal", "Regression"},
            description = "CI/CP | WHODD Browser | CI/CP | Full search = True | Verify that provided Multiple Ingredients are considered by system when searching")
    public void ELEM_175251_CP_VerifyWhoddFullSearchTrueMultipleIngredients_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto)).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto2)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
    }
}