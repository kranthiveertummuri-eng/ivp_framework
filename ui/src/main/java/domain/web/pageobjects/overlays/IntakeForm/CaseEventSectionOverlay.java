package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.EventFields;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseEventSectionOverlay implements ICaseEventSectionOverlay {

    SelenideElement parent = $x("//h2[text()='New Case Event']/../following-sibling::div");
    SelenideElement eventHospitalizationParent = $x("//h2[text()='New Event Hospitalization']/../following-sibling::div");
    SelenideElement eventAsReported_Txt = parent.$$("label").find(exactText("Event as Reported")).parent().$x(".//input");
    SelenideElement meddraSOC_Txt = parent.$$("label").find(exactText("Event - MedDRA SOC")).parent().$x(".//input");
    SelenideElement meddraHLGT_Txt = parent.$$("label").find(exactText("Event - MedDRA HLGT")).parent().$x(".//input");
    SelenideElement meddraHLT_Txt = parent.$$("label").find(exactText("Event - MedDRA HLT")).parent().$x(".//input");
    SelenideElement meddraPT_Txt = parent.$$("label").find(exactText("Event - MedDRA PT")).parent().$x(".//input");
    SelenideElement meddraLLT_Txt = parent.$$("label").find(exactText("Event - MedDRA LLT")).parent().$x(".//input");
    SelenideElement medDRALauncher_Btn = parent.$x(".//button[@title='MedDRA Launcher']");
    SelenideElement diagnosisSymptom_dropdown = parent.$$("label").find(exactText("Diagnosis / Symptom")).parent().$x(".//input");
    SelenideElement startDate_Txt = parent.$$("label").find(text("Start Date")).parent().$x(".//input");
    SelenideElement startDateNullFlavor = parent.$x(".//label[text()='Start Date']/ancestor::div[contains(@class,'PartialDate')]//input[@name='_NF_Toggle']");
    SelenideElement endDate_Txt = parent.$$("label").find(text("End Date")).parent().$x(".//input");
    SelenideElement endDateNullFlavor = parent.$x(".//label[text()='End Date']/ancestor::div[contains(@class,'PartialDate')]//input[@name='_NF_Toggle']");
    SelenideElement duration_Txt = parent.$$("label").find(exactText("Duration")).parent().$x(".//input");
    SelenideElement intensity_DropDown = parent.$$("label").find(exactText("Intensity")).parent().$x(".//input");
    SelenideElement frequency_DropDown = parent.$$("label").find(exactText("Frequency")).parent().$x(".//input");
    SelenideElement countryWhereEventOccured_DropDown = parent.$$("label").find(exactText("Country where Event occurred")).parent().$x(".//input");
    SelenideElement medicallyConfirmed_DropDown = parent.$$("label").find(exactText("Medically confirmed")).parent().$x(".//input");
    SelenideElement termHighlightedByReporter_Chkbox = parent.$$("span").find(exactText("Term Highlighted by Reporter"));
    SelenideElement progressionOfDisease_Chkbox = $x("//span[text()='Progression of Disease']");
    SelenideElement nonDrugTreatment_Txt = parent.$$("label").find(exactText("Non-Drug Treatment")).parent().$x(".//textarea");
    SelenideElement DME_Chkbox = $x("//span[text()='DME']");
    SelenideElement alwaysSerious_Chkbox = parent.$$("span").find(exactText("Always Serious"));
    SelenideElement otherSerious_Chkbox = parent.$$("span").find(exactText("Other Serious"));
    SelenideElement outcome_DropDown = parent.$$("label").find(exactText("Outcome")).parent().$x(".//input");

    SelenideElement nonSerious_Chkbox = $x("(.//span[text()='Non-Serious'])[3]//following::input[1]");
    SelenideElement medicallySignificant_Chkbox = parent.$$("span").find(exactText("Medically Significant")).parent().parent().$x(".//input");
    SelenideElement requiringIntervention_Chkbox = parent.$$("span").find(exactText("Requiring Intervention")).parent().parent().$x(".//input");
    SelenideElement causedProlongedHospitalization_Chkbox = parent.$$("span").find(exactText("Caused / Prolonged Hospitalization")).parent().parent().$x(".//input");
    SelenideElement lifeThreatening_Chkbox = parent.$x(".//lightning-input/label/span[text()='Life Threatening']");
    SelenideElement resultsInDeath_Chkbox = parent.$x(".//lightning-input/label/span[text()='Results in Death']");

    SelenideElement disablingIncapacitating_Chkbox = parent.$x(".//lightning-input/label/span[text()='Disabling / Incapacitating']");
    SelenideElement congenitalAnomalyBirthDefect_Chkbox = parent.$x(".//lightning-input/label/span[text()='Congenital Anomaly / Birth Defect']");
    SelenideElement hospitalName_Txt = parent.$$("span").find(exactText("Hospital Name")).parent().$x(".//input");
    SelenideElement hospitalCity_Txt = parent.$$("label").find(exactText("City")).parent().$x(".//input");
    SelenideElement hospitalStateOrProvince_Txt = parent.$$("label").find(exactText("State or Province")).parent().$x(".//input");
    SelenideElement hospitalizationStartDateInputField = eventHospitalizationParent.$x(".//label[text()='Hospitalization Start Date']/..//input");
    SelenideElement hospitalizationEndDateInputField = eventHospitalizationParent.$x(".//label[text()='Hospitalization End Date']/..//input");
    SelenideElement hospitalNameInputField = eventHospitalizationParent.$x(".//span[text()='Hospital Name']/..//input");
    SelenideElement hospitalizationSaveButton = eventHospitalizationParent.$x(".//button[text()='Save']");
    SelenideElement hospitalizationOngoing_Chkbox = parent.$$("span").find(exactText("Hospitalization Ongoing")).parent().parent().$x(".//input");
    SelenideElement eventCausedHospitalization_Chkbox = parent.$$("span").find(exactText("Event Caused Hospitalization")).parent().parent().$x(".//input");
    SelenideElement hospitalizationProlonged_Chkbox = parent.$$("span").find(exactText("Hospitalization Prolonged")).parent().parent().$x(".//input");
    SelenideElement eventEncoding = parent.$x(".//li[contains(text(), 'Encoded successfully')]");
    SelenideElement close_btn = parent.$$("button").find(exactText("Close"));
    SelenideElement save_Btn = parent.$$("button").find(exactText("Save"));
    SelenideElement cancel_Btn = parent.$$("button").find(exactText("Cancel"));
    SelenideElement socName_btn = parent.$$("label").find(exactText("SOC Name")).parent().$x(".//input");
    SelenideElement blankEventWarningMessage = parent.$x(".//li[text()='The record is missing details.']");
    SelenideElement eventWarningMessage = parent.$x(".//li[text()='Event is not coded.']");
    SelenideElement createNewEventHospitalizationBtn = $x("//span[text()='Event Hospitalizations']/ancestor::header//button");
    SelenideElement editButtonForOpenedEvent = $x("//span[text()='Event Information']/ancestor::article//button[text()='Edit']");
    SelenideElement saveButtonForOpenedEvent = $x("//span[text()='Event Information']/ancestor::article//button[text()='Save']");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(EventFields.EVENT_OBJECT_NAME);

    @Override
    public ICaseEventSectionOverlay pressEnter() {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5));
        eventAsReported_Txt.pressEnter();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillEventAsReported(String eventAsReported) {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(eventAsReported);
        eventAsReported_Txt.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        SelenideElement dialogBox = $x("//div[@class='slds-modal__container']");
        if (dialogBox.isDisplayed()) {
            SelenideElement saveButton = $x("//div[@class='slds-modal__container']//button[@type='button'][1]");
            saveButton.execute(jsClick());
        }
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }


    @Override
    public ICaseEventSectionOverlay selectDiagnosisSymptom(String diagnosisSymptom) {
        getLightingCombobox(parent, "Diagnosis / Symptom", this).selectItem(diagnosisSymptom);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillStartDate(String startDate) {
        startDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        startDate_Txt.clear();
        executeJavaScript("arguments[0].value='" + startDate + "'", startDate_Txt);
        Selenide.sleep(1000);
        actions().sendKeys(Keys.TAB).build().perform();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillEndDate(String endDate) {
        endDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        endDate_Txt.clear();
        executeJavaScript("arguments[0].value='" + endDate + "'", endDate_Txt);
        Selenide.sleep(1000);
        actions().sendKeys(Keys.TAB).build().perform();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillDuration(String duration) {
        duration_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).setValue(duration);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectUnit(String unit) {
        selectItem(parent, "Duration [Unit]", unit);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectIntensity(String intensity) {
        selectItem(parent, "Intensity", intensity);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectFrequency(String frequency) {
        selectItem(parent, "Frequency", frequency);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectCountryWhereEventOccurred(String countryWhereEventOccurred) {
        selectItem(parent, "Country Where Event Occurred", countryWhereEventOccurred);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectMedicallyConfirmed(String medicallyConfirmed) {
        getLightingCombobox(parent, "Medically Confirmed", this).selectItem(medicallyConfirmed);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectTermHighlightedByReporter(String term) {
        getLightingCombobox(parent, "Term Highlighted By Reporter", this).selectItem(term);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkProgressionOfDisease() {
        progressionOfDisease_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(progressionOfDisease_Chkbox.isSelected()))
            progressionOfDisease_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillNonDrugTreatment(String nonDrugTreatment) {
        nonDrugTreatment_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(nonDrugTreatment);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkDME() {
        DME_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(DME_Chkbox.isSelected()))
            DME_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkAlwaysSerious() {
        alwaysSerious_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(alwaysSerious_Chkbox.isSelected()))
            alwaysSerious_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectOutcome(String outcome) {
//        selectItem(parent, "Outcome", outcome);
//        getCaseProcessingComponents(parent, this).selectItem(parent, "Outcome", outcome);
        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoadNew();
        SelenideElement outcomeField = $x("//input[contains(@name,'Outcome') and contains(@id,'input-')]");
        outcomeField.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        Selenide.sleep(2000);
        outcomeField.contextClick();
        Selenide.sleep(5000);
        waitForPageLoadNew();
        ElementsCollection outcomeDropdownElements = $$x("//div[@role='listbox']/ul//li/div[contains(@id,'Outcome')]/span[contains(text(),'')]");
        System.out.println("Size of the collection is-->" + " " + outcomeDropdownElements.size());
        for (SelenideElement element : outcomeDropdownElements) {
            if (element.getText().equalsIgnoreCase(outcome)) {
                System.out.println("Event outcome is-->" + " " + element.getText());
                element.click();
                break;
            }
        }
        parent.click();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkNonSerious() {
        nonSerious_Chkbox.shouldBe(enabled, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(nonSerious_Chkbox.isSelected()))
            nonSerious_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkMedicallySignificant() {
        medicallySignificant_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(medicallySignificant_Chkbox.isSelected()))
            medicallySignificant_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkRequiringIntervention() {
        requiringIntervention_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(requiringIntervention_Chkbox.isSelected()))
            requiringIntervention_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkCausedProlongedHospitalization() {
        causedProlongedHospitalization_Chkbox.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(causedProlongedHospitalization_Chkbox.isSelected()))
            causedProlongedHospitalization_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkLifeThreatening() {
        lifeThreatening_Chkbox.scrollIntoView(true);
        lifeThreatening_Chkbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkResultsInDeath() {
        resultsInDeath_Chkbox.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(resultsInDeath_Chkbox);
        if (!(resultsInDeath_Chkbox.isSelected()))
            resultsInDeath_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkDisablingIncapacitating() {
        disablingIncapacitating_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(disablingIncapacitating_Chkbox.isSelected()))
            disablingIncapacitating_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkCongenitalAnomalyBirthDefect() {
        congenitalAnomalyBirthDefect_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(congenitalAnomalyBirthDefect_Chkbox.isSelected()))
            congenitalAnomalyBirthDefect_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillHospitalCity(String city) {
        hospitalCity_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(city);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillHospitalStateOrProvince(String stateOrProvince) {
        hospitalStateOrProvince_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(stateOrProvince);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillHospitalizationStartDate(String hospitalizationStartDate) {
        hospitalizationStartDateInputField.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        hospitalizationStartDateInputField.clear();
        executeJavaScript("arguments[0].value='" + hospitalizationStartDate + "'", hospitalizationStartDateInputField);
        Selenide.sleep(1000);
        actions().sendKeys(Keys.TAB).build().perform();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillHospitalizationEndDate(String hospitalizationEndDate) {
        hospitalizationEndDateInputField.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        hospitalizationEndDateInputField.clear();
        executeJavaScript("arguments[0].value='" + hospitalizationEndDate + "'", hospitalizationEndDateInputField);
        Selenide.sleep(1000);
        actions().sendKeys(Keys.TAB).build().perform();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillHospitalName(String hospitalName) {
        hospitalNameInputField.shouldBe(visible, Duration.ofSeconds(10)).clear();
        hospitalNameInputField.setValue(hospitalName);
        eventHospitalizationParent.click();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkHospitalizationOngoing() {
        hospitalizationOngoing_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(hospitalizationOngoing_Chkbox.isSelected()))
            hospitalizationOngoing_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkEventCausedHospitalization() {
        eventCausedHospitalization_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(eventCausedHospitalization_Chkbox.isSelected()))
            eventCausedHospitalization_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkHospitalizationProlonged() {
        hospitalizationProlonged_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled);
        if (!(hospitalizationProlonged_Chkbox.isSelected()))
            hospitalizationProlonged_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectNullFlavorInEventStartDate(String nullFlavor) {
        startDateNullFlavor.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        getLightingCombobox(parent, "Start Date (NullFlavor)", this).selectItem(nullFlavor);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyEventEncoding() {
        eventEncoding.shouldBe(visible, Duration.ofSeconds(30));
        close_btn.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay clickOnSaveButton() {
        save_Btn.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        waitForSpinnerToDisappear();
        waitForPageLoadNew();
        Selenide.sleep(8000);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay clickOnCancelButton() {
        cancel_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyBlankEventWarningMessage() {
        blankEventWarningMessage.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyEventWarningMessage() {
        eventWarningMessage.isDisplayed();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(30)).sendKeys(item);
        Selenide.sleep(2000);
        actions().sendKeys(Keys.ARROW_DOWN).build().perform();
        Selenide.sleep(2000);
        actions().sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public String getSOCValue() {
        return socName_btn.shouldBe(visible, Duration.ofSeconds(5)).getAttribute("value");
    }

    @Override
    public ICaseEventSectionOverlay verifyEventInformationSection() {
        save_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        eventAsReported_Txt.shouldBe(visible).shouldBe(enabled);
        meddraSOC_Txt.shouldBe(visible);
        meddraHLGT_Txt.shouldBe(visible);
        meddraHLT_Txt.shouldBe(visible);
        meddraPT_Txt.shouldBe(visible);
        meddraLLT_Txt.shouldBe(visible);

        diagnosisSymptom_dropdown.shouldBe(visible).shouldBe(enabled);
        startDate_Txt.shouldBe(visible).shouldBe(enabled);
        endDate_Txt.shouldBe(visible).shouldBe(enabled);
        duration_Txt.shouldBe(visible).shouldBe(enabled);

        intensity_DropDown.shouldBe(visible).shouldBe(enabled);
        frequency_DropDown.shouldBe(visible).shouldBe(enabled);
        countryWhereEventOccured_DropDown.shouldBe(visible).shouldBe(enabled);
        medicallyConfirmed_DropDown.shouldBe(visible).shouldBe(enabled);

        termHighlightedByReporter_Chkbox.shouldBe(enabled);
        progressionOfDisease_Chkbox.shouldBe(enabled);
        nonDrugTreatment_Txt.shouldBe(visible).shouldBe(enabled);
        DME_Chkbox.shouldBe(enabled);
        alwaysSerious_Chkbox.shouldBe(enabled);
        outcome_DropDown.shouldBe(visible).shouldBe(enabled);

        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyEventSeriousnessCriteriaSection() {
        nonSerious_Chkbox.shouldBe(enabled);
        medicallySignificant_Chkbox.shouldBe(enabled);
        requiringIntervention_Chkbox.shouldBe(enabled);
        causedProlongedHospitalization_Chkbox.shouldBe(enabled);
        lifeThreatening_Chkbox.shouldBe(enabled);
        resultsInDeath_Chkbox.shouldBe(enabled);
        disablingIncapacitating_Chkbox.shouldBe(enabled);
        congenitalAnomalyBirthDefect_Chkbox.shouldBe(enabled);

        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyHospitalizationSection() {
        save_Btn.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20));
        hospitalName_Txt.shouldBe(visible);
        hospitalCity_Txt.shouldBe(visible);
        hospitalStateOrProvince_Txt.shouldBe(visible);
        hospitalizationStartDateInputField.shouldBe(visible);
        hospitalizationEndDateInputField.shouldBe(visible);
        hospitalizationOngoing_Chkbox.shouldBe(enabled);
        eventCausedHospitalization_Chkbox.shouldBe(enabled);
        hospitalizationProlonged_Chkbox.shouldBe(enabled);

        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay clickOnCreateNewEventHospitalizationButton() {
        createNewEventHospitalizationBtn.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20));
        createNewEventHospitalizationBtn.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay verifyEventSectionCheckbox() {
        Selenide.sleep(10000);
        DME_Chkbox.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true).shouldNot(selected);
        progressionOfDisease_Chkbox.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true).shouldNot(selected);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay setEventStart(String date, String month, String year) {
        startDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        startDate_Txt.sendKeys(date);
        Selenide.sleep(3000);
        startDate_Txt.sendKeys(month);
        Selenide.sleep(3000);
        startDate_Txt.sendKeys(year);
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay saveEventHospitalization() {
        hospitalizationSaveButton.shouldBe(visible).sendKeys(Keys.ENTER);
        hospitalizationSaveButton.shouldNotBe(visible, Duration.ofSeconds(15));
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay checkOtherSerious() {
        otherSerious_Chkbox.shouldBe(visible, Duration.ofSeconds(5)).scrollIntoView(true).shouldBe(enabled);
        if (!(otherSerious_Chkbox.isSelected()))
            otherSerious_Chkbox.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillEventAsReportedWithEncoding(String value) {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(value);
        eventAsReported_Txt.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        SelenideElement dialogBox = $x("//div[@class='slds-modal__container']");
        if (dialogBox.isDisplayed()) {
            SelenideElement saveButton = $x("//div[@class='slds-modal__container']//button[@type='button'][1]");
            saveButton.execute(jsClick());
        }
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay fillEventAsReportedWithoutEncoding(String value) {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(value);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay selectEventOutcome(String outcome) {
        fullViewEditComponent.fillAndSelectInputField("Outcome", outcome);
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    public ICaseEventSectionOverlay selectDropdownOption(String dropdownName, String dropdownOptionName) {
        SelenideElement parentXPath = $x("//span[text()='Event Information']/ancestor::article");
        SelenideElement dropdownInputField = parentXPath.$x(".//label[text()='" + dropdownName + "']/..//input");
        dropdownInputField.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(40)).click();
        SelenideElement dropdownOption = parentXPath.$$x(".//label[text()='" + dropdownName + "']/ancestor::div[@role='combobox']//span[text()='" + dropdownOptionName + "']").find(exactText(dropdownOptionName));
        dropdownOption.shouldBe(visible, Duration.ofSeconds(40)).click();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay clickOnEditButtonForOpenedEvent() {
        editButtonForOpenedEvent.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).click();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay clickOnSaveButtonForOpenedEvent() {
        saveButtonForOpenedEvent.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        JavaScriptFunction.waitForPageLoadNew();
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }
}

