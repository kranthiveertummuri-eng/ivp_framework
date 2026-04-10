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

public class ELEM_152393_CI_ClinicalTemplateVerifyCorrectNarrativePhraseIsGeneratedWhenPatientWeightIsPresentInPatientDetails extends NoLoginWebTest {
    private final String caseNarrativePhrase = "The case concerned a 18 Years old, female patient weighing 80.00 kg.";
    private String intakeId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152393_CI() {
        intakeId = TestData.csvMap.get("ELEM-152553-152393-160808-160659-INTAKE01").getINTAKE_ID().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-152393")})
    @Test(groups = {"Beryllium", "ELEM-152393", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI/CP | Clinical Template | Narrative and Case Comment -> Patient -> Verify correct narrative phrase is generated when patient weight is present in patient details")
    public void ELEM_152393_CI_ClinicalTemplateVerifyCorrectNarrativePhraseIsGeneratedWhenPatientWeightIsPresentInPatientDetails() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(UIStrings.EMPTY_STRING, NarrativeTemplateSnowflake.STUDY_NARRATIVE.getLabelLocalized(), caseNarrativePhrase, CICP.CI, true)).trigger();

    }
}
