package web.Chromium.Intake.case_merge;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.EventsAsReported;
import data.enums.caseintake.PathInJSON;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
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
import java.util.ArrayList;
import java.util.List;

import static data.constans.UIStrings.*;

public class ELEM_158151_VerifyEventFieldsInScreensAndReports extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String eventSubsectionName = EVENT + " #1";
    private String eventInformationnName = EVENT_INFORMATION + " #1";
    private String termHighlightedByReporterLabel;
    private String termHighlightedByReporterValue = YES;
    private String dateEventBecameSeriousLabel;
    private String dateEventBecameSeriousValue = "31-JAN-2019";
    private String dmeOverrideJustificationLabel;
    private String dmeOverrideJustificationValue = "DME Justification";
    private String aesiEventLabel;
    private String aesiEventValue = FALSE;
    private String aesiEventOverrideJustificationLabel;
    private String aesiEventOverrideJustificationValue = "AESI Justification";
    private String iarIrrLabel;
    private String iarIrrValue = FALSE;
    private int rowNumber = 1;
    private String deltaJsonKey = PathInJSON.CSR_REACTION.getPath();
    private ReportFieldsDto dmeOverrideJustificationReportDto;
    private ReportFieldsDto aesiEventReportDto;
    private ReportFieldsDto aesiEventOverrideJustificationReportDto;
    private ReportFieldsDto dateEventBecameSeriousReportDto;
    private ReportFieldsDto termHighlightedByReporterReportDto;
    private ReportFieldsDto iarIrrReportDto;
    private EventComponentModel eventComponentModel;
    List<EventComponentModel> events = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158151() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158151-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158151-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158151-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158151-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        termHighlightedByReporterLabel = UiSheetLabelsFromSnowflake_M_Z.TERM_HIGHLIGHTED_BY_REPORTER__EVENT__EVENT_INFORMATION.getLocalizedLabel();
        aesiEventLabel = UiSheetLabelsFromSnowflake_A_C.AESI_EVENT__EVENT__EVENT_INFORMATION.getLocalizedLabel();
        aesiEventOverrideJustificationLabel = UiSheetLabelsFromSnowflake_A_C.AESI_EVENT_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel();
        dateEventBecameSeriousLabel = UiSheetLabelsFromSnowflake_D_L.DATE_EVENT_BECAME_SERIOUS__EVENT__EVENT_INFORMATION.getLocalizedLabel();
        iarIrrLabel = UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel();
        dmeOverrideJustificationLabel = UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel();

        aesiEventReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(aesiEventLabel)
                .caseValue(String.valueOf(aesiEventValue))
                .intakeValue(String.valueOf(aesiEventValue))
                .build();

        aesiEventOverrideJustificationReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(aesiEventOverrideJustificationLabel)
                .caseValue(aesiEventOverrideJustificationValue)
                .intakeValue(aesiEventOverrideJustificationValue)
                .build();

        termHighlightedByReporterReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(termHighlightedByReporterLabel)
                .caseValue(termHighlightedByReporterValue)
                .intakeValue(termHighlightedByReporterValue)
                .build();

        dateEventBecameSeriousReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(dateEventBecameSeriousLabel)
                .caseValue(dateEventBecameSeriousValue)
                .intakeValue(dateEventBecameSeriousValue)
                .build();

        dmeOverrideJustificationReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(dmeOverrideJustificationLabel)
                .caseValue(dmeOverrideJustificationValue)
                .intakeValue(dmeOverrideJustificationValue)
                .build();

        iarIrrReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationnName)
                .fieldLabel(iarIrrLabel)
                .caseValue(String.valueOf(iarIrrValue))
                .intakeValue(String.valueOf(iarIrrValue))
                .build();

        eventComponentModel = EventComponentModel.builder()
                .eventAsReported(EventsAsReported.RASH.getEventValue())
                .aesiEvent(Boolean.valueOf(aesiEventValue))
                .aesiEventOverrideJustification(aesiEventOverrideJustificationValue)
                .isTermHighlighted(termHighlightedByReporterValue)
                .dmeOverrideJustification(dmeOverrideJustificationValue)
                .iarAndIrr(Boolean.valueOf(iarIrrValue))
                .dateEventBecameSerious("31-Jan-2019")
                .build();

        events.add(eventComponentModel);
    }

    List<String> sectionsToScroll = List.of(Section.STUDY.getValue(),
            Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.EVENTS.getValue());

    @TmsLinks({@TmsLink("ELEM-158151")})
    @Description("FCCM | Full IVP | Active | Matched | Event Section | Verify the fields are available in Case Compare screen, Difference Report and Summary report")
    @Test(groups = {"ELEM-158151", "Sanity", "Regression", "Formal", "V8"})
    public void ELEM_158151() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, termHighlightedByReporterLabel, termHighlightedByReporterValue, termHighlightedByReporterValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, dmeOverrideJustificationLabel, dmeOverrideJustificationValue, dmeOverrideJustificationValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, dateEventBecameSeriousLabel, dateEventBecameSeriousValue, dateEventBecameSeriousValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, aesiEventLabel, aesiEventValue, aesiEventValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, aesiEventOverrideJustificationLabel, aesiEventOverrideJustificationValue, aesiEventOverrideJustificationValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, iarIrrLabel, iarIrrValue, iarIrrValue)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158151", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(termHighlightedByReporterReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, termHighlightedByReporterLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(dateEventBecameSeriousReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, dateEventBecameSeriousLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(dmeOverrideJustificationReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, dmeOverrideJustificationLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(aesiEventReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, aesiEventLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(aesiEventOverrideJustificationReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, aesiEventOverrideJustificationLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(iarIrrReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, iarIrrLabel, rowNumber)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, termHighlightedByReporterLabel, termHighlightedByReporterValue, termHighlightedByReporterValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, dmeOverrideJustificationLabel, dmeOverrideJustificationValue, dmeOverrideJustificationValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, dateEventBecameSeriousLabel, dateEventBecameSeriousValue, dateEventBecameSeriousValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, aesiEventLabel, aesiEventValue, aesiEventValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, aesiEventOverrideJustificationLabel, aesiEventOverrideJustificationValue, aesiEventOverrideJustificationValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, iarIrrLabel, iarIrrValue, iarIrrValue)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.EVENT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(eventSubsectionName)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(termHighlightedByReporterLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(dateEventBecameSeriousLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(dmeOverrideJustificationLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(aesiEventLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(aesiEventOverrideJustificationLabel)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(iarIrrLabel)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new VerifyEventAllFieldsFeature(events)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(termHighlightedByReporterReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(dateEventBecameSeriousReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(dmeOverrideJustificationReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(aesiEventReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(aesiEventOverrideJustificationReportDto)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(iarIrrReportDto)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158151", summaryReport.getName());

        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, termHighlightedByReporterLabel, rowNumber)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, dateEventBecameSeriousLabel, rowNumber)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, dmeOverrideJustificationLabel, rowNumber)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, aesiEventLabel, rowNumber)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, aesiEventOverrideJustificationLabel, rowNumber)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, iarIrrLabel, rowNumber)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, deltaJsonKey)).trigger();

    }
}