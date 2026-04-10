package web.caseintake.intakeitems.ELEM_122323;


import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import synapsert.models.TestArtifactsCollection;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.PRIMARY_SOURCE_INFORMATION;
import static data.constans.UIStrings.REPORTER_INFORMATION;

public class ELEM_122323_VerifyBooleanFieldsForReporterSectionAndSubsectionActiveCase extends CIBaseWebTest {
    private String reporter1Name;
    private String reporterSectionName;
    private String reporterSubsectionName;
    List<String> reporterCCExpectedFields;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_139253() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        reporter1Name = LocalizationUtils.translate(Section.REPORTER.getValue()) + " #1";
        reporterSectionName = LocalizationUtils.translate(REPORTER_INFORMATION);
        reporterSubsectionName = LocalizationUtils.translate(PRIMARY_SOURCE_INFORMATION);

        reporterCCExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.PRIMARY_REPORTER__REPORTER__NA.getLocalizedLabel(),
        UiSheetLabelsFromSnowflake_M_Z.PROTECT_CONFIDENTIALITY__REPORTER__NA.getLocalizedLabel());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-122323-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-122323-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-122323-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-122323-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-122323")})
    @Description("Full IVP Mode - True| Active| FCCM Japan| Verify Boolean fields for Reporter section and subsection on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-122323", "Smoke", "V7", "Japan", "FCCM"})
    public void ELEM_122323_VerifyBooleanFieldsForReporterSectionAndSubsectionActiveCase() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.REPORTER, reporter1Name, reporterCCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-122323", differenceReport.getName());
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(reporterSectionName, reporterSubsectionName + " #1", reporterCCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();

        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).triggerWithoutLogin();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new OpenCaseComparisonFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.REPORTER.getValue(), reporterSubsectionName + " #1", reporterCCExpectedFields)).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-122323")).triggerWithoutLogin();
    }
}