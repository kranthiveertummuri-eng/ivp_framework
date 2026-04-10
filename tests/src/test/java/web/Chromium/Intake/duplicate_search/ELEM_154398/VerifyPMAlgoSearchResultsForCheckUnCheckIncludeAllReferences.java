package web.Chromium.Intake.duplicate_search.ELEM_154398;

import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.duplicatesearch.CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;


public class VerifyPMAlgoSearchResultsForCheckUnCheckIncludeAllReferences extends NoLoginWebTest {
    private DuplicateSearchResultsDto DupSearchResultsDtoPM;
    private CaseComponentModel PMAlgoCaseModel;
    private IntakeComponentModel PMAlgoIntakeModel;
    public String PMConfidenceScore = "87.5";
//    public String PMMatchingCriteria = "Pt(Ini,DoB,Sex),Rep, Rep(last) , evnt , Cntry , <30d";
    public String PMMatchingCriteria = "Pt(Ini,DoB,Sex),<30d , Cntry , evnt , Rep, Rep(last)";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154398() {

        PMAlgoIntakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-154398-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-154398-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        PMAlgoCaseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-154398-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154398-CASE01").getCSR_NUMBER().get(0)))
                .build();

        DupSearchResultsDtoPM = DuplicateSearchResultsDto.builder()
                .caseNumber(PMAlgoCaseModel.getCaseNumber())
                .confidenceScore(PMConfidenceScore)
                .matchingCriteria(PMMatchingCriteria)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-154398")})
    @Description("ISearch | PM Algo | Include All References | Verify the PM Algo Search results if user check & Un-Check 'Include All References' into Dup search screen")
    @Test(groups = {"ELEM-154398", "Sanity", "V8", "English", "Duplicate Search"})
    public void VerifyPMAlgoSearchResultsForCheckUnCheckIncludeAllReferences() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(PMAlgoIntakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMAlgoCaseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPM)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMAlgoCaseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPM)).trigger();
    }
}