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

public class ELEM_161569_CP_SpontaneousTheGeneratedNarrativeShouldIncludeCaseListednessFieldDetails extends NoLoginWebTest {
    private final String caseNarrativePhrase = "The case was deemed as serious due to the listed seriousness criteria: it being medically significant and is Listed.";
    private String caseId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161569_CP() {
        caseId = TestData.csvMap.get("ELEM-161569-161585-CASE01").getCSR_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-161569")})
    @Test(groups = {"Beryllium", "ELEM-161569", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Spontaneous Template | Narrative and Case Comment > Case Narrative > Verify the generated narrative should Include case listedness field details under case assessment placeholder")
    public void ELEM_161569_CP_SpontaneousTheGeneratedNarrativeShouldIncludeCaseListednessFieldDetails() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.SPONTANEOUS_NARRATIVE.getLabelLocalized(), caseNarrativePhrase)).trigger();

    }
}
