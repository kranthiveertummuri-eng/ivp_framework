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
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_160654_CI_SpontaneousShouldIncludeThisEventIsDeemedNotSeriousWhenTheMultipleEventsConsideredNonSerious extends NoLoginWebTest {
    private final String caseNarrativePhrase = "Pyrexia and Rash deemed not serious.";
    private String intakeId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160654_CI() {
        intakeId = TestData.csvMap.get("ELEM-160654-160807-INTAKE01").getINTAKE_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-160654")})
    @Test(groups = {"Beryllium", "ELEM-160654", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Spontaneous Template | Narrative and Case Comment > Case Narrative > Verify the generated narrative should Include Alt Phrase \"This event is deemed not serious\" when the Multiple events considered Non serious under the Intake/Case")
    public void ELEM_160654_CI_SpontaneousShouldIncludeThisEventIsDeemedNotSeriousWhenTheMultipleEventsConsideredNonSerious() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.SPONTANEOUS_NARRATIVE.getLabelLocalized(), caseNarrativePhrase, CICP.CI, true)).trigger();

    }
}
