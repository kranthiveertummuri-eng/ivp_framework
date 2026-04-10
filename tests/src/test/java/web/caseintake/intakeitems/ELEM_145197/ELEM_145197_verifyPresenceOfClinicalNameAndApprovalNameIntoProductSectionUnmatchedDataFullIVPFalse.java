package web.caseintake.intakeitems.ELEM_145197;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.chromium.*;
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
import java.util.List;

import static data.constans.UIStrings.APPROVAL_NAME;
import static data.constans.UIStrings.CLINICAL_NAME;
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER;
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER_US;

public class ELEM_145197_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionUnmatchedDataFullIVPFalse extends CIBaseWebTest {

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

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(), Section.PATIENT.getValue(), Section.PARENT.getValue(), Section.EVENTS.getValue(), Section.PRODUCT.getValue());

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder().caseId(String.valueOf(TestData.csvMap.get("ELEM-145197-CASE01").getCSR_ID().get(0))).caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145197-CASE01").getCSR_NUMBER().get(0))).build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder().intakeId(String.valueOf(TestData.csvMap.get("ELEM-145197-INTAKE01").getINTAKE_ID().get(0))).intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145197-INTAKE01").getINTAKE_NUMBER().get(0))).build();
    }

    @TmsLinks({@TmsLink("ELEM-145197")})
    @Description("FCCM | Full IVP-False | Verify the presence of 'Clinical Name' and 'Approval Name' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-145197", "Formal", "Regression", "V7.2"})
    public void ELEM_145197_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionUnmatchedDataFullIVPFalse() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, columIndex1))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), columIndex1))
                .add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, CLINICAL_NAME, clinicalNameFieldValue2, columIndex1))
                .add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, APPROVAL_NAME, WONDER_FLOSSER.getValue(), columIndex1))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145197", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, CLINICAL_NAME, clinicalNameFieldValue, columIndex2))
                .add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), columIndex2))
                .add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, CLINICAL_NAME, clinicalNameFieldValue2, columIndex2))
                .add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, APPROVAL_NAME, WONDER_FLOSSER.getValue(), columIndex2))
                .add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber))
                .add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber))
                .add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber2))
                .add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber2))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName2))
                .add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, clinicalNameFieldValue2, clinicalNameField))
                .add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, WONDER_FLOSSER.getValue(), approvalNameField)).triggerWithoutLogin();
    }
}