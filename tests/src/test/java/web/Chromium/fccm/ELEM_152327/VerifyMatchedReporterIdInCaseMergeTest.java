package web.Chromium.fccm.ELEM_152327;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.chromium.*;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.io.File;

public class VerifyMatchedReporterIdInCaseMergeTest extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152327-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152327-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-152327-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-152327-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private final String reporterName1 = "Reporter #1";
    private final String reporterIDField = "csr_reporter[0].reporter_id";

    private int record1 = 1;

    private int columnIndex1 = 1;

    private final ReportersComponentModel reporter1 = ReportersComponentModel.builder()
            .firstName("John")
            .lastName("Mennon")
            .build();

    private final ReportersComponentModel reporter2 = ReportersComponentModel.builder()
            .firstName("John")
            .lastName("Mennon")
            .reporterId("ID 123456")
            .build();

    @TmsLinks({@TmsLink("ELEM-152327")})
    @Description("FCCM | CI Only | Reporter --> 'Reporter Id' | Matched Reporter | New 'Reporter Id' (Green)")
    @Test(groups = {"ELEM-152327", "Smoke", "V8", "Chromium"})
    public void verifyMatchedReporterIdInCaseMergeTest() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterName1, UiSheetLabelsFromSnowflake_M_Z.REPORTER_ID__REPORTER__NA.getLocalizedLabel(), StringUtils.EMPTY, columnIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterName1, UiSheetLabelsFromSnowflake_M_Z.REPORTER_ID__REPORTER__NA.getLocalizedLabel(), reporter2.getReporterId(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterName1, UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel(), reporter1.getFirstName(), reporter2.getFirstName())).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterName1, UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel(), reporter1.getLastName(), reporter2.getLastName())).triggerWithoutLogin();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-152327", differenceReport.getName());

        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport,UIStrings.REPORTER_ID, record1)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(reporterName1, UIStrings.REPORTER_ID, columnIndex1, reporter2.getReporterId())).triggerWithoutLogin();

        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.REPORTER.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(reporterName1)).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(UiSheetLabelsFromSnowflake_M_Z.REPORTER_ID__REPORTER__NA.getLocalizedLabel())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse,  reporter2.getReporterId(), reporterIDField)).triggerWithoutLogin();
    }
}