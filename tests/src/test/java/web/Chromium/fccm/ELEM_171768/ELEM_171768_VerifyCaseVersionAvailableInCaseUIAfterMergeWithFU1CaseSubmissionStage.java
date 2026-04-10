package web.Chromium.fccm.ELEM_171768;

import data.enums.AppUser;
import data.enums.casesubmission.reportscheduler.CaseInitialFU;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.IntermediaryReporterComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnEditButtonForRecordUnderSectionWithValuesInTwoColumnsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyGridEditButtonDisabledForSectionWithValuesInTwoColumnsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyGridRowDisplayedForSectionWithValuesInTwoColumnsFeature;
import domain.web.featuresimpl.caseintake.intermediaryReporters.EditIntermediaryReporterFieldsFeature;
import domain.web.featuresimpl.caseintake.intermediaryReporters.SaveIntermediaryReporterFeature;
import domain.web.featuresimpl.caseintake.intermediaryReporters.VerifyIntermediaryReporterFieldsDisabledFeature;
import domain.web.featuresimpl.caseintake.intermediaryReporters.VerifyIntermediaryReporterFieldsFeature;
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

public class ELEM_171768_VerifyCaseVersionAvailableInCaseUIAfterMergeWithFU1CaseSubmissionStage extends NoLoginWebTest {

    private final String partyName1 = "PT-1";
    private final String partyName2 = "PT-2";
    private final String partyName3 = "PT-3";
    private final String initialCaseVersion = CaseInitialFU.INITIAL.getCaseVersion();
    private final String followUpCaseVersion = CaseInitialFU.FU1_NEW.getCaseVersion();
    private final String intermediaryReporterSection = Section.INTERMEDIARY_REPORTERS.getValue();
    private final String partyNamePath1 = "csr_intermediary_reporter[0].case_version.text_en";
    private final String partyNamePath2 = "csr_intermediary_reporter[1].case_version.text_en";
    private final String partyNamePath3 = "csr_intermediary_reporter[2].case_version.text_en";
    private final String partyNamePath4 = "csr_intermediary_reporter[3].case_version.text_en";
    private final int rowCount = 4;
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(CANADA_TEST_CENTER)
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel2
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(CDE_TEST_CENTER)
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel3
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(GSK_TEST_CENTER)
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentEditVerifyModel
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(CANADA_TEST_CENTER)
            .caseVersion(followUpCaseVersion)
            .title("Miss")
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentEditVerifyModel2
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(GSK_TEST_CENTER)
            .caseVersion(followUpCaseVersion)
            .title("Miss")
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentVerifyDisabledModel
            = IntermediaryReporterComponentModel.builder()
            .caseVersion(initialCaseVersion)
            .build();
    private String caseVersionFieldLabel;
    private String partyNameFieldLabel;
    private String intermediaryReporterParty;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171768_VerifyCaseVersionAvailableInCaseUIAfterMergeWithFU1CaseSubmissionStage() {
        caseVersionFieldLabel = UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel();
        partyNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PARTY_NAME__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_DETAILS.getLocalizedLabel();
        intermediaryReporterParty = UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-171768-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-171768-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-171768-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-171768-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171768")})
    @Description("FCCM | Full IVP | In-Active | Intermediary reporter Section | Case Version | Verify the Case version is available in Case UI after merge with FU1 Case (Submission Stage)")
    @Test(groups = {"ELEM-171768", "Formal", "Regression", "Submission", "English", "V9"})
    public void ELEM_171768_VerifyCaseVersionAvailableInCaseUIAfterMergeWithFU1CaseSubmissionStage() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifySectionNotDisplayedOnCaseCompareScreenFeature(Section.INTERMEDIARY_REPORTERS)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171768", differenceReport.getName());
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

        add(new VerifyGridRowDisplayedForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new VerifyGridRowDisplayedForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion)).trigger();
        add(new VerifyGridRowDisplayedForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel2.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new VerifyGridRowDisplayedForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel3.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion)).trigger();

        add(new ClickOnEditButtonForRecordUnderSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion)).trigger();
        add(new EditIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel)).trigger();
        add(new VerifyIntermediaryReporterFieldsDisabledFeature(intermediaryReporterComponentVerifyDisabledModel)).trigger();
        add(new SaveIntermediaryReporterFeature()).trigger();
        add(new VerifyIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel)).trigger();

        add(new ClickOnEditButtonForRecordUnderSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel3.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion)).trigger();
        add(new EditIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel2)).trigger();
        add(new VerifyIntermediaryReporterFieldsDisabledFeature(intermediaryReporterComponentVerifyDisabledModel)).trigger();
        add(new SaveIntermediaryReporterFeature()).trigger();
        add(new VerifyIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel2)).trigger();

        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName1)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName1)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel2.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName2)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel3.getIntermediaryReporterParty(), caseVersionFieldLabel, followUpCaseVersion, INTERMEDIARY_REPORTER_DETAILS, partyNameFieldLabel, partyName3)).trigger();

        add(new VerifyGridEditButtonDisabledForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new VerifyGridEditButtonDisabledForSectionWithValuesInTwoColumnsFeature(intermediaryReporterSection, intermediaryReporterParty, intermediaryReporterComponentModel2.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171768", summaryReport.getName());

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath3)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath4)).trigger();
    }
}