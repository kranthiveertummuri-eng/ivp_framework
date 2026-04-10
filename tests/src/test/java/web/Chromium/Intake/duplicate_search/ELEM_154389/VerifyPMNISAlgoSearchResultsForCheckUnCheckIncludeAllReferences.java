package web.Chromium.Intake.duplicate_search.ELEM_154389;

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


public class VerifyPMNISAlgoSearchResultsForCheckUnCheckIncludeAllReferences extends NoLoginWebTest {
    private DuplicateSearchResultsDto DupSearchResultsDtoPMNIS01;
    private DuplicateSearchResultsDto DupSearchResultsDtoPMNIS02;
    private CaseComponentModel PMNISAlgoCaseModel;
    private IntakeComponentModel PMNISAlgoIntakeModel;
    public String PMNISConfidenceScore = "100";
    public String PMNISMatchingCriteria1 = "Pt(Ini,DoB,Sex),Pat id,Cntry,Study,Onset";
    public String PMNISMatchingCriteria2 = "Ref,Pat id,Cntry,Study,Onset";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154389() {

        PMNISAlgoIntakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-154389-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-154389-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        PMNISAlgoCaseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-154389-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154389-CASE01").getCSR_NUMBER().get(0)))
                .build();

        DupSearchResultsDtoPMNIS01 = DuplicateSearchResultsDto.builder()
                .caseNumber(PMNISAlgoCaseModel.getCaseNumber())
                .confidenceScore(PMNISConfidenceScore)
                .matchingCriteria(PMNISMatchingCriteria1)
                .build();

        DupSearchResultsDtoPMNIS02 = DuplicateSearchResultsDto.builder()
                .caseNumber(PMNISAlgoCaseModel.getCaseNumber())
                .confidenceScore(PMNISConfidenceScore)
                .matchingCriteria(PMNISMatchingCriteria2)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-154389")})
    @Description("ISearch | PMNIS Algo | Include All References | Verify the PMNIS Algo Search results if user check & Un-Check 'Include All References' into Dup search screen")
    @Test(groups = {"ELEM-154389", "Smoke", "V8", "English", "Duplicate Search"})
    public void VerifyPMNISAlgoSearchResultsForCheckUnCheckIncludeAllReferences() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(PMNISAlgoIntakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMNISAlgoCaseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPMNIS01)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMNISAlgoCaseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPMNIS02)).trigger();
    }
}