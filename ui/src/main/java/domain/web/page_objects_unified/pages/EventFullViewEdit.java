package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.StringUtilInternal;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class EventFullViewEdit implements IEventFullViewEdit {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private final SelenideElement stDate = parent.$x(".//*[text()='Start Date']/parent::*//input");
    private final SelenideElement endDate = $x("//*[text()='End Date']/parent::*//input");

    private SelenideElement eventParent = ACTIVE_WINDOW_PARENT;
    private SelenideElement eventAsReported = eventParent.$$("label").findBy(text(LocalizationUtils.translate("Event As Reported"))).parent().$x(".//input");
    private SelenideElement saveBtn = eventParent.$x(".//button[@type='submit']");
    private final SelenideElement startDate = parent.$$("label").findBy(text("Start Date")).parent().$x(".//input");

    private final SelenideElement duration = parent.$$("label").findBy(text("Duration")).parent().$x(".//input");
    private final SelenideElement unit = parent.$$("label").findBy(text("Unit")).parent().$x(".//input");
    private final SelenideElement nonDrugTreatment = parent.$$("label").findBy(text("Non-Drug Treatment")).parent().$x(".//input");
    private final SelenideElement intensity = parent.$$("label").findBy(text("Intensity")).parent().$x(".//input");
    private final SelenideElement frequency = parent.$$("label").findBy(text("Frequency")).parent().$x(".//input");
    private final SelenideElement countrywhereEventoccurred = parent.$$("label").findBy(text("Country where Event occurred")).parent().$x(".//input");
    private final SelenideElement outcome = parent.$$("label").findBy(text("Outcome")).parent().$x(".//input");
    private final SelenideElement eventNonSeriousCB = $x("//label/span[text()='Non-Serious']/following::input[contains(@name,'__Non_Serious__c')]");
    private final SelenideElement eventMedicallySignificantCB = $x("//label/span[text()='Medically Significant']/following::input[contains(@name,'Medically_Significant__c')]");
    private final SelenideElement eventRequiringInterventionCB = $x("//label/span[text()='Requiring Intervention']/following::input[contains(@name,'__Intervention_Required__c')]");
    private final SelenideElement eventCausedProlongedHospitalizationCB = $x("//label/span[text()='" + LocalizationUtils.translate("Caused / Prolonged Hospitalization") + "']/following::input[contains(@name,'__Hospitalization__c')]");
    private final SelenideElement eventLifeThreateningCB = $x("//label/span[text()='Life Threatening']/following::input[contains(@name,'__Life_Threatening__c')]");
    private final SelenideElement eventResultsinDeathCB = $x("//label/span[text()='" + LocalizationUtils.translate("Results in Death") + "']/following::input[contains(@name,'__Death__c')]");
    private final SelenideElement eventDisablingIncapacitatingCB = $x("//label/span[text()='Disabling / Incapacitating']/following::input[contains(@name,'__Disabling__c')]");
    private final SelenideElement eventCongenitalAnomalyBirthDefectCB = $x("//label/span[text()='Congenital Anomaly / Birth Defect']/following::input[contains(@name,'__Congenital_Anomaly__c')]");
    private final SelenideElement eventTermHighlightedCB = $x("//input[contains(@name,'Term_Highlighted__c')]");
    private final SelenideElement eventProgressionofDiseaseCB = $x("//input[contains(@name,'Disease_Progression__c')]");
    private final SelenideElement eventDMECB = $x("//input[contains(@name,'Determined_Medical_Event__c')]");
    private final SelenideElement eventAlwaysSeriousCB = $x("//input[contains(@name,'Always_Serious__c')]");
    private final SelenideElement closePromptDialog = $x(".//section[@role='alertdialog']//button[text()='Close']");

    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(eventParent);

    @Override
    public IEventFullViewEdit selectStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Start_Date", "On");
        fullViewEditComponent.setValueToComboBoxField(UIStrings.START_DATE.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return UnifiedPageFactory.getEventFullViewEdit();

    }

    @Override
    public IEventFullViewEdit setStartDate(String startDateValue) {
        fullViewEditComponent.setValueToInputField(UIStrings.START_DATE, StringUtilInternal.prepareStringForDateInput(startDateValue));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit selectEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("End_Date", "On");
        fullViewEditComponent.setValueToComboBoxField(UIStrings.END_DATE.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return UnifiedPageFactory.getEventFullViewEdit();

    }

    @Override
    public IEventFullViewEdit setEndDate(String endDateValue) {
        fullViewEditComponent.setValueToInputField(UIStrings.END_DATE, StringUtilInternal.prepareStringForDateInput(endDateValue));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit cleareventAsReported() {
        eventAsReported.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit setEventAsReported(String EventAsReported) {
        eventAsReported.shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .setValue(EventAsReported);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearstartDate() {
        startDate.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit enterstartDate(String StartDate) {
        startDate.shouldBe(enabled, Duration.ofSeconds(10)).setValue(StartDate);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearendDate() {
        endDate.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit enterendDate(String EndDate) {
        endDate.shouldBe(enabled, Duration.ofSeconds(10)).setValue(EndDate);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearDuration() {
        duration.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit enterDuration(String duratio) {
        duration.shouldBe(enabled, Duration.ofSeconds(10)).setValue(duratio);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearUnit() {
        unit.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearnonDrugTreatment() {
        nonDrugTreatment.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit enternonDrugTreatment(String NonDrugTreatment) {
        nonDrugTreatment.shouldBe(enabled, Duration.ofSeconds(10)).setValue(NonDrugTreatment);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearintensity() {
        intensity.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearfrequency() {
        frequency.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearcountryEventoccur() {
        countrywhereEventoccurred.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clearoutcome() {
        outcome.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit searchDiagnosisSymptom(String diagnosisSymp) {

        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate("Diagnosis / Symptom"), diagnosisSymp);

        return UnifiedPageFactory.getEventFullViewEdit();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public IEventFullViewEdit searchFrequency(String freq) {
        selectItem(parent, "Frequency", freq);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit searchCountrywhereEventoccurred(String countryEvnt) {
        selectItem(parent, "Frequency", countryEvnt);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit searchOutcome(String outcome) {
        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(UIStrings.OUTCOME), LocalizationUtils.translate(outcome));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit searchIntensity(String intensity) {
        selectItem(parent, "Intensity", intensity);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit searchMedicallyconfirmed(String medconfirm) {
        selectItem(parent, "Medically confirmed", medconfirm);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickTermHighlightedCB() {
        eventTermHighlightedCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventTermHighlightedCB.isSelected()))
            eventTermHighlightedCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickProgressionofDiseaseCB() {
        eventProgressionofDiseaseCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventProgressionofDiseaseCB.isSelected()))
            eventProgressionofDiseaseCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickDMECB() {
        eventDMECB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventDMECB.isSelected()))
            eventDMECB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickAlwaysSeriousCB() {
        eventAlwaysSeriousCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventAlwaysSeriousCB.isSelected()))
            eventAlwaysSeriousCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit selectDeselectAlwaysSeriousCB(Boolean state) {
        eventAlwaysSeriousCB.shouldBe(enabled, Duration.ofSeconds(10));
        fullViewEditComponent.setValueToCheckboxField("Always Serious", state);
        return UnifiedPageFactory.getEventFullViewEdit();
    }


    @Override
    public IEventFullViewEdit clickNonSeriousCB() {
        eventNonSeriousCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventNonSeriousCB.isSelected()))
            eventNonSeriousCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickMedicallySignificantCB() {
        eventMedicallySignificantCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventMedicallySignificantCB.isSelected()))
            eventMedicallySignificantCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit selectDeselectMedicallySignificantCB(Boolean state) {
        eventMedicallySignificantCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (state && !(eventMedicallySignificantCB.isSelected()))
            eventMedicallySignificantCB.click(ClickOptions.usingJavaScript());
        else if ((!state && (eventMedicallySignificantCB.isSelected())))
            eventMedicallySignificantCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickRequiringInterventionCB() {
        eventRequiringInterventionCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventRequiringInterventionCB.isSelected()))
            eventRequiringInterventionCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickCausedProlongedHospitalizationCB() {
        eventCausedProlongedHospitalizationCB.shouldBe(enabled, TimeUtils.TIMEOUT_XL);
        if (!(eventCausedProlongedHospitalizationCB.isSelected()))
            eventCausedProlongedHospitalizationCB.execute(jsClick());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickLifeThreateningCB() {
        eventLifeThreateningCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventLifeThreateningCB.isSelected()))
            eventLifeThreateningCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickResultsinDeathCB() {
        eventResultsinDeathCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventResultsinDeathCB.isSelected()))
            eventResultsinDeathCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickDisablingIncapacitatingCB() {
        eventDisablingIncapacitatingCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventDisablingIncapacitatingCB.isSelected()))
            eventDisablingIncapacitatingCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickCongenitalAnomalyBirthDefectCB() {
        eventCongenitalAnomalyBirthDefectCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(eventCongenitalAnomalyBirthDefectCB.isSelected()))
            eventCongenitalAnomalyBirthDefectCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyDateEventBecameSeriousFieldIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.DATE_EVENT_BECAME_SERIOUS));
        return UnifiedPageFactory.getEventFullViewEdit();
    }
  @Override
    public IEventFullViewEdit setDateEventBecameSeriousFieldIsVisible(String date) {
        fullViewEditComponent.setValueToInputField(UIStrings.DATE_EVENT_BECAME_SERIOUS,date);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyFutureDateFieldErrorMessage(String field, String errorMessage) {
        Assert.assertEquals(fullViewEditComponent.getFieldHelpErrorMessage(field), LocalizationUtils.translate(errorMessage));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyFieldWarningMessage(String field, String errorMessage) {
        Assert.assertEquals(fullViewEditComponent.getFieldWarningMessage(field), LocalizationUtils.translate(errorMessage));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyAESIEventIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.AESI_EVENT));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyAESIEventOverrideJustificationIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.AESI_EVENT_OVERRIDE_JUSTIFICATION));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickAESIEventCheckBox(boolean status) {
        fullViewEditComponent.setValueToCheckboxField(UIStrings.AESI_EVENT, status);
        waitABit(); waitForHTML();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit clickDMEEventCheckBox(boolean status) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_D_L.DME__EVENT__EVENT_INFORMATION.getLocalizedLabel(), status);
        waitABit(); waitForHTML();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyAESIEventOverrideJustificationFieldStatus(boolean status) {
        if (status)
            Assert.assertTrue(fullViewEditComponent.checkIfTextAreaFieldIsEnabled(UIStrings.AESI_EVENT_OVERRIDE_JUSTIFICATION));
        else
            Assert.assertTrue(fullViewEditComponent.checkIfTextAreaFieldIsDisabled(UIStrings.AESI_EVENT_OVERRIDE_JUSTIFICATION));
        return UnifiedPageFactory.getEventFullViewEdit();
    }


    @Override
    public IEventFullViewEdit setAESIEventOverrideJustificationFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UIStrings.AESI_EVENT_OVERRIDE_JUSTIFICATION,value);
         return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyAESIEventOverrideJustificationFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getTextFieldTextMaxLength(UIStrings.AESI_EVENT_OVERRIDE_JUSTIFICATION),value);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit setValueToDMECheckbox(boolean isChecked) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_D_L.DME__EVENT__EVENT_INFORMATION.getLocalizedLabel(), isChecked);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyIfDmeOverrideJustificationFieldIsVisible(boolean shouldBeVisible) {
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()), shouldBeVisible);
        return UnifiedPageFactory.getEventFullViewEdit();
    }
    @Override
    public IEventFullViewEdit verifyIfDmeOverrideJustificationFieldIsEnabled(boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()), shouldBeEnabled);
        return UnifiedPageFactory.getEventFullViewEdit();
    }
    @Override
    public IEventFullViewEdit setValueToDmeOverrideJustificationField(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel(), value);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyDmeOverrideJustificationFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getTextFieldTextMaxLength(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel()),value);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyIfIarIrrFieldIsVisible(boolean shouldBeVisible) {
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel()), shouldBeVisible);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit setValueToIarIrrCheckbox(boolean isChecked) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_D_L.IAR_IRR__EVENT__EVENT_INFORMATION.getLocalizedLabel(), isChecked);
        return UnifiedPageFactory.getEventFullViewEdit();
    }
    @Override
    public ICaseDetails clickOnSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }
 @Override
    public IEventFullViewEdit clickOnSaveButtonToVerifyWarningErrorMsg() {
        fullViewEditComponent.clickOnSaveButtonToVerifyDVC();
     return UnifiedPageFactory.getEventFullViewEdit();
    }


    @Override
    public IEventFullViewEdit setEventAsReportedAndPressEnter(String eventAsReportedValue) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.EVENT_AS_REPORTED, eventAsReportedValue);
        waitForHTML();
        waitABit();
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEncodedFailureMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfMedDraEncodedFailureMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        closePromptDialog.shouldBe(visible, TimeUtils.TIMEOUT_XXL).execute(jsClick());
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventAsReported(String eventAsReported) {
        TimeUtils.tryWaitUntil(() -> eventAsReported.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.EVENT_AS_REPORTED)), eventAsReported);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventMedDraSOC(String eventMedDraSOC) {
        TimeUtils.tryWaitUntil(() -> eventMedDraSOC.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_SOC)), eventMedDraSOC);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventMedDraHLGT(String eventMedDraHLGT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraHLGT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLGT)), eventMedDraHLGT);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventMedDraHLT(String eventMedDraHLT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraHLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_HLT)), eventMedDraHLT);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventMedDraLLT(String eventMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_LLT)), eventMedDraLLT);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullViewEdit verifyEventMedDraPT(String eventMedDraPT) {
        TimeUtils.tryWaitUntil(() -> eventMedDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.EVENT_MED_DRA_PT)), eventMedDraPT);
        return UnifiedPageFactory.getEventFullViewEdit();
    }
}
