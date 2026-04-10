package web.Chromium.fccm;

import data.constans.UIStrings;
import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.NF;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientAllFieldsFeature;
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
import java.util.Collections;
import java.util.List;

public class ELEM_154370_verifyRaceNFField extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String raceNFLabel;
    List<String> patientExpectedFields;
    private String raceNFIntake = NF.MASKED.getText();
    private String patientName = Section.PATIENT.getValue() + " #1";
    private String patientInformation = UIStrings.PATIENT_INFORMATION;
    private final String raceNFKey = "csr_patient.race_nf.name.text_en";
    private int rowNumber1 = 1;
    private ReportFieldsDto reportFieldsDto;
    private PatientComponentModel patientComponentModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154370() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-154370-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154370-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-154370-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-154370-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        raceNFLabel = UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)";

        patientExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)");

        reportFieldsDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(patientInformation)
                .fieldLabel(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + " (NF)")
                .caseValue(raceNFIntake)
                .intakeValue(raceNFIntake)
                .build();

        patientComponentModel = PatientComponentModel.builder().raceNullFlavor(raceNFIntake).build();
    }
    List<String> sectionsToScroll = List.of(
            Section.PATIENT.getValue());

    @TmsLinks({@TmsLink("ELEM-154370")})
    @Description("Full IVP | FCCM | Active | Patients and Parents Race Details | Verify the Race details sub-section and NF Field is displayed in CC screen and in the FCCM reports.")
    @Test(groups = {"ELEM-154370", "Regression", "Formal", "V8.1"})
    public void ELEM_154370() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientName, raceNFLabel, raceNFIntake, rowNumber1)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-154370", differenceReport.getName());
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientInformation, raceNFLabel, raceNFIntake, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, raceNFLabel, rowNumber1)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PATIENT.getValue(), patientName, raceNFLabel, raceNFIntake, rowNumber1)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PATIENT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(patientName)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PATIENT, patientName, patientExpectedFields)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyCountForItemsForSection(Section.PATIENT.getValue(), 1)).trigger();
        add(new VerifyPatientAllFieldsFeature(patientComponentModel)).trigger();
        add(new VerifyCountForItemsForSection(Section.ATTACHMENTS.getValue(), 2)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientInformation, raceNFLabel, raceNFIntake, rowNumber1)).trigger();
        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-154370", summaryReport.getName());
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, Collections.singletonList(raceNFLabel), rowNumber1)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());
        System.out.println(deltaJsonResponse.getBody().prettyPrint());
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse,raceNFIntake, raceNFKey)).trigger();
    }
}