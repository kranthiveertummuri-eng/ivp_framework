package web.Chromium.fccm;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.PathInJSON;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.HospitalizationComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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

import static data.constans.UIStrings.*;

public class ELEM_158652_VerifyEventPIIFieldsInCCScreensAndReportsForNonUser extends NoLoginWebTest {
    IntakeComponentModel intakeModel;
    CaseComponentModel caseModel;
    String eventSubsectionName = EVENT + " #1";
    String eventInformationName = EVENT_INFORMATION + " #1";
    String hospitalNameLabel;
    String hospitalNameValue = "Florida State Hospital";
    int rowNumber = 1;
    String deltaJsonKey = PathInJSON.CSR_REACTION.getPath();
    ReportFieldsDto hospitalNameReportDto;
    HospitalizationComponentModel hospitalizationComponentModel;
    List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158652() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158652-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158652-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158652-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158652-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        hospitalNameLabel = UiSheetLabelsFromSnowflake_D_L.HOSPITAL_NAME__EVENT__HOSPITALIZATION.getLocalizedLabel();

        hospitalNameReportDto = ReportFieldsDto.builder()
                .section(Section.EVENTS.getValue())
                .subsection(eventInformationName)
                .fieldLabel(hospitalNameLabel)
                .caseValue(hospitalNameValue)
                .intakeValue(hospitalNameValue)
                .build();

        hospitalizationComponentModel = HospitalizationComponentModel.builder()
                .hospitalName(hospitalNameValue)
                .build();
        sectionsToScroll = List.of(Section.EVENTS.getValue());
    }

    @TmsLinks({@TmsLink("ELEM-158652")})
    @Description("CI Only | PII User | Event | Verify whether the PII protected fields display its data in the CC screen and Difference report as the user is PII user.")
    @Test(groups = {"ELEM-158652", "Regression", "Formal", "", "CIOnly", "V8"})
    public void ELEM_158652_VerifyEventPIIFieldsInScreensAndReportsForNonUser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventSubsectionName, hospitalNameLabel, hospitalNameValue, hospitalNameValue)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158652", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(hospitalNameReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, hospitalNameLabel, rowNumber)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, deltaJsonKey)).trigger();
    }
}