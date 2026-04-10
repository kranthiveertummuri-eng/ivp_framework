package web.caseintake.intakeitems.ELEM_145149;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.chromium.*;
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
import web.caseintake.CIBaseWebTest;

import java.io.File;

import static data.constans.UIStrings.APPROVAL_NAME;
import static data.constans.UIStrings.CLINICAL_NAME;
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER_US;

public class ELEM_145149_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionMatchedDataActive extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145149-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145149-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145149-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145149-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String clinicalNameField = "clinical_name";
    private String approvalNameField = "approval_name";
    private String productName = "Product #1";
    private String productSubsectionName = "Product Information #1";
    private String clinicalNameFieldValue = "WF-52";

    private final ReportFieldsDto reportFieldsDto1 = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(CLINICAL_NAME)
            .caseValue(clinicalNameFieldValue)
            .intakeValue(clinicalNameFieldValue)
            .build();

    private final ReportFieldsDto reportFieldsDto2 = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(APPROVAL_NAME)
            .caseValue(WONDER_FLOSSER_US.getValue())
            .intakeValue(WONDER_FLOSSER_US.getValue())
            .build();

    @TmsLinks({@TmsLink("ELEM-145149")})
    @Description("FCCM | Full IVP | Active Case | Verify the presence of 'Clinical Name' and 'Approval Name' into product section (Matched Data)")
    @Test(groups = {"ELEM-145149", "Regression", "V7.2"})
    public void ELEM_145149_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionMatchedDataActive() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, clinicalNameFieldValue)).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), WONDER_FLOSSER_US.getValue())).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145149", differenceReport.getName());

        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto1)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto2)).triggerWithoutLogin();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber)).triggerWithoutLogin();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).triggerWithoutLogin();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new OpenCaseComparisonFeature()).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, clinicalNameFieldValue)).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), WONDER_FLOSSER_US.getValue())).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto1)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto2)).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-145149")).triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, clinicalNameField)).triggerWithoutLogin();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, approvalNameField)).triggerWithoutLogin();
    }
}