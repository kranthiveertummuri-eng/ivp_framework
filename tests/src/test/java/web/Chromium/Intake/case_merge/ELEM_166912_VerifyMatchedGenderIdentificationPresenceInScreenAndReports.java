package web.Chromium.Intake.case_merge;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.GenderIdentificationPicklist;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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

public class ELEM_166912_VerifyMatchedGenderIdentificationPresenceInScreenAndReports extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String genderIdentificationLabel;
    List<String> patientExpectedFields;
    private String genderIdentificationIntake = GenderIdentificationPicklist.VALUE_1.getValue();
    private String patientName = Section.PATIENT.getValue() + " #1";
    private String patientInformation = UIStrings.PATIENT_INFORMATION;
    private final String genderIdentificationKey = "csr_patient.gender_identification.name.text_en";
    private int rowNumber1 = 1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166912() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-166912-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-166912-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-166912-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-166912-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        genderIdentificationLabel = UiSheetLabelsFromSnowflake_D_L.GENDER_IDENTIFICATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel();

        patientExpectedFields = List.of(genderIdentificationLabel);
    }


    @TmsLinks({@TmsLink("ELEM-166912")})
    @Description("FCCM | CI Only | Inactive | Unmatched | Patient Section | Verify the field is available in Case Compare screen, Difference Report, Summary report and Delta JSON (Intake side data only)")
    @Test(groups = {"ELEM-166912", "Regression", "Formal", "V8.1"})
    public void ELEM_166912() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PATIENT, patientName, Section.PATIENT.getValue(), patientExpectedFields)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166912", differenceReport.getName());
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientInformation, patientExpectedFields)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, patientExpectedFields, rowNumber1)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PATIENT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(patientName)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(genderIdentificationLabel)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, genderIdentificationIntake, genderIdentificationKey)).trigger();
    }
}