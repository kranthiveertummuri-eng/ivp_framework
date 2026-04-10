package web.Chromium.Intake.duplicate_search.ELEM_154719;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.caseintake.ReferenceType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.duplicatesearch.CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyReferenceTypeDropdownValuesAndSelectOption;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.HashMap;

public class ELEM_154719_VerifyReferenceTypeInDupSearchScreen extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private DuplicateSearchResultsDto DuplicateSearchResultsDto01;
    private DuplicateSearchResultsDto DuplicateSearchResultsDto02;
    private DuplicateSearchResultsDto DuplicateSearchResultsDto03;
    private DuplicateSearchResultsDto DuplicateSearchResultsDto04;
    private DuplicateSearchResultsDto DuplicateSearchResultsDto05;

    public String confidenceScore = "85.71";
    public String matchingCriteria1 = "Pt(Ini,DoB,Sex),Pat id,Cntry,Study";
    public String matchingCriteria2 = "Ref,Pat id,Cntry,Study";

    HashMap<String, Integer> referenceTypeOptions = new HashMap<>();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154719() {
        referenceTypeOptions.put(ReferenceType.ADDITIONAL_STUDY_ID.getValue(),2);
        referenceTypeOptions.put(ReferenceType.CALL_CENTER_NUMBER.getValue(),3);
        referenceTypeOptions.put(ReferenceType.PREVIOUS_PATIENT_ID.getValue(),2);
        referenceTypeOptions.put(ReferenceType.WORLDWIDE_UNIQUE_IDENTIFIER.getValue(),3);


        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-154719-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        DuplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-CASE01").getCSR_NUMBER().get(0)))
                .confidenceScore(confidenceScore)
                .matchingCriteria(matchingCriteria2)
                .build();

        DuplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-CASE02").getCSR_NUMBER().get(0)))
                .confidenceScore(confidenceScore)
                .matchingCriteria(matchingCriteria1)
                .build();

        DuplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-CASE02").getCSR_NUMBER().get(0)))
                .confidenceScore(confidenceScore)
                .matchingCriteria(matchingCriteria2)
                .build();

        DuplicateSearchResultsDto04 = DuplicateSearchResultsDto.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-CASE03").getCSR_NUMBER().get(0)))
                .confidenceScore(confidenceScore)
                .matchingCriteria(matchingCriteria1)
                .build();

        DuplicateSearchResultsDto05 = DuplicateSearchResultsDto.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154719-CASE03").getCSR_NUMBER().get(0)))
                .confidenceScore(confidenceScore)
                .matchingCriteria(matchingCriteria2)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-154719")})
    @Description("Full IVP | FCCM | PMNIS | Verify the Reference Type displays duplicate values from the intake in the Dup Search screen.")
    @Test(groups = {"ELEM-154719","V8", "Chromium", "Sanity", "Formal", "Regression"})
    public void ELEM_154719_VerifyReferenceTypeInDupSearchScreen() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new VerifyReferenceTypeDropdownValuesAndSelectOption(UIStrings.TYPE, referenceTypeOptions, ReferenceType.ADDITIONAL_STUDY_ID.getValue())).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto01)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto02)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto04)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto01)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto03)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto05)).trigger();
    }
}