package web.caseintake.intakeitems.ELEM_124083;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.enums.salesforce.SfAppName;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.differencereport.VerifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReportFeature;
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

import static data.constans.UIStrings.*;

public class ELEM_124083_verifyNFSetOtherThan1FieldsForEventAndEPASectionAndSubsectionOnCaseCompareAndDifferenceReport extends NoLoginWebTest {

    private String eventName;
    private String eventProductAssessmentName;
    private String eventInformationSectionName;
    List<String> eventCaseCompareExpectedFields;
    List<String> eventDifferenceReportExpectedFields;
    List<String> eventProductAssessmentCaseCompareExpectedFields;
    private String causedProlongedHospitalizationFirstPartOfLabel;
    private String causedProlongedHospitalizationSecondPartOfLabel;
    private String disablingIncapacitationFirstPartOfLabel;
    private String disablingIncapacitationSecondPartOfLabel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124083() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        eventName = LocalizationUtils.translate(Section.EVENT.getValue());
        eventProductAssessmentName = LocalizationUtils.translate(Section.EVENT_PRODUCT_ASSESSMENT.getValue()) + " #1";
        eventInformationSectionName = LocalizationUtils.translate(EVENT_INFORMATION);

        eventCaseCompareExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_M_Z.START_DATE__EVENT__EVENT_INFORMATION.getLocalizedLabel() + " (NF)", // Translation for this label is incorrect, please refer to ELEM-155287
                UiSheetLabelsFromSnowflake_D_L.END_DATE__EVENT__EVENT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_SIGNIFICANT__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REQUIRING_INTERVENTION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CAUSED_PROLONGED_HOSPITALIZATION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.RESULTS_IN_DEATH__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DISABLING_INCAPACITATING__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CONGENITAL_ANOMALY_BIRTH_DEFECT__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(), // Translation for this label is incorrect, please refer to ELEM-155287
                UiSheetLabelsFromSnowflake_M_Z.OTHER_SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel());

        eventDifferenceReportExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_M_Z.START_DATE__EVENT__EVENT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_D_L.END_DATE__EVENT__EVENT_INFORMATION.getLocalizedLabel() + " (NF)",
                UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_SIGNIFICANT__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REQUIRING_INTERVENTION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.RESULTS_IN_DEATH__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CONGENITAL_ANOMALY_BIRTH_DEFECT__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.OTHER_SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel());

        eventProductAssessmentCaseCompareExpectedFields = List.of(
                UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel() + " (NF)" // Translation for this label is incorrect, please refer to ELEM-156793
        );

        causedProlongedHospitalizationFirstPartOfLabel = LocalizationUtils.translate(HOSPITALIZATION_FOR_TREATMENT_OR_EXTENSION_OF_HOSPITALIZATION_PERIOD);
        causedProlongedHospitalizationSecondPartOfLabel = LocalizationUtils.translate(WHAT_IS_NEEDED);
        disablingIncapacitationFirstPartOfLabel = LocalizationUtils.translate(PERMANENT_OR_SIGNIFICANT_DISABILITY_DYSFUNCTION);
        disablingIncapacitationSecondPartOfLabel = LocalizationUtils.translate(THING);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-124083-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-124083-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-124083-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-124083-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124083")})
    @Description("Full IVP Mode - False FCCM Japan| Verify NF SET other then 1 fields for Event and EPA section and subsection on Case Compare screen, Difference Report and Merge Report")
    @Test(groups = {"ELEM-124083", "Sanity", "Formal", "V7", "Japan", "CI"})
    public void ELEM_124083_verifyNFSetOtherThan1FieldsForEventAndEPASectionAndSubsectionOnCaseCompareAndDifferenceReport() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.EVENT, eventName + " #1", eventCaseCompareExpectedFields)).trigger();
        add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.EVENT_PRODUCT_ASSESSMENT, eventProductAssessmentName, eventProductAssessmentCaseCompareExpectedFields)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-124083", differenceReport.getName());

        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(eventName, eventInformationSectionName + " #1", eventDifferenceReportExpectedFields)).trigger();
        add(new VerifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReportFeature(eventName, eventInformationSectionName + " #1", causedProlongedHospitalizationFirstPartOfLabel, causedProlongedHospitalizationSecondPartOfLabel)).trigger();
        add(new VerifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReportFeature(eventName, eventInformationSectionName + " #1", disablingIncapacitationFirstPartOfLabel, disablingIncapacitationSecondPartOfLabel)).trigger();
        add(new VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(eventProductAssessmentName, eventProductAssessmentName + " #1", eventProductAssessmentCaseCompareExpectedFields)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();
    }
}