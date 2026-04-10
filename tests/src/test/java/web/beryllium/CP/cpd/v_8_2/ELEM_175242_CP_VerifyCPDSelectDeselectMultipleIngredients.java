package web.beryllium.CP.cpd.v_8_2;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenCPDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.DeSelectIngredientInCPDSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.FillCPDSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_175242_CP_VerifyCPDSelectDeselectMultipleIngredients extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto2;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto3;
    private CPDSearchFieldsForDto deSelectcpdSearchFieldsForDto;
    private CPDSearchFieldsForDto deSelectcpdSearchFieldsForDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175242_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .IngredientsList(List.of(IngredientTerms.CAFFEINE,IngredientTerms.ACETYLSALICYLIC_ACID,IngredientTerms.CODEINE_PHOSPHATE))
                .productTypes(List.of(UIStrings.NON_COMPANY_PRODUCT))
                .country("")
                .build();

        deSelectcpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .ingredient(IngredientTerms.CODEINE_PHOSPHATE)
                .build();

        cpdSearchFieldsForDto2 = CPDSearchFieldsForDto.builder()
                .IngredientsList(List.of(IngredientTerms.CAFFEINE,IngredientTerms.ACETYLSALICYLIC_ACID))
                .build();

        deSelectcpdSearchFieldsForDto2 = CPDSearchFieldsForDto.builder()
                .ingredient(IngredientTerms.CAFFEINE)
                .build();

        cpdSearchFieldsForDto3 = CPDSearchFieldsForDto.builder()
                .IngredientsList(List.of(IngredientTerms.ACETYLSALICYLIC_ACID))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-175242")})
    @Test(groups = {"ELEM-175242", "English", "V8.2", "Formal", "Regression"},
            description = "CI/CP | CPD Browser | Verify user can deselect/reselect Multiple Ingredients from search panel")
    public void ELEM_175242_CP_VerifyCPDSelectDeselectMultipleIngredients_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenCPDBrowser_Impl()).trigger();
        add(new FillCPDSearchFieldsAndClickSearch_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto)).trigger();
        add(new DeSelectIngredientInCPDSearchFieldsAndClickSearch_Impl(deSelectcpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto2)).trigger();
        add(new DeSelectIngredientInCPDSearchFieldsAndClickSearch_Impl(deSelectcpdSearchFieldsForDto2)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto3)).trigger();

    }
}