package web.beryllium.CI.cpd.v_8;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.IngredientTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import data.picklists.FormulationSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_111844_E2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class CI_ELEM_111852_E2B_R2_SingleSubstanceCountryWhereTheDrugWasObtainedFormulationCombination1MatchIsFound extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2-FDA-ELEM-111852")
            .build();

    @TmsLinks({@TmsLink("ELEM-111852")})
    @Test(groups = {"Beryllium", "ELEM-111852", "Regression", "Formal", "English", "V8"},
            description = "CI | CPD | E2B R2 | Single Substance + Country Where the Drug Was Obtained + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM111852_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new ELEM_111844_E2B_Impl(
                IngredientTerms.PDM_UAT_PLACEBO_INGREDIENT_1,
                ProductEncodingTerms.PDM_UAT_PLACEBO_1,
                ProductEncodingTerms.PDM_UAT_PLACEBO_1,
                true,
                CountrySnowflake.US.getLabelLocalized(),
                CountrySnowflake.US.getLabelLocalized(),
                FormulationSnowflake.INJECTION_PFT.getLabelLocalized(),
                CountrySnowflake.US.getLabelLocalized(),
                "Drugs R Us"
        )).trigger();
    }

}