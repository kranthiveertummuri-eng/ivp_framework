package web.beryllium.CP.auto_narrative.v_8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.NarrativeTemplateSnowflake;
import domain.web.featuresimpl.caseintake.case_narrative.ReplaceNarrativeAndVerifyIfItContainsPhrase;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_150675_CP_SpontaneousTemplateVerifyCorrectNarrativePhraseIsGeneratedWhenPatientWeightIsMissing extends NoLoginWebTest {
    private final String caseNarrativePhrase = "The case concerned a 25 Years old, female patient.";
    private String caseId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_150675_CP() {
        caseId = TestData.csvMap.get("ELEM-150675-150673-160669-160805-CASE01").getCSR_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-150675")})
    @Test(groups = {"Beryllium", "ELEM-150675", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Spontaneous Template | Narrative and Case Comment -> Patient -> Verify correct narrative phrase is generated when patient weight is missing")
    public void ELEM_150675_CP_SpontaneousTemplateVerifyCorrectNarrativePhraseIsGeneratedWhenPatientWeightIsMissing() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.SPONTANEOUS_NARRATIVE.getLabelLocalized(), caseNarrativePhrase)).trigger();

    }
}
