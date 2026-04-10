package web.Chromium.fccm.ELEM_171731;

import data.enums.AppUser;
import data.enums.casesubmission.reportscheduler.CaseInitialFU;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.IntermediaryReporterComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickHotkeyToExpandCollapseSearchResults;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyGridValueForSectionAndColumnFeature;
import domain.web.featuresimpl.caseintake.intermediaryReporters.*;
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
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.constans.UIStrings.*;

public class ELEM_171731_VerifyCaseVersionAvailableInCaseUIAfterMergeWithInitialCaseDEStage extends NoLoginWebTest {

    private final String initialCaseVersion = CaseInitialFU.INITIAL.getCaseVersion();
    private final String intermediaryReporterSection = Section.INTERMEDIARY_REPORTERS.getValue();
    private final String partyNamePath1 = "csr_intermediary_reporter[0].case_version.text_en";
    private final String partyNamePath2 = "csr_intermediary_reporter[1].case_version.text_en";
    private final String partyNamePath3 = "csr_intermediary_reporter[2].case_version.text_en";
    private final int recordNumber1 = 1;
    private final int recordNumber2 = 2;
    private final int rowCount = 3;
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(CANADA_TEST_CENTER)
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel2
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(GSK_TEST_CENTER)
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentEditVerifyModel
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(CANADA_TEST_CENTER)
            .caseVersion(initialCaseVersion)
            .title("Mrs")
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentEditVerifyModel2
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty(GSK_TEST_CENTER)
            .caseVersion(initialCaseVersion)
            .title("Miss")
            .build();
    private final IntermediaryReporterComponentModel intermediaryReporterComponentVerifyDisabledModel
            = IntermediaryReporterComponentModel.builder()
            .caseVersion(initialCaseVersion)
            .build();
    private String caseVersionFieldLabel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171731_VerifyCaseVersionAvailableInCaseUIAfterMergeWithInitialCaseDEStage() {
        caseVersionFieldLabel = UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-171731-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-171731-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-171731-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-171731-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171731")})
    @Description("FCCM | Full IVP | Active | Intermediary reporter Section | Case Version | Verify the Case version is available in Case UI after merge with Initial Case (DE Stage)")
    @Test(groups = {"ELEM-171731", "Formal", "Regression", "English", "V9"})
    public void ELEM_171731_VerifyCaseVersionAvailableInCaseUIAfterMergeWithInitialCaseDEStage() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();

        add(new ClickHotkeyToExpandCollapseSearchResults()).trigger();
        add(new VerifyGridValueForSectionAndColumnFeature(intermediaryReporterSection, intermediaryReporterComponentModel.getIntermediaryReporterParty(), caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new ClickOnEditIntermediaryReporterFromCasePageFeature(intermediaryReporterComponentModel)).trigger();
        add(new EditIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel)).trigger();
        add(new VerifyIntermediaryReporterFieldsDisabledFeature(intermediaryReporterComponentVerifyDisabledModel)).trigger();
        add(new SaveIntermediaryReporterFeature()).trigger();
        add(new VerifyIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel)).trigger();

        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifySectionNotDisplayedOnCaseCompareScreenFeature(Section.INTERMEDIARY_REPORTERS)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171731", differenceReport.getName());
        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();

        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();

        add(new VerifySectionNotDisplayedOnCaseCompareScreenFeature(Section.INTERMEDIARY_REPORTERS)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport2 = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171731", differenceReport2.getName());
        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyCountForItemsForSection(Section.INTERMEDIARY_REPORTERS.getValue(), rowCount)).trigger();

        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(intermediaryReporterSection, INTERMEDIARY_REPORTER_INFORMATION, CANADA_TEST_CENTER, recordNumber1, caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(intermediaryReporterSection, INTERMEDIARY_REPORTER_INFORMATION, CANADA_TEST_CENTER, recordNumber2, caseVersionFieldLabel, initialCaseVersion)).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(intermediaryReporterSection, INTERMEDIARY_REPORTER_INFORMATION, GSK_TEST_CENTER, recordNumber1, caseVersionFieldLabel, initialCaseVersion)).trigger();

        add(new ClickOnEditIntermediaryReporterFromCasePageFeature(intermediaryReporterComponentModel2)).trigger();
        add(new EditIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel2)).trigger();
        add(new VerifyIntermediaryReporterFieldsDisabledFeature(intermediaryReporterComponentVerifyDisabledModel)).trigger();
        add(new SaveIntermediaryReporterFeature()).trigger();
        add(new VerifyIntermediaryReporterFieldsFeature(intermediaryReporterComponentEditVerifyModel2)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new VerifySectionNotDisplayedOnReportFeature(intermediaryReporterSection)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-171731", summaryReport.getName());

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, partyNamePath3)).trigger();
    }
}