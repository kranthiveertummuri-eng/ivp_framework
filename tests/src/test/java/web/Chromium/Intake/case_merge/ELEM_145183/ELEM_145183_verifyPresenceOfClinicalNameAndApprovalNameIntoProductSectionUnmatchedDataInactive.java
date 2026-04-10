package web.Chromium.Intake.case_merge.ELEM_145183;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.APPROVAL_NAME;
import static data.constans.UIStrings.CLINICAL_NAME;
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER;
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER_US;

public class ELEM_145183_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionUnmatchedDataInactive extends NoLoginWebTest {

    private int rowNumber = 1;
    private int rowNumber2 = 2;
    private String clinicalNameField = "csr_product[0].clinical_name.text_en";
    private String approvalNameField = "csr_product[0].approval_name";
    private String productName = "Product #1";
    private String productName2 = "Product #2";
    private String productSubsectionName = "Product Information #1";
    private String productSubsectionName2 = "Product Information #2";
    private String clinicalNameFieldValue = "WF-52";
    private String clinicalNameFieldValue2 = "WF-50";
    private int columIndex1 = 1;
    private int columIndex2 = 2;

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.PARENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145183-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145183-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145183-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145183-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_US)
            .approvalName(WONDER_FLOSSER_US.getValue())
            .clinicalName(clinicalNameFieldValue)
            .build();

    private ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG)
            .approvalName(WONDER_FLOSSER.getValue())
            .clinicalName(clinicalNameFieldValue2)
            .build();

    @TmsLinks({@TmsLink("ELEM-145183")})
    @Description("FCCM | Full IVP | In-Active Case | Verify the presence of 'Clinical Name' and 'Approval Name' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-145183", "Smoke", "V7.2"})
    public void ELEM_145183_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionUnmatchedDataInactive() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, columIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, CLINICAL_NAME, clinicalNameFieldValue2, columIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, APPROVAL_NAME, WONDER_FLOSSER.getValue(), columIndex1)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145183", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, CLINICAL_NAME, clinicalNameFieldValue, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, CLINICAL_NAME, clinicalNameFieldValue2, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, APPROVAL_NAME, WONDER_FLOSSER.getValue(), columIndex1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber2)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue())).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue())).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product1ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product2ModelForCase))).trigger();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, CLINICAL_NAME, clinicalNameFieldValue, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, CLINICAL_NAME, clinicalNameFieldValue2, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, APPROVAL_NAME, WONDER_FLOSSER.getValue(), columIndex1)).trigger();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-145183")).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, clinicalNameFieldValue2, clinicalNameField)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, WONDER_FLOSSER.getValue(), approvalNameField)).trigger();
    }
}