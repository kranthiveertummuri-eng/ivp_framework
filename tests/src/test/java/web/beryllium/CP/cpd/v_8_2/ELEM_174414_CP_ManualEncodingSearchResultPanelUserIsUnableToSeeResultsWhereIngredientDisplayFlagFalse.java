package web.beryllium.CP.cpd.v_8_2;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.VerifyProductIngredientValueOfDisplayFieldFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_174414_CP_ManualEncodingSearchResultPanelUserIsUnableToSeeResultsWhereIngredientDisplayFlagFalse extends NoLoginWebTest {
    private final String productNameAsReported = ProductEncodingTerms.INSULIN_GLARGINE_TEST_2__UPPERCASE;
    private final String ingredientThatShouldNotBeDisplayed = IngredientTerms.INSULIN_GLARGINE_BIOSIMILAR_1;
    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174414_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .ingredient(ingredientThatShouldNotBeDisplayed)
                .country(UIStrings.EMPTY_STRING)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-174414")})
    @Test(groups = {"Beryllium", "ELEM-174414", "Sanity", "English", "V8.2"},
            description = "CI/CP | CPD Browser | Manual Encoding > Search result panel | User is unable to see results where ingredient display flag = false")
    public void ELEM_174414_CP_ManualEncodingSearchResultPanelUserIsUnableToSeeResultsWhereIngredientDisplayFlagFalse() {
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldNotBeDisplayed, false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();

    }

}
