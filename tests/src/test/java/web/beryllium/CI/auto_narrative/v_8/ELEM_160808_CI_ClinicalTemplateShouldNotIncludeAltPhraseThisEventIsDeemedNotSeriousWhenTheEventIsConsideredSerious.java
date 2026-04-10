package web.beryllium.CI.auto_narrative.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.CICP;
import data.enums.salesforce.SfAppName;
import data.picklists.NarrativeTemplateSnowflake;
import domain.web.featuresimpl.caseintake.case_narrative.ReplaceNarrativeAndVerifyIfItContainsPhrase;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_160808_CI_ClinicalTemplateShouldNotIncludeAltPhraseThisEventIsDeemedNotSeriousWhenTheEventIsConsideredSerious extends NoLoginWebTest {
    private final String caseNarrativePhrase = "Pyrexia deemed not serious.";
    private String intakeId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160808_CI() {
        intakeId = TestData.csvMap.get("ELEM-152553-152393-160808-160659-INTAKE01").getINTAKE_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-160808")})
    @Test(groups = {"Beryllium", "ELEM-160808", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Clinical Template | Narrative and Case Comment > Case Narrative > Verify the generated narrative should Not Include Alt Phrase \"This event is deemed not serious\" when the event is considered Serious under the Intake/Case")
    public void ELEM_160808_CI_ClinicalTemplateShouldNotIncludeAltPhraseThisEventIsDeemedNotSeriousWhenTheEventIsConsideredSerious() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.STUDY_NARRATIVE.getLabelLocalized(), caseNarrativePhrase, CICP.CI, false)).trigger();

    }
}
