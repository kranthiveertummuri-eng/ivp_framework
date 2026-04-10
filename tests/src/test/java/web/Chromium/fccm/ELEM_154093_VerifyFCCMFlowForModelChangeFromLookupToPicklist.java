package web.Chromium.fccm;

import data.enums.AppUser;
import data.enums.Color;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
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
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;
import java.util.Map;

import static data.enums.Color.GREEN;
import static data.enums.Color.RED;

public class ELEM_154093_VerifyFCCMFlowForModelChangeFromLookupToPicklist extends NoLoginWebTest {
    private final int rowNumber1 = 1;
    private final String studyArmName1  = RelatedList.STUDY_ARMS.getText() +" #1";
    private final String csrVersionName2 = RelatedList.CSR_VERSION.getText() + " #2";
    private final String productDeviceCode = RelatedList.PRODUCT_DEVICE_CODES.getText() + " #1";
    private final String productName1 = Section.PRODUCT.getValue() + " #1";
    private final String csrVersionTypeCode = "csr_version[0].type.code";
    private final String csrVersionTypeCodeValue = VersionTypeSnowflake.AMENDMENT.getCode();
    private final String csrVersionAmendmentReason = "csr_version[0].amendment_reason.code";
    private final String csrVersionAmendmentReasonValue = "Other";
    private final String csrVersionAmendmentReasonOther = "csr_version[0].amendment_reason_other.text_en";
    private final String csrVersionAmendmentReasonOtherValue = "Sprint execution";
    private final String armBlindingType = "csr_study.csr_study_arm[0].arm_blinding_type.code";
    private final String armBlindingTypeValue = BlindingTypeSnowflake.DOUBLE_BLINDED.getCode();
    private final String productDeviceCoding = "csr_product[0].csr_product_device_coding[0].device_coding_field.code";
    private final String productDeviceCodingValue = "investigator_eval_conc_central";
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    List<String> codingIndicator;
    private String whoDrugFieldLabel;
    private String amendmentFieldPart1;
    private String amendmentFieldPart2;
    private String productNameAsReportedFieldLabel;
    private List<String> sectionsToScroll;
    List<String> initialFollowUpExpectedFields;
    List<String> studyExpectedFields;
    List<String> productExpectedFieldsExpectedFields;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154093_VerifyTechnicalFieldAvailableInDeltaJSONWHODrugCode() {

        whoDrugFieldLabel = UiSheetLabelsFromSnowflake_M_Z.WHO_DRUG_CODE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, RED, 2, RED, 3, GREEN, 4, GREEN);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);
        codingIndicator = List.of(whoDrugFieldLabel);

        sectionsToScroll = List.of(Section.STUDY.getValue(),
                Section.REPORTER.getValue(),
                Section.PATIENT.getValue(),
                Section.EVENTS.getValue(),
                Section.PRODUCT.getValue());

        studyExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_A_C.BLINDING_TYPE__CASE_OVERVIEW__STUDY_ARMS.getLocalizedLabel());

        initialFollowUpExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_M_Z.VERSION_TYPE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REASON_FOR_AMENDMENT_OR_NULLIFICATION__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel());

        productExpectedFieldsExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_D_L.DEVICE_CODING_FIELD__DEVICE__PRODUCT_DEVICE_CODES.getLocalizedLabel());

        amendmentFieldPart1 = "Other Reason for Amendment or ";
        amendmentFieldPart2 = "Nullification";

    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-154093-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-154093-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-154093-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-154093-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-154093")})
    @Description("Full IVP | FCCM | Inactive | Verify the FCCM flow is not broken when few fields data model is updated from Lookup to Picklist")
    @Test(groups = {"ELEM-154093", "Formal", "Regression", "English", "V8"})
    public void ELEM_154093_VerifyTechnicalFieldAvailableInDeltaJSONWHODrugCode() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(studyArmName1, UiSheetLabelsFromSnowflake_A_C.BLINDING_TYPE__CASE_OVERVIEW__STUDY_ARMS.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(csrVersionName2, UiSheetLabelsFromSnowflake_M_Z.VERSION_TYPE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(csrVersionName2, UiSheetLabelsFromSnowflake_M_Z.REASON_FOR_AMENDMENT_OR_NULLIFICATION__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel())).trigger();
        add(new VerifyNewFieldLabelTwoLinedAreDisplayedFeature(Section.CASE_OVERVIEW, Section.CASE_OVERVIEW.getValue(), csrVersionName2, amendmentFieldPart1, amendmentFieldPart2)).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName1)).trigger();
        add(new VerifyNewFieldLabelIsDisplayedFeature(productDeviceCode, UiSheetLabelsFromSnowflake_D_L.DEVICE_CODING_FIELD__DEVICE__PRODUCT_DEVICE_CODES.getLocalizedLabel())).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-154093", differenceReport.getName());

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, initialFollowUpExpectedFields, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, studyExpectedFields, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productExpectedFieldsExpectedFields, rowNumber1)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName())).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-154093", summaryReport.getName());

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, csrVersionTypeCodeValue , csrVersionTypeCode)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, csrVersionAmendmentReasonValue, csrVersionAmendmentReason)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, csrVersionAmendmentReasonOtherValue, csrVersionAmendmentReasonOther)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productDeviceCodingValue, productDeviceCoding)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, armBlindingTypeValue, armBlindingType)).trigger();
    }
}