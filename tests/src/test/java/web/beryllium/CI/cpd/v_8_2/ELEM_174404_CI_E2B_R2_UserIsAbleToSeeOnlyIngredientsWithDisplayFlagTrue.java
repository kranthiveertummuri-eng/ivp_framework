package web.beryllium.CI.cpd.v_8_2;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.api.VerifyProductIngredientValueOfDisplayFieldFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_174404_CI_E2B_R2_UserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue extends NoLoginWebTest {

    private final String productNameAsReported = ProductEncodingTerms.INSULIN_GLARGINE_TEST_2__UPPERCASE;
    private final String ingredientThatShouldBeDisplayed = IngredientTerms.INSULIN_GLARGINE_AGLR;
    private final String ingredientThatShouldNotBeDisplayed = IngredientTerms.INSULIN_GLARGINE_BIOSIMILAR_1;

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_174404.getName())
            .build();

    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174404_CI_E2B_R2_MultipleMatchesForIngredientCountryUnknownFormulation() {
        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(productNameAsReported)
                .substances(List.of(ingredientThatShouldBeDisplayed))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174404")})
    @Test(groups = {"Beryllium", "ELEM-174404", "Formal", "English", "V8.2"},
            description = "CI | CPD Browser | E2B R2 | User is able to see only ingredients with display flag = True")
    public void ELEM_174404_CI_E2B_R2_UserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue() {
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldBeDisplayed, true)).trigger();
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldNotBeDisplayed, false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();
    }

}