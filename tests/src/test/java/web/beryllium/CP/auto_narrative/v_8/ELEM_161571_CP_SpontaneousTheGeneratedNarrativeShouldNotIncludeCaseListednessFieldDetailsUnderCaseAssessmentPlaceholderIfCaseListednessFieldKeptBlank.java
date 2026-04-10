package web.beryllium.CP.auto_narrative.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.CICP;
import data.enums.salesforce.SfAppName;
import data.picklists.NarrativeTemplateSnowflake;
import domain.web.featuresimpl.caseintake.case_narrative.ReplaceNarrativeAndVerifyIfItContainsPhrase;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_161571_CP_SpontaneousTheGeneratedNarrativeShouldNotIncludeCaseListednessFieldDetailsUnderCaseAssessmentPlaceholderIfCaseListednessFieldKeptBlank extends NoLoginWebTest {
    private final String caseNarrativePhrase = "The case was deemed as serious due to the listed seriousness criteria:";
    private String caseId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161571_CP() {
        caseId = TestData.csvMap.get("ELEM-150675-150673-160669-160805-CASE01").getCSR_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-161571")})
    @Test(groups = {"Beryllium", "ELEM-161571", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Spontaneous Template | Narrative and Case Comment > Case Narrative > Verify the generated narrative should Include Alt Phrase \"This event is deemed not serious\" when the single event is considered Non serious under the Intake/Case")
    public void ELEM_161571_CP_SpontaneousTheGeneratedNarrativeShouldNotIncludeCaseListednessFieldDetailsUnderCaseAssessmentPlaceholderIfCaseListednessFieldKeptBlank() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.SPONTANEOUS_NARRATIVE.getLabelLocalized(), caseNarrativePhrase, CICP.CP, false)).trigger();

    }
}
