package web.caseintake.intakeitems.ELEM_122339;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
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
import utils.wsc.api_query.CaseQuery;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;


public class ELEM_122339_VerifyBooleanFieldsForPatientAndParentSectionAndSubsections extends CIBaseWebTest {
    private String patient1Name;
    private String patientSectionName;
    private String parent1Name;
    List<String> patientCCExpectedFields;
    List<String> parentCCExpectedFields;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_139253() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        patient1Name = LocalizationUtils.translate(Section.PATIENT.getValue()) + " #1";
        patientSectionName = LocalizationUtils.translate(UIStrings.PATIENT_INFORMATION);
        parent1Name = LocalizationUtils.translate(Section.PARENT.getValue()) + " #1";

        patientCCExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.PROTECT_CONFIDENTIALITY__PATIENT__PATIENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CONCOMITANT_THERAPIES__PATIENT__PATIENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FAMILY_HISTORY__PATIENT__PATIENTS_MEDICAL_HISTORY.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.MORE_INFORMATION_AVAILABLE___PATIENT__LAB_RESULTS.getLocalizedLabel(),
                "UiSheetLabelsFromSnowflake_A_L.INCLUDE_IN_BLOCK_14__PATIENT__PATIENTS_VACCINE_HISTORY.getLocalizedLabel()");

        parentCCExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.PROTECT_CONFIDENTIALITY__PARENT__PARENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FAMILY_HISTORY__PARENT__PARENTS_MEDICAL_HISTORY.getLocalizedLabel());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-122339-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-122339-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-122339-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-122339-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-122339")})
    @Description("Full IVP Mode - True| In-Active| FCCM Japan |Verify Boolean fields for Patient & Parent section and subsections on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-122339", "Smoke", "V7", "Japan", "FCCM"})
    public void ELEM_122339_VerifyBooleanFieldsForPatientAndParentSectionAndSubsections() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PATIENT, patient1Name, patientCCExpectedFields)).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PATIENT, patient1Name, parentCCExpectedFields)).triggerWithoutLogin();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-122339", differenceReport.getName());
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientSectionName, patientCCExpectedFields)).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PARENT.getValue(), parent1Name, parentCCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PATIENT.getValue(), patientSectionName, patientCCExpectedFields)).triggerWithoutLogin();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(Section.PARENT.getValue(), parent1Name, parentCCExpectedFields)).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-122339")).triggerWithoutLogin();
    }
}