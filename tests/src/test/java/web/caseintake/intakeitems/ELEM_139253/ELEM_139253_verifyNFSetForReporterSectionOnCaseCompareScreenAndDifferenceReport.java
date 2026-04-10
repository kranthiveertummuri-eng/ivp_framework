package web.caseintake.intakeitems.ELEM_139253;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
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

public class ELEM_139253_verifyNFSetForReporterSectionOnCaseCompareScreenAndDifferenceReport extends CIBaseWebTest {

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

        reporterCCExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.DEPARTMENT__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_A_C.CITY__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_A_C.COUNTRY__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.POSTAL_CODE__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.QUALIFICATION__REPORTER__NA.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.PHONE_NUMBER__REPORTER__NA.getLocalizedLabel() + " (NF)");
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-139253-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-139253-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-139253-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-139253-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-139253")})
    @Description("Full IVP - False| FCCM Japan| Verify NF SET other then 1 for Reporter section and subsection on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-139253", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_139253_verifyNFSetForReporterSectionOnCaseCompareScreenAndDifferenceReport() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyHeaderFieldsOnCaseCompareFeature()).triggerWithoutLogin();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.REPORTER, reporter1Name, reporterCCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-139253", differenceReport.getName());

        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(reporterSectionName, reporterSubsectionName + " #1", reporterCCExpectedFields)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).triggerWithoutLogin();
    }
}