package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.picklists.EventSeriousnessSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.sobjectfields.EventHospitalizationsFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static data.constans.UIStrings.NULL_FLAVOR_PREFIX;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class EventFullView implements IEventFullView {
    private final SelenideElement eventEditButton = $x(".//section[contains(@class,'tabContent active')]//button[@title='Edit']");
    private final SelenideElement eventasReportedText = $x(".//span[text()='Event As Reported']/parent::*/child::div/lightning-formatted-text[text()='Fever']");
    private final SelenideElement eventSOCNameText = $x(".//label[text()='SOC Name']/parent::*/child::lightning-formatted-text[text()='General disorders and administration site conditions']");
    private final SelenideElement eventHLGTNameText = $x(".//label[text()='HLGT Name']/parent::*/child::lightning-formatted-text[text()='Body temperature conditions']");
    private final SelenideElement eventHLTNameText = $x(".//label[text()='HLT Name']/parent::*/child::lightning-formatted-text[text()='Febrile disorders']");
    private final SelenideElement eventPTNameText = $x(".//label[text()='PT Name']/parent::*/child::lightning-formatted-text[text()='Pyrexia']");
    private final SelenideElement eventLLTNameText = $x(".//label[text()='LLT Name']/parent::*/child::lightning-formatted-text[text()='Fever']");
    private final SelenideElement eventDiagnosisSymptomText = $x(".//span[text()='Diagnosis / Symptom']/parent::*/child::div/lightning-formatted-text");
    private final SelenideElement eventStartDateText = $x(".//span[text()='Start Date']/parent::*/child::div/lightning-formatted-text");
    private final SelenideElement eventEndDateText = $x(".//span[text()='End Date']/parent::*/child::div/lightning-formatted-text");
    private final SelenideElement eventDurationText = $x(".//span[text()='Duration']/parent::*/child::div/lightning-formatted-number");
    private final SelenideElement eventUnitText = $x(".//label[text()='Unit']/parent::*/child::lightning-formatted-text");
    private final SelenideElement eventIntensityText = $x(".//label[text()='Intensity']/parent::*/child::lightning-formatted-text");
    private final SelenideElement eventFrequencyText = $x(".//label[text()='Frequency']/parent::*/child::lightning-formatted-text");
    private final SelenideElement eventCountrywhereEventoccurredText = $x(".//label[text()='Country where Event occurred']/parent::*/child::lightning-formatted-text");
    private final SelenideElement eventMedicallyconfirmedText = $x(".//span[text()='Medically confirmed']/parent::*/child::div/lightning-formatted-text");
    private final SelenideElement eventTermHighlightedbyReporter = $x(".//span[text()='Term Highlighted by Reporter']/parent::*/parent::*/child::input");
    private final SelenideElement eventProgressionofDisease = $x(".//span[text()='Progression of Disease']/parent::*/parent::*/child::input");
    private final SelenideElement eventNonDrugTreatmentText = $x(".//span[text()='Non-Drug Treatment']/parent::*/child::div/lightning-formatted-text");
    private final SelenideElement eventDME = $x(".//span[text()='DME']/parent::*/parent::*/child::input");
    private final SelenideElement eventAlwaysSerious = $x(".//span[text()='Always Serious']/parent::*/parent::*/child::input");
    private final SelenideElement eventOutcomeText = $x(".//label[text()='Outcome']/parent::*/child::lightning-formatted-text");
    private final SelenideElement eventNonSerious = $x("(//input[contains(@name,'__Non_Serious__c')])[2]");
        private final SelenideElement eventMedicallySignificant = $x("(//input[contains(@name,'__Medically_Significant__c')])[2]");
    private final SelenideElement eventRequiringIntervention = $x("(//input[contains(@name,'__Intervention_Required__c')])[2]");
    private final SelenideElement eventCausedProlongedHospitalization = $x("(//input[contains(@name,'__Hospitalization__c')])[2]");
    private final SelenideElement eventLifeThreatening = $x("(//input[contains(@name,'__Life_Threatening__c')])[2]");
    private final SelenideElement eventResultsinDeath = $x("(//input[contains(@name,'__Death__c')])[2]");
    private final SelenideElement eventDisablingIncapacitating = $x("(//input[contains(@name,'__Disabling__c')])[2]");
    private final SelenideElement eventCongenitalAnomalyBirthDefect = $x("(//input[contains(@name,'__Congenital_Anomaly__c')])[2]");
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement dvcSeriousnessBtn = $x(".//button[@name='EventSeriousnessCriteria']");
    private final SelenideElement blankSeriousnessDVCWarning = $x(".//h2[text()='Notice']/ancestor::div[@class='slds-modal__container']//li[text()=\"Event Seriousness Criteria are blank\"]");
    private final SelenideElement closeWarningPopup = $x(".//h2[text()='Notice']/ancestor::div[@class='slds-modal__container']//button[text()='Close']");
    private final SelenideElement eventFullViewParent = $x("//div[contains(@class, 'IVPBASECSRForm')][.//p[contains(@id, 'IVPBASE__CSR_Reaction__c')]]");
    private final SelenideElement closeSection = Selenide.$$x("//li//button[@type='button' and starts-with(@title,'Close ') or contains(@title,'を閉じる')]").last();

    private final GridComponent gridComponent = new GridComponent(eventFullViewParent);
    private final FullViewComponent fullViewComponent = new FullViewComponent(eventFullViewParent);

    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";
    private final String checkboxFieldFormat = ".//input[contains(@name,'%s')]//ancestor::lightning-primitive-input-checkbox";

    @Override
    public IEventFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        waitForHTML(); waitABit();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyTretmentProductText(String TreatmentProText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Treatment Products", TreatmentProText);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView clickHospitalizationCB() {
        eventCausedProlongedHospitalization.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventasReported(String eventAsReported) {
        TimeUtils.tryWaitUntil(() -> eventAsReported.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED)), eventAsReported);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventMedDRASOC(String eventMedDraSOC) {
        TimeUtils.tryWaitUntil(() -> eventMedDraSOC.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC)), eventMedDraSOC);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventMedDRAHLGT(String eventMedDraHLGT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraHLGT.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT)), eventMedDraHLGT);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventMedDRAHLT(String eventMedDraHLT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraHLT.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT)), eventMedDraHLT);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventMedDRAPT(String eventMedDraPT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraPT.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT)), eventMedDraPT);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventMedDRALLT(String eventMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraLLT.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT)), eventMedDraLLT);
        return UnifiedPageFactory.getEventFullView();
    }




    public IEventFullView verifyEventAsReportedLocalLanguage(String expectedEventAsReportedLocalLanguage) {
        TimeUtils.tryWaitUntil(() -> expectedEventAsReportedLocalLanguage.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED_LOCAL_LANGUAGE))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED_LOCAL_LANGUAGE)), expectedEventAsReportedLocalLanguage);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventLocalLanguage(String expectedEventLocalLanguage) {
        TimeUtils.tryWaitUntil(() -> expectedEventLocalLanguage.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_LOCAL_LANGUAGE))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_LOCAL_LANGUAGE)), expectedEventLocalLanguage);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyStartDate(String startDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date", startDate);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyAESIEventOverrideJustificationFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.AESI_EVENT_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()), value);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyDateEventBecameSerious(String date) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DATE_EVENT_BECAME_SERIOUS__EVENT__EVENT_INFORMATION.getLocalizedLabel()), date);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventHospitalizationsOverlay clickNewEventHospitalization() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.EVENT_HOSPITALIZATIONS.getText()));
        waitForHTML(); waitABit();
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }




    @Override
    public IEventFullView verifyDMEOverrideJustification(String dmeJustificatiom) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel(), dmeJustificatiom);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date"+NULL_FLAVOR_PREFIX, nfValue);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEndDate(String endDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date", endDate);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date"+NULL_FLAVOR_PREFIX, nfValue);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyDiagnosisSymptomValue(String DiagSympvalue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Diagnosis / Symptom", DiagSympvalue);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyDurationValue(String duration) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Duration", duration);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyUnitValue(String unit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unit", unit);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyIntensityValue(String Intensity) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Intensity", Intensity);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyFrequencyValue(String Frequency) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Frequency", Frequency);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyCountryEventoccurredValue(String EvntOcc) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country where Event occurred", EvntOcc);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyMedicallyconfValue(String Medicallyconf) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Medically confirmed", Medicallyconf);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyNonDrugTreatmentValue(String NonDrugTreatment) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Non-Drug Treatment", NonDrugTreatment);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyOutcomeValue(String outcome) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Outcome", outcome);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyEventSeriousnessDVCRule() {
        dvcSeriousnessBtn.shouldBe(visible, Duration.ofSeconds(4)).click(ClickOptions.usingJavaScript());
        blankSeriousnessDVCWarning.shouldBe(visible, Duration.ofSeconds(6)).exists();
        closeWarningPopup.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyHospitalizationStartDateInEventHospitalizationsGrid(String hospitalName, String hospitalizationStartDate) {
        TimeUtils.tryWaitUntil(() -> hospitalizationStartDate.equals(gridComponent
                .getCellText(RelatedList.EVENT_HOSPITALIZATIONS.getText(), hospitalName, EventHospitalizationsFields.HOSPITALIZATION_START_DATE.getLabel())));
        Assert.assertEquals(hospitalizationStartDate, gridComponent
                .getCellText(RelatedList.EVENT_HOSPITALIZATIONS.getText(), hospitalName, EventHospitalizationsFields.HOSPITALIZATION_START_DATE.getLabel()));
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyHospitalizationEndDateInEventHospitalizationsGrid(String hospitalName, String hospitalizationEndDate) {
        TimeUtils.tryWaitUntil(() -> hospitalizationEndDate.equals(gridComponent
                .getCellText(RelatedList.EVENT_HOSPITALIZATIONS.getText(), hospitalName, EventHospitalizationsFields.HOSPITALIZATION_END_DATE.getLabel())));
        Assert.assertEquals(hospitalizationEndDate, gridComponent
                .getCellText(RelatedList.EVENT_HOSPITALIZATIONS.getText(), hospitalName, EventHospitalizationsFields.HOSPITALIZATION_END_DATE.getLabel()));
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IHospitalizationFullViewEdit clickEventHospitalizationsEditIcon(String hospitalName) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.EVENT_HOSPITALIZATIONS.getText(), hospitalName);
        return UnifiedPageFactory.getHospitalizationFullViewEdit();
    }

    @Override
    public IEventFullView verifyTermHighlightedByReporterValue(String highlighted) {
        Assert.assertEquals(fullViewComponent.getFieldText("Term Highlighted By Reporter"), highlighted);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyDurationUnitValue(String unit) {
        Assert.assertEquals(getFieldText("Duration [Unit]"), unit);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifySeriousness(EventSeriousnessSnowflake seriousness) {
        switch (seriousness) {
            case NON_SERIOUS:
                assertFalse(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                break;
            case LIFE_THREATENING:
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                break;
            case RESULTS_IN_DEATH:
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.RESULTS_IN_DEATH__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                break;
            case MEDICALLY_SIGNIFICANT:
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_SIGNIFICANT__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                assertTrue(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.SERIOUS__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()));
                break;
        }
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyMedicallySignificantCheckboxState(boolean expectedState) {
        eventMedicallySignificant.scrollIntoView(SeleniumUtils.INLINE_CENTER);
        Assert.assertEquals(fullViewComponent.isCheckboxSelected("Medically Significant"),expectedState);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyAESIEventCheckboxState(boolean expectedState) {
        waitForHTML(); waitABit();
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.AESI_EVENT__EVENT__EVENT_INFORMATION.getLocalizedLabel()),expectedState);
        return UnifiedPageFactory.getEventFullView();
    }
   @Override
    public IEventFullView verifyDMEEventCheckboxState(boolean expectedState) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.DME__EVENT__EVENT_INFORMATION.getLocalizedLabel()),expectedState);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyIarIrrEventCheckboxState(boolean expectedState) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel()),expectedState);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyAlwaysSeriousCheckboxState(boolean expectedState) {
        eventAlwaysSerious.scrollIntoView(SeleniumUtils.INLINE_CENTER);
        Assert.assertEquals(fullViewComponent.isCheckboxSelected("Always Serious"),expectedState);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyIfDmeOverrideJustificationFieldIsVisible(boolean isVisible) {
        Assert.assertEquals(fullViewComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()), isVisible);
        return UnifiedPageFactory.getEventFullView();
    }
    @Override
    public IEventFullView verifyDmeOverrideJustification(String expectedValue) {
        TimeUtils.tryWaitUntil(() -> expectedValue.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()), expectedValue);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyIfIarIrrFieldIsVisible(boolean isVisible) {
        Assert.assertEquals(fullViewComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel()), isVisible);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView verifyIarIrrField(boolean isChecked) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel()), isChecked);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public void closeRecordTab() {
        closeSection.shouldHave(Condition.visible).execute(JavaScriptFunction.jsClick());
    }

    @Override
    public IEventFullView verifyHierarchyFields(boolean isCoded) {
        if (isCoded) {
            assertTrue(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC)).length() > 1, "Event - MedDRA SOC field is not populated!");
            assertTrue(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT)).length() > 1, "Event - MedDRA HLGT field is not populated!");
            assertTrue(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT)).length() > 1, "Event - MedDRA HLT field is not populated!");
            assertTrue(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT)).length() > 1, "Event - MedDRA PT field is not populated!");
            assertTrue(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT)).length() > 1, "Event - MedDRA LLT field is not populated!");
        } else {
            assertFalse(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC)).length() > 1, "Event - MedDRA SOC field is not populated!");
            assertFalse(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT)).length() > 1, "Event - MedDRA HLGT field is not populated!");
            assertFalse(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT)).length() > 1, "Event - MedDRA HLT field is not populated!");
            assertFalse(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT)).length() > 1, "Event - MedDRA PT field is not populated!");
            assertFalse(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT)).length() > 1, "Event - MedDRA LLT field is not populated!");
        }

        return UnifiedPageFactory.getEventFullView();
    }

    private String getFieldText(final String fieldName) {
        return parent.$x(String.format(fieldFormat, fieldName)).getText();
    }

/*    private boolean getCheckboxValue(final String fieldName) {
        return fullViewComponent.isCheckboxSelected(fieldName);
        //return Boolean.parseBoolean(parent.$x(String.format(checkboxFieldFormat, fieldName)).getAttribute("checked"));
    }*/

}
