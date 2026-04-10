package web.beryllium.CI.cpd.v_7;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_111845_E2B_Impl;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

import java.util.Arrays;
import java.util.List;

public class CI_ELEM_111845_E2B_R2_MultipleSubstanceCountryAuthorizationFormulationCombination1MatchIsFound extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2-FDA-ELEM-111845")
            .build();

    @TmsLinks({@TmsLink("ELEM-111845")})
    @Test(groups = {"Beryllium", "ELEM-111845", "Regression", "Sanity", "English", "V7"},
            description = "CI | CPD | E2B R2 | Multiple Substance + Country Authorization + Formulation combination -> 1 match is found -> Verify product is encoded with that direct match data")
    public void ELEM111645_CI() {
        add(new LoginAndSendE2B_Impl(e2bDto,AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new ELEM_111845_E2B_Impl(
                "Agar jelly; Balsamic vinegar; IVP Ingredient 1; Paracetamol; Quail eggs; Starch",
                "IVP Product 1",
                "IVP Generic 1",
                true,
                CountrySnowflake.US.getLabelLocalized(),
                CountrySnowflake.US.getLabelLocalized(),
                "Tablet",
                CountrySnowflake.US.getLabelLocalized(),
                "Drugs R Us (France)",
                Arrays.asList("Agar jelly", "Balsamic vinegar", "IVP Ingredient 1", "Paracetamol", "Quail eggs", "Starch")
        )).trigger();
    }

}
