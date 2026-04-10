package web.Chromium.Intake.duplicate_search.ELEM_155690;

import data.dto.DuplicateSearchReferencesDto;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_155690_CI extends NoLoginWebTest {

    private String intakeId;
    private DuplicateSearchReferencesDto referencesCase01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchReferencesDto referencesCase02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private DuplicateSearchReferencesDto referencesCase03;
    private DuplicateSearchResultsDto duplicateSearchResultsDto03;
    private DuplicateSearchReferencesDto referencesCase04;
    private DuplicateSearchResultsDto duplicateSearchResultsDto04;
    private final String projectIdPatientIdCase01 = "NA / PAT155690";
    private final String projectIdPatientIdCase02 = "PRJ-002 / NA";
    private final String projectIdPatientIdCase04 = "PRJ-002 / PAT155690";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155690() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-155690-INTAKE01").getINTAKE_ID().get(0));

        String caseNumber01 = String.valueOf(TestData.csvMap.get("ELEM-155690-CASE01").getCSR_NUMBER().get(0));
        referencesCase01 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber01)
                .build();
        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber01)
                .projectIdPatientId(projectIdPatientIdCase01)
                .build();

        String caseNumber02 = String.valueOf(TestData.csvMap.get("ELEM-155690-CASE02").getCSR_NUMBER().get(0));
        referencesCase02 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber02)
                .build();
        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber02)
                .projectIdPatientId(projectIdPatientIdCase02)
                .build();

        String caseNumber03 = String.valueOf(TestData.csvMap.get("ELEM-155690-CASE03").getCSR_NUMBER().get(0));
        referencesCase03 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber03)
                .build();
        duplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber03)
                .projectIdPatientId("")
                .build();

        String caseNumber04 = String.valueOf(TestData.csvMap.get("ELEM-155690-CASE04").getCSR_NUMBER().get(0));
        referencesCase04 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber04)
                .build();
        duplicateSearchResultsDto04 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber04)
                .projectIdPatientId(projectIdPatientIdCase04)
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-155690")})
    @Description("Dup Search Result Grid | Full IVP | Simple search | Verify Project ID / Patient ID under Results column header")
    @Test(groups = {"ELEM-155690", "Smoke", "V8", "English", "CI", "Duplicate Search"})
    public void ELEM_155690_CI() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new FillReferencesInfoOnDuplicateSearchFeature(referencesCase01)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();

        add(new ExpandSearchResultsAndClearAllOnDuplicateSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnDuplicateSearchFeature(referencesCase02)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();

        add(new ExpandSearchResultsAndClearAllOnDuplicateSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnDuplicateSearchFeature(referencesCase03)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto03)).trigger();

        add(new ExpandSearchResultsAndClearAllOnDuplicateSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnDuplicateSearchFeature(referencesCase04)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto04)).trigger();


    }
}
