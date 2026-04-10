package web.Chromium.Intake.duplicate_search;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import domain.web.featuresimpl.api.DeleteEventsByCaseIdAndEventAsReportedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;
import java.util.Map;

public class ELEM_174007_VerifySimpleSearchWithJustPTResultsInDuplicateCase extends NoLoginWebTest {

    private String intakeId;
    private CaseComponentModel caseComponentModel01;
    private CaseComponentModel caseComponentModel02;
    private CaseComponentModel caseComponentModel03;
    private EventComponentModel eventComponentModel01;
    private EventComponentModel eventComponentModel02;
    private EventComponentModel eventComponentModel03;
    private EventComponentModel eventComponentModel04;
    private EventComponentModel eventComponentModel05;
    private EventComponentModel eventComponentModel06;
    Map<String, List<String>> listOfcaseIDAndEventsAsReported;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174007() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-174007-INTAKE01").getINTAKE_ID().get(0));

        String caseNumber01 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE01").getCSR_NUMBER().get(0));
        String caseID01 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE01").getCSR_ID().get(0));
        caseComponentModel01 = CaseComponentModel.builder().caseNumber(caseNumber01).caseId(caseID01).build();

        String caseNumber02 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE02").getCSR_NUMBER().get(0));
        String caseID02 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE02").getCSR_ID().get(0));
        caseComponentModel02 = CaseComponentModel.builder().caseNumber(caseNumber02).caseId(caseID02).build();

        String caseNumber03 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE03").getCSR_NUMBER().get(0));
        String caseID03 = String.valueOf(TestData.csvMap.get("ELEM-174007-CASE03").getCSR_ID().get(0));
        caseComponentModel03 = CaseComponentModel.builder().caseNumber(caseNumber03).caseId(caseID03).build();

        eventComponentModel01 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.BLOOD_CALCIUM_DECREASED)
                .build();
        eventComponentModel02 = EventComponentModel.builder()
                .medDraPT(EventEncodingTerms.BLOOD_CALCIUM_DECREASED)
                .build();

        eventComponentModel03 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.WELTS)
                .build();
        eventComponentModel04 = EventComponentModel.builder()
                .medDraPT(EventEncodingTerms.URTICARIA)
                .build();

        eventComponentModel05 = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.GALLBLADDER_CYST)
                .build();
        eventComponentModel06 = EventComponentModel.builder()
                .medDraPT(EventEncodingTerms.BILIARY_CYST)
                .build();

        listOfcaseIDAndEventsAsReported = Map.of(
                caseID01, List.of(eventComponentModel01.getEventAsReported()),
                caseID02, List.of(eventComponentModel03.getEventAsReported()),
                caseID03, List.of(eventComponentModel05.getEventAsReported()));
    }

    @TmsLinks({@TmsLink("ELEM-174007")})
    @Description("CI | FCCM | Simple Search | Verify the simple search with just Event PT results in Duplicate cases.")
    @Test(groups = {"ELEM-174007", "Smoke", "Formal", "Regression", "V8.2", "English", "Duplicate Search"})
    public void ELEM_174007_VerifySimpleSearchWithOnlyEventAndPTResultsInDuplicateCases() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();

        add(new FillEventInfoOnDuplicateSearchFeature(eventComponentModel02)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseComponentModel01.getCaseNumber())).trigger();

        add(new ExpandSearchResultsAndClearAllOnDuplicateSearchPageFeature()).trigger();
        add(new FillEventInfoOnDuplicateSearchFeature(eventComponentModel04)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseComponentModel02.getCaseNumber())).trigger();

        add(new ExpandSearchResultsAndClearAllOnDuplicateSearchPageFeature()).trigger();
        add(new FillEventInfoOnDuplicateSearchFeature(eventComponentModel06)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseComponentModel03.getCaseNumber())).trigger();
    }


    @AfterMethod(alwaysRun = true)
    public void afterClass_ELEM_174007() {
        add(new DeleteEventsByCaseIdAndEventAsReportedFeature(listOfcaseIDAndEventsAsReported)).trigger();
    }
}