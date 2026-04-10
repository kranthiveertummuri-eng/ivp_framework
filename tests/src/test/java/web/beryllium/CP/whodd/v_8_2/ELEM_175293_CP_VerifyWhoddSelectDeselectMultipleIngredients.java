package web.beryllium.CP.whodd.v_8_2;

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
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.DeSelectIngredientInWHOSearchFieldsAndClickSearch_Impl;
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

public class ELEM_175293_CP_VerifyWhoddSelectDeselectMultipleIngredients extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    private WHODDSearchFieldsDto whoddSearchFieldsDto2;
    private WHODDSearchFieldsDto whoddSearchFieldsDto3;
    private WHODDSearchFieldsDto DeSelectwhoddSearchFieldsDto;
    private WHODDSearchFieldsDto DeSelectwhoddSearchFieldsDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175293_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .IngredientsList(List.of(IngredientTerms.BROMPHENIRAMINE_MALEATE,IngredientTerms.DEXTROMETHORPAN_HYDROBROMIDE,IngredientTerms.PSEUDOEPHEDRINE_HYDROCHLORIDE))
                .build();

        DeSelectwhoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .ingredient(IngredientTerms.PSEUDOEPHEDRINE_HYDROCHLORIDE)
                .build();

        whoddSearchFieldsDto2 = WHODDSearchFieldsDto.builder()
                .IngredientsList(List.of(IngredientTerms.BROMPHENIRAMINE_MALEATE,IngredientTerms.DEXTROMETHORPAN_HYDROBROMIDE))
                .build();

        DeSelectwhoddSearchFieldsDto2 = WHODDSearchFieldsDto.builder()
                .ingredient(IngredientTerms.DEXTROMETHORPAN_HYDROBROMIDE)
                .build();

        whoddSearchFieldsDto3 = WHODDSearchFieldsDto.builder()
                .IngredientsList(List.of(IngredientTerms.BROMPHENIRAMINE_MALEATE))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-175293")})
    @Test(groups = {"ELEM-175293", "English", "V8.2", "Formal", "Regression"},
            description = "CI/CP | WHODD Browser | Verify user can deselect/reselect Multiple Ingredients from search panel")
    public void ELEM_175293_CP_VerifyWhoddSelectDeselectMultipleIngredients_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto)).trigger();
        add(new DeSelectIngredientInWHOSearchFieldsAndClickSearch_Impl(DeSelectwhoddSearchFieldsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto2)).trigger();
        add(new DeSelectIngredientInWHOSearchFieldsAndClickSearch_Impl(DeSelectwhoddSearchFieldsDto2)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto3)).trigger();

    }
}