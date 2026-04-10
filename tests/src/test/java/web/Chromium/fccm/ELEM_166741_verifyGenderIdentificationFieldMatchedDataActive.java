package web.Chromium.fccm;

import data.constans.UIStrings;
import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.*;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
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
import java.util.List;

public class ELEM_166741_verifyGenderIdentificationFieldMatchedDataActive  extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String genderIdentificationLabel;
    List<String> patientExpectedFields;
    private String genderIdentificationIntake = GenderIdentificationPicklist.VALUE_6.getValue();
    private String patientName = Section.PATIENT.getValue() + " #1";
    private String patientInformation = UIStrings.PATIENT_INFORMATION;
    private final String genderIdentificationKey = "csr_patient.gender_identification.name.text_en";
    private int rowNumber1 = 1;
    private int rowNumber2 = 2;
    private ReportFieldsDto reportFieldsDto;
    private PatientComponentModel patientComponentModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166741() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-166741-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-166741-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-166741-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-166741-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        genderIdentificationLabel = UiSheetLabelsFromSnowflake_D_L.GENDER_IDENTIFICATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel();

        patientExpectedFields = List.of(genderIdentificationLabel);

        reportFieldsDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(patientInformation)
                .fieldLabel(genderIdentificationLabel)
                .caseValue(genderIdentificationIntake)
                .intakeValue(genderIdentificationIntake)
                .build();

        patientComponentModel = PatientComponentModel.builder().genderIdentification(genderIdentificationIntake).build();
    }
    List<String> sectionsToScroll = List.of(
            Section.PATIENT.getValue());

    @TmsLinks({@TmsLink("ELEM-166741")})
    @Description("FCCM | FULL IVP | Active | Matched | Patient Section | Verify the field is available in Case Compare screen, Difference Report and Summary report")
    @Test(groups = {"ELEM-166741", "Regression", "Formal", "V8.1"})
    public void ELEM_166741() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PATIENT, patientName, Section.PATIENT.getValue(), patientExpectedFields)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166741", differenceReport.getName());
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientInformation, patientExpectedFields)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, patientExpectedFields, rowNumber1)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PATIENT, patientName, Section.PATIENT.getValue(), patientExpectedFields)).trigger();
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
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).trigger();
        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166741", summaryReport.getName());
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, genderIdentificationLabel, rowNumber1)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, genderIdentificationKey)).trigger();
    }
}