package web.Chromium.fccm.ELEM_171694;

import data.enums.AppUser;
import data.enums.casesubmission.reportscheduler.CaseInitialFU;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.constans.UIStrings.*;

public class ELEM_171694_VerifyPartyNameFieldValueAvailableInDeltaJSON extends NoLoginWebTest {

    private final String partyName1 = "PT-1";
    private final String partyName2 = "PT-2";
    private final String partyName3 = "PT-3";
    private final String partyNamePath1 = "csr_intermediary_reporter[0].party_name.text_en";
    private final String partyNamePath2 = "csr_intermediary_reporter[1].party_name.text_en";
    private final int recordNumber1 = 1;
    private final int rowCount = 4;
    private final String intermediaryReporterSection = Section.INTERMEDIARY_REPORTERS.getValue();
    private final String initialCaseVersion = CaseInitialFU.INITIAL.getCaseVersion();
    private final String followUpCaseVersion = CaseInitialFU.FU1_NEW.getCaseVersion();
    private String partyNameFieldLabel;
    private String intermediaryReporterParty;
    private String caseVersionFieldLabel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171694_VerifyPartyNameFieldValueAvailableInDeltaJSON() {
        partyNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PARTY_NAME__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_DETAILS.getLocalizedLabel();
        intermediaryReporterParty = UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel();
        caseVersionFieldLabel = UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-171694-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-171694-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-171694-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-171694-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171694")})
    @Description("FCCM | Full IVP | In-Active | Intermediary reporter Section | Verify the Party Name field value is available in Delta JSON")
    @Test(groups = {"ELEM-171694", "Formal", "Regression", "English", "V9"})
    public void ELEM_171694_VerifyPartyNameFieldValueAvailableInDeltaJSON() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifySectionNotDisplayedOnCaseCompareScreenFeature(Section.INTERMEDIARY_REPORTERS)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171694", differenceReport.getName());

        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();

        add(new VerifyCountForItemsForSection(intermediaryReporterSection, rowCount)).trigger();

        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, CANADA_TEST_CENTER, caseVersionFieldLabel, initialCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName1)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, CANADA_TEST_CENTER, caseVersionFieldLabel, followUpCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName1)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(intermediaryReporterSection, INTERMEDIARY_REPORTER_DETAILS, CDE_TEST_CENTER, recordNumber1, partyNameFieldLabel, partyName2)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(intermediaryReporterSection, INTERMEDIARY_REPORTER_DETAILS, GSK_TEST_CENTER, recordNumber1, partyNameFieldLabel, partyName3)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171694", summaryReport.getName());

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, partyName1, partyNamePath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, partyName3, partyNamePath2)).trigger();
    }
}