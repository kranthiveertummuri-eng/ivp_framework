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

public class ELEM_160805_CI_ClinicalShouldIncludeThisEventIsDeemedNotSeriousWhenTheSingleEventIsConsideredNonSerious extends NoLoginWebTest {
    private final String caseNarrativePhrase = "Pyrexia deemed not serious.";
    private String intakeId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160805_CI() {
        intakeId = TestData.csvMap.get("ELEM-150675-150673-160669-160805-INTAKE01").getINTAKE_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-160805")})
    @Test(groups = {"Beryllium", "ELEM-160805", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Clinical Template | Narrative and Case Comment > Case Narrative > Verify the generated narrative should Include Alt Phrase \"This event is deemed not serious\" when the single event is considered Non serious under the Intake/Case")
    public void ELEM_160805_CI_ClinicalShouldIncludeThisEventIsDeemedNotSeriousWhenTheSingleEventIsConsideredNonSerious() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.STUDY_NARRATIVE.getLabelLocalized(), caseNarrativePhrase, CICP.CI, true)).trigger();

    }
}
