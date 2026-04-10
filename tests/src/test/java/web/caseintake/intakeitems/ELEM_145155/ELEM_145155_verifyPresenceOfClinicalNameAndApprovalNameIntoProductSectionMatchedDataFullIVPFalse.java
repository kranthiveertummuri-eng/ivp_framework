package web.caseintake.intakeitems.ELEM_145155;

import data.dto.ReportFieldsDto;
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
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER_US;

public class ELEM_145155_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionMatchedDataFullIVPFalse extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145155-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145155-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145155-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145155-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String clinicalNameField = "clinical_name";
    private String approvalNameField = "approval_name";
    private String productName = "Product #1";
    private String productSubsectionName = "Product Information #1";
    private String clinicalNameFieldValue = "WF-52";

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.PARENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());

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

    @TmsLinks({@TmsLink("ELEM-145155")})
    @Description("FCCM | Full IVP-False | Verify the presence of 'Clinical Name' , 'Approval Name' into product section (Matched Data)")
    @Test(groups = {"ELEM-145155", "Formal", "Regression", "V7.2"})
    public void ELEM_145155_verifyPresenceOfClinicalNameAndApprovalNameIntoProductSectionMatchedDataFullIVPFalse() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, clinicalNameFieldValue))
                .add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, APPROVAL_NAME, WONDER_FLOSSER_US.getValue(), WONDER_FLOSSER_US.getValue()))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145155", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto1))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto2))
                .add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber))
                .add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, APPROVAL_NAME, rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, clinicalNameField))
                .add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, approvalNameField))
                .triggerWithoutLogin();
    }
}