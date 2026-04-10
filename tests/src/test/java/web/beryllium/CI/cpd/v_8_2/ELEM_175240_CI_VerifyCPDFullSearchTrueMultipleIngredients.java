package web.beryllium.CI.cpd.v_8_2;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.caseintake.IngredientTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenCPDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.caseintake.product.FillCPDSearchFieldsAndClickSearch_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_175240_CI_VerifyCPDFullSearchTrueMultipleIngredients extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175240_CI() {

          intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.CA.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .IngredientsList(List.of(IngredientTerms.CAFFEINE,IngredientTerms.ACETYLSALICYLIC_ACID))
                .productTypes(List.of(UIStrings.NON_COMPANY_PRODUCT))
                .country("")
                .fullSearch(true)
                .build();

        cpdSearchFieldsForDto2 = CPDSearchFieldsForDto.builder()
                .IngredientsList(List.of(IngredientTerms.ZINC))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-175240")})
    @Test(groups = {"ELEM-175240", "English", "V8.2", "Formal", "Regression"},
            description = "CI/CP | CPD Browser | CI/CP | Full search = True | Verify that provided Multiple Ingredients are considered by system when searching")
    public void ELEM_175240_CI_VerifyCPDFullSearchTrueMultipleIngredients_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ClickNewProductAndOpenCPDBrowser_Impl()).trigger();
        add(new FillCPDSearchFieldsAndClickSearch_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto)).trigger();
        add(new FillCPDSearchFieldsAndClickSearch_Impl(cpdSearchFieldsForDto2)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();
    }
}