package web.caseintake.intakeitems.ELEM_145159;

import data.enums.AppUser;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import data.sobjectfields.ProductFields;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.io.File;

import static data.constans.UIStrings.APPROVAL_NAME;
import static data.constans.UIStrings.CLINICAL_NAME;
import static data.enums.caseintake.MarketedDrug.WONDER_DRUG_US;
import static data.enums.caseintake.MarketedDrug.WONDER_DRUG_US_COMBO;

public class VerifyThePresenceOfClinicalNameApprovalNameIntoProductSectionUnMatchedDataActiveCaseImpl extends CIBaseWebTest {
    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;
    public static String clinicalNameCase;
    public static String approvalNameCase;
    public static String clinicalNameIntake;
    public static String approvalNameIntake;
    private String productName;
    private String productName2;
    private int columIndex1;
    private int columIndex2;
    private int rowNumber;
    private int rowNumber2;
    private String productSubsectionName;
    private String productSubsectionName2;
    private String clinicalNameField1DeltaJson;
    private String clinicalNameField2DeltaJson;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_145159() {

        clinicalNameCase = "IVP-***-%%%";
        approvalNameCase = "Wonder Drug US";
        clinicalNameIntake = "ABC-001";
        approvalNameIntake = "Wonder Drug US Combo";
        productName = "Product #1";
        productName2 = "Product #2";
        columIndex1 = 1;
        columIndex2 = 2;
        productSubsectionName = "Product Information #1";
        productSubsectionName2 = "Product Information #2";
        rowNumber = 1;
        rowNumber2 = 2;
        clinicalNameField1DeltaJson = "csr_product[0].clinical_name.text_en";
        clinicalNameField2DeltaJson = "csr_product[1].clinical_name.text_en";

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145159-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145159-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145159-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145159-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-145159")})
    @Description("FCCM | Full IVP | Active Case | Verify the presence of 'Clinical Name', 'Approval Name' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-145159", "IVP", "FCCM", "V7.2", "Formal", "Regression"})
    public void VerifyThePresenceOfClinicalNameApprovalNameIntoProductSectionUnMatchedDataActiveCaseImpl() {
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel)).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameCase, columIndex1)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_DRUG_US.getValue(), columIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, CLINICAL_NAME, clinicalNameIntake, columIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, APPROVAL_NAME, WONDER_DRUG_US_COMBO.getValue(), columIndex1)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145159", differenceReport.getName());

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, CLINICAL_NAME, clinicalNameCase, columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, APPROVAL_NAME, WONDER_DRUG_US.getValue(), columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, CLINICAL_NAME, clinicalNameIntake, columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, APPROVAL_NAME, WONDER_DRUG_US_COMBO.getValue(), columIndex2)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber)).triggerWithoutLogin();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber2)).triggerWithoutLogin();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber2)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).triggerWithoutLogin();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new OpenCaseComparisonFeature()).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameCase, columIndex1)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_DRUG_US.getValue(), columIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, CLINICAL_NAME, clinicalNameIntake, columIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, APPROVAL_NAME, WONDER_DRUG_US_COMBO.getValue(), columIndex1)).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(ProductFields.CLINICAL_NAME.getLabel())).triggerWithoutLogin();
        add(new ClickOnToggleButtonForFieldFeature(ProductFields.APPROVAL_NAME.getLabel())).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.APPROVAL_NAME.getLabel())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).triggerWithoutLogin();
        add(new ClickOnToggleButtonForFieldFeature(ProductFields.CLINICAL_NAME.getLabel())).triggerWithoutLogin();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(ProductFields.CLINICAL_NAME.getLabel())).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.APPROVAL_NAME.getLabel())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, CLINICAL_NAME, clinicalNameCase, columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, APPROVAL_NAME, WONDER_DRUG_US.getValue(), columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, CLINICAL_NAME, clinicalNameIntake, columIndex2)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, APPROVAL_NAME, WONDER_DRUG_US_COMBO.getValue(), columIndex2)).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-145159")).triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, clinicalNameField1DeltaJson)).triggerWithoutLogin();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, clinicalNameField2DeltaJson)).triggerWithoutLogin();
    }
}