package web.Chromium.Intake.case_merge;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.Justification;
import data.picklists.NF;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterAllFieldsFullViewFeature;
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
import java.util.List;

import static data.constans.UIStrings.*;

public class ELEM_158110_VerifyNullFlavorFieldsForPatientAndReporter extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private ReportFieldsDto patientRaceReportDto;
    private ReportFieldsDto patientEthnicReportDto;
    private ReportFieldsDto reporter1EmailAddressReportDto;
    private ReportFieldsDto reporter2EmailAddressReportDto;
    private ReportersComponentModel reportersComponentModel;
    private PatientComponentModel patientComponentModel;
    private String reporterSubsectionName = "Reporter #1";
    private String reporterSubsection2Name = "Reporter #2";
    private String patientSubsectionName = "Patient #1";
    private String patientInformationName = PATIENT_INFORMATION;
    private String ethnicityNFLabel;
    private String ethnicityNFCaseValue = NF.MASKED.getText();
    private String ethnicityNFIntakeValue = NF.UNK.getText();
    private String raceNFLabel;
    private String raceNFCaseValue = NF.UNK.getText();
    private String raceNFIntakeValue = NF.MASKED.getText();
    private String emailAddressNFLabel;
    private String emailAddressNFCaseValue = NF.ASKU.getText();
    private String emailAddressNFIntakeValue = NF.MASKED.getText();
    private int rowNumber1 = 1;
    private int rowNumber2 = 2;
    private String emailAddressNFDeltaJsonKey = "csr_reporter[0].email_address_nf.name.text_en";
    private String patientRaceNFDeltaJsonKey = "csr_patient.race_nf.name.text_en";
    private String patientEthnicityNFDeltaJsonKey = "csr_patient.ethnic_group_nf.name.text_en";
    private String reporterInitialFirstAndLastName = "Mr Daniel  Robert";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158110() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158110-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158110-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158110-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158110-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        ethnicityNFLabel = UiSheetLabelsFromSnowflake_D_L.ETHNICITY__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)";
        raceNFLabel = UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)";
        emailAddressNFLabel = UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)";

        patientRaceReportDto = ReportFieldsDto.builder()
                .section(Section.PATIENT.getValue())
                .subsection(patientInformationName)
                .fieldLabel(raceNFLabel)
                .caseValue(raceNFCaseValue)
                .intakeValue(raceNFIntakeValue)
                .build();

        patientEthnicReportDto = ReportFieldsDto.builder()
                .section(Section.PATIENT.getValue())
                .subsection(patientInformationName)
                .fieldLabel(ethnicityNFLabel)
                .caseValue(ethnicityNFCaseValue)
                .intakeValue(ethnicityNFIntakeValue)
                .build();

        reporter1EmailAddressReportDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(emailAddressNFLabel)
                .caseValue(emailAddressNFCaseValue)
                .build();

        reporter2EmailAddressReportDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsection2Name)
                .fieldLabel(emailAddressNFLabel)
                .intakeValue(MASKED)
                .build();

        reportersComponentModel = ReportersComponentModel.builder().initialFirstNameAndLastName(reporterInitialFirstAndLastName).emailAddressNullFlavor(MASKED).build();
        patientComponentModel = PatientComponentModel.builder().ethnicityNullFlavor(ethnicityNFIntakeValue).raceNullFlavor(raceNFIntakeValue).build();
    }

    List<String> sectionsToScroll = List.of(Section.STUDY.getValue(),
            Section.REPORTER.getValue(),
            Section.PATIENT.getValue());

    @TmsLinks({@TmsLink("ELEM-158110")})
    @Description("FCCM | Full IVP | Active | Un-Matched | Patient & Reporter Section | Verify the fields are available in Case Compare screen, Difference Report and Summary report")
    @Test(groups = {"ELEM-158110", "Sanity", "Regression", "Formal", "V8"})
    public void ELEM_158110() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, raceNFLabel, raceNFCaseValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, raceNFLabel, raceNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, ethnicityNFLabel, ethnicityNFCaseValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, ethnicityNFLabel, ethnicityNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, emailAddressNFLabel, emailAddressNFCaseValue, rowNumber1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsection2Name, emailAddressNFLabel, emailAddressNFIntakeValue, rowNumber1)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158110", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.REPORTER.getValue(), reporterSubsectionName, emailAddressNFLabel, emailAddressNFCaseValue, rowNumber1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.REPORTER.getValue(), reporterSubsection2Name, emailAddressNFLabel, emailAddressNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, emailAddressNFLabel, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, emailAddressNFLabel, rowNumber2)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(patientRaceReportDto)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, raceNFLabel, rowNumber1)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(patientEthnicReportDto)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ethnicityNFLabel, rowNumber1)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, raceNFLabel, raceNFCaseValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, raceNFLabel, raceNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, ethnicityNFLabel, ethnicityNFCaseValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientSubsectionName, ethnicityNFLabel, ethnicityNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, emailAddressNFLabel, emailAddressNFCaseValue, rowNumber1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsection2Name, emailAddressNFLabel, emailAddressNFIntakeValue, rowNumber1)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.REPORTER.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(reporterSubsectionName)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(emailAddressNFLabel)).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(reporterSubsection2Name)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(emailAddressNFLabel)).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PATIENT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(patientSubsectionName)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(raceNFLabel)).trigger();
        add(new ClickOnToggleButtonForFieldFeature(raceNFLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(ethnicityNFLabel)).trigger();
        add(new ClickOnToggleButtonForFieldFeature(ethnicityNFLabel)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new VerifyReporterAllFieldsFullViewFeature(reportersComponentModel)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModel)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.REPORTER.getValue(), reporterSubsectionName, emailAddressNFLabel, emailAddressNFCaseValue, rowNumber1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.REPORTER.getValue(), reporterSubsection2Name, emailAddressNFLabel, emailAddressNFIntakeValue, rowNumber1)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(patientRaceReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(patientEthnicReportDto)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158110", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, emailAddressNFLabel, C, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, emailAddressNFLabel, I, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, patientRaceReportDto.getFieldLabel(), I, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, patientEthnicReportDto.getFieldLabel(), I,rowNumber1)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        System.out.println(deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, raceNFIntakeValue, patientRaceNFDeltaJsonKey)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, ethnicityNFIntakeValue, patientEthnicityNFDeltaJsonKey)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, emailAddressNFIntakeValue, emailAddressNFDeltaJsonKey)).trigger();
    }
}