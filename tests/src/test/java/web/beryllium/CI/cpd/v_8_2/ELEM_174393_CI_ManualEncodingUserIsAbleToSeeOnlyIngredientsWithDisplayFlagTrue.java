package web.beryllium.CI.cpd.v_8_2;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.api.VerifyProductIngredientValueOfDisplayFieldFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_174393_CI_ManualEncodingUserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue extends NoLoginWebTest {
    private final String productNameAsReported = ProductEncodingTerms.INSULIN_GLARGINE_TEST_2__UPPERCASE;
    private final String ingredientThatShouldBeDisplayed = IngredientTerms.INSULIN_GLARGINE_AGLR;
    private final String ingredientThatShouldNotBeDisplayed = IngredientTerms.INSULIN_GLARGINE_BIOSIMILAR_1;
    private ProductComponentModel productComponentModel;
    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174393_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(productNameAsReported)
                .substances(List.of(ingredientThatShouldBeDisplayed))
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .country(UIStrings.EMPTY_STRING)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-174393")})
    @Test(groups = {"Beryllium", "ELEM-174393", "Sanity", "English", "V8.2"},
            description = "CI/CP | CPD Browser | Manual Encoding | User is able to see only ingredients with display flag = True")
    public void ELEM_174393_CI_ManualEncodingUserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue() {
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldBeDisplayed, true)).trigger();
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldNotBeDisplayed, false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeFirstFoundCPDProductViaManualFlow_Impl(productComponentModel.getProductNameAsReported(), cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();

    }

}
