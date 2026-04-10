package web.Chromium.Intake.duplicate_search.ELEM_155749;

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

public class ELEM_155749_CI extends NoLoginWebTest {

    private String intakeId;
    private DuplicateSearchReferencesDto referencesCase01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchReferencesDto referencesCase02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private final String organizationInstitution = "ORG1";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155749() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-155749-INTAKE01").getINTAKE_ID().get(0));

        String caseNumber01 = String.valueOf(TestData.csvMap.get("ELEM-155749-CASE01").getCSR_NUMBER().get(0));
        referencesCase01 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber01)
                .build();
        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber01)
                .organizationInstitution("")
                .build();

        String caseNumber02 = String.valueOf(TestData.csvMap.get("ELEM-155749-CASE02").getCSR_NUMBER().get(0));
        referencesCase02 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber02)
                .build();
        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber02)
                .organizationInstitution(organizationInstitution)
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-155749")})
    @Description("Dup Search Result Grid | Full IVP | Simple search | Verify Organization / Institution under Results column header")
    @Test(groups = {"ELEM-155749", "Smoke", "V8", "English", "CI", "Duplicate Search"})
    public void ELEM_155749_CI() {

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


    }
}
