package web.beryllium.CI.cpd.v_8_2;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.api.VerifyProductIngredientValueOfDisplayFieldFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_174408_CI_Email_UserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue extends NoLoginWebTest {

    private final String productNameAsReported = ProductEncodingTerms.INSULIN_GLARGINE_TEST_2;
    private final String ingredientThatShouldBeDisplayed = IngredientTerms.INSULIN_GLARGINE_AGLR;
    private final String ingredientThatShouldNotBeDisplayed = IngredientTerms.INSULIN_GLARGINE_BIOSIMILAR_1;
    private EmailDto emailDto;

    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174408() {
        emailDto = EmailDto.builder().attachmentFileName(StorageFileName.CIOMS_ELEM_174408.getName()).build();

        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(productNameAsReported)
                .substances(List.of(ingredientThatShouldBeDisplayed))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174408")})
    @Test(groups = {"Beryllium", "ELEM-174408", "Formal", "English", "V8.2"},
            description = "CI | CPD Browser | CIOMS | User is able to see only ingredients with display flag = True")
    public void ELEM_174408_CI_Email_UserIsAbleToSeeOnlyIngredientsWithDisplayFlagTrue() {
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldBeDisplayed, true)).trigger();
        add(new VerifyProductIngredientValueOfDisplayFieldFeature(productNameAsReported, ingredientThatShouldNotBeDisplayed, false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName())).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();
    }

}