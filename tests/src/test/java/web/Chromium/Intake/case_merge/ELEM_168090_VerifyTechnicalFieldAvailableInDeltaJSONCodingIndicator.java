package web.Chromium.Intake.case_merge;

import data.enums.AppUser;
import data.enums.Color;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.components.RelatedList;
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
import java.util.Map;

import static data.enums.Color.RED;

public class ELEM_168090_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator extends NoLoginWebTest {

    private String parentProductHistoryCodingIndicatorFieldLabel;
    private String patientVaccineHistoryCodingIndicatorFieldLabel;
    private String patientProductHistoryCodingIndicatorFieldLabel;
    private String patientPriorVaccineCodingIndicatorFieldLabel;
    private String productNameAsReportedFieldLabel;
    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final int rowNumber5 = 5;
    private final String patientName1 = "Patient #1";
    private final String codingIndicatorPath1 = "csr_patient.csr_patient_drug_hist[0].product_coding_indicator.name.text_en";
    private final String codingIndicatorPath3 = "csr_patient.csr_patient_vaccine_hist_reaction[0].product_coding_indicator.name.text_en";
    private final String codingIndicatorPath4 = "csr_parent[0].csr_parent_drug_hist[0].product_coding_indicator.name.text_en";
    private final String codingIndicatorFullyEncoded = "Fully Encoded";
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    private List<String> sectionsToScroll;
    private final int columnIndex1 = 1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168090_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        parentProductHistoryCodingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel();
        patientVaccineHistoryCodingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__PATIENT__PATIENTS_VACCINE_HISTORY.getLocalizedLabel();
        patientProductHistoryCodingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel();
        patientPriorVaccineCodingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__PATIENT__PRIOR_VACCINE_RELATED_ADVERSE_EVENTS.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, RED);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);

        sectionsToScroll = List.of(Section.PATIENT.getValue());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-168090-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-168090-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-168090-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-168090-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-168090")})
    @Description("FCCM |CI ONLY |Patient and Parent sections -->Drug | Verify the technical field is available into Delta JSON")
    @Test(groups = {"ELEM-168090", "Formal", "Regression", "English", "V8.1"})
    public void ELEM_168090_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PATIENT, patientName1, RelatedList.PATIENTS_PRODUCTS_HISTORY.getText(), patientProductHistoryCodingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PATIENT, patientName1, RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS__RSMALL.getText(), patientPriorVaccineCodingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PATIENT, patientName1, RelatedList.PATIENTS_VACCINE_HISTORY.getText(), patientVaccineHistoryCodingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PATIENT, patientName1, RelatedList.PARENTS_PRODUCT_HISTORY.getText(), parentProductHistoryCodingIndicatorFieldLabel)).trigger();
        add(new VerifyFooterRowsColorsFeature(Section.PATIENT, ccExpectedProductsFooterColors)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(RelatedList.PATIENTS_PRODUCTS_HISTORY.getText(), patientProductHistoryCodingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS__RSMALL.getText(), patientPriorVaccineCodingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(RelatedList.PATIENTS_VACCINE_HISTORY.getText(), patientVaccineHistoryCodingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(RelatedList.PARENTS_PRODUCT_HISTORY__TILTED_APOSTROPHE.getText(), parentProductHistoryCodingIndicatorFieldLabel, columnIndex1)).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-168090", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber5)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new ExpandSectionOnCaseCompareFeature(Section.PATIENT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(patientName1)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PATIENT.getValue())).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PARENT.getValue())).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, codingIndicatorFullyEncoded, codingIndicatorPath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, codingIndicatorFullyEncoded, codingIndicatorPath3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, codingIndicatorFullyEncoded, codingIndicatorPath4)).trigger();
    }
}