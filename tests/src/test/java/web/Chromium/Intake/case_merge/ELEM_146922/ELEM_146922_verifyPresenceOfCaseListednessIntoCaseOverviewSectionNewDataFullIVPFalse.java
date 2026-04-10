package web.Chromium.Intake.case_merge.ELEM_146922;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.Listedness;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.sobjectfields.CaseFields;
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

public class ELEM_146922_verifyPresenceOfCaseListednessIntoCaseOverviewSectionNewDataFullIVPFalse extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146922-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146922-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146922-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146922-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String caseListednessField = "case_listedness.name.text_en";
    private int columIndex1 = 1;

    @TmsLinks({@TmsLink("ELEM-146922")})
    @Description("FCCM | CI Only | Inactive Case | Verify the presence of Case listedness into case overview section.")
    @Test(groups = {"ELEM-146922", "Formal","Sanity", "V7.2"})
    public void ELEM_146922_verifyPresenceOfCaseListednessIntoCaseOverviewSectionNewDataFullIVPFalse() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), CaseFields.CASE_LISTEDNESS.getLabel(), Listedness.LISTED.getValue(), columIndex1))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146922", differenceReport.getName());

        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.CASE_OVERVIEW.getValue(),Section.CASE_OVERVIEW.getValue(),CaseFields.CASE_LISTEDNESS.getLabel(),Listedness.LISTED.getValue(),columIndex1))
                .add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CaseFields.CASE_LISTEDNESS.getLabel(), rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new VerifyToggleButtonSelectedForFieldFeature(CaseFields.CASE_LISTEDNESS.getLabel()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, Listedness.LISTED.getValue(), caseListednessField))
                .triggerWithoutLogin();
    }
}