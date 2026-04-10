package web.caseintake.intakeitems.ELEM_144566;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import data.sobjectfields.CaseFields;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseOverviewFieldsFeature;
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
import utils.wsc.api_query.CaseQuery;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

public class ELEM_144566_verifyPresenceOfCaseListednessIntoCaseOverviewSectionUnmatchedDataInactive extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-144566-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-144566-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-144566-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-144566-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private final ReportFieldsDto reportFieldsDto = ReportFieldsDto.builder()
            .section(Section.CASE_OVERVIEW.getValue())
            .subsection(Section.CASE_OVERVIEW.getValue())
            .fieldLabel(CaseFields.CASE_LISTEDNESS.getLabel())
            .caseValue(Listedness.LISTED.getValue())
            .intakeValue(Listedness.UNASSESSED.getValue())
            .build();

    private CaseComponentModel caseOverviewModel = CaseComponentModel.builder()
            .caseListedness(Listedness.UNASSESSED.getValue())
            .build();

    private int rowNumber = 1;
    private String caseListednessField = "case_listedness.name.text_en";
    private int columIndex1 = 1;
    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-144566")})
    @Description("FCCM | Full IVP | In-Active Case | Verify the presence of Case listedness into case overview section (Un Matched Data)")
    @Test(groups = {"ELEM-144566", "Formal", "V7.2"})
    public void ELEM_144566_verifyPresenceOfCaseListednessIntoCaseOverviewSectionUnmatchedDataInactive() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), CaseFields.CASE_LISTEDNESS.getLabel(), Listedness.LISTED.getValue(), columIndex1))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue(), Section.CASE_OVERVIEW.getValue(), CaseFields.CASE_LISTEDNESS.getLabel(), Listedness.UNASSESSED.getValue(), columIndex1))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-144566", differenceReport.getName());

        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CaseFields.CASE_LISTEDNESS.getLabel(), rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue()))
                .add(new ClickOnToggleButtonForFieldFeature(CaseFields.CASE_LISTEDNESS.getLabel()))
                .add(new VerifyToggleButtonSelectedForFieldFeature(CaseFields.CASE_LISTEDNESS.getLabel()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId))
                .add(new VerifyFollowUpCreatedNotificationFeature())
                .add(new VerifyCaseOverviewFieldsFeature(List.of(caseOverviewModel)))
                .add(new ClickOnDocumentNameAndSwitchToSecondTabFeature())
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-144566"))
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, Listedness.UNASSESSED.getValue(), caseListednessField))
                .triggerWithoutLogin();
    }
}