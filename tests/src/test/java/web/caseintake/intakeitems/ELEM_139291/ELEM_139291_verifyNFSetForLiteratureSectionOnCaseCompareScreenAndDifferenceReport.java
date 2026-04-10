package web.caseintake.intakeitems.ELEM_139291;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.enums.salesforce.SfAppName;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.LITERATURE;
import static data.constans.UIStrings.LITERATURE_INFORMATION;

public class ELEM_139291_verifyNFSetForLiteratureSectionOnCaseCompareScreenAndDifferenceReport extends NoLoginWebTest {

    private String caseOverview;
    private String literatureSectionName;
    private String literatureSubsectionName;
    List<String> literatureCCExpectedFields;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_139253() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        caseOverview = LocalizationUtils.translate(Section.CASE_OVERVIEW.getValue());
        literatureSectionName = LocalizationUtils.translate(LITERATURE);
        literatureSubsectionName = LocalizationUtils.translate(LITERATURE_INFORMATION);

        literatureCCExpectedFields = List.of(UiSheetLabelsFromSnowflake_M_Z.TITLE__CASE_OVERVIEW__LITERATURE.getLocalizedLabel() + " (NF)");
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-139291-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-139291-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-139291-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-139291-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-139291")})
    @Description("Full IVP - False| FCCM Japan| Verify NF SET other then 1 for Literature section and subsection on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-139291", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_139291_verifyNFSetForLiteratureSectionOnCaseCompareScreenAndDifferenceReport() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();
        add(new VerifyHeaderFieldsOnCaseCompareFeature()).trigger();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.CASE_OVERVIEW, caseOverview, literatureCCExpectedFields)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-139291", differenceReport.getName());

        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(literatureSectionName, literatureSubsectionName + " #1", literatureCCExpectedFields)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();
    }
}