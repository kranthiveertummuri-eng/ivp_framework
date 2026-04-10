package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.EnumUtil;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static data.enums.caseintake.Elements.*;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class CaseEventOverlay implements ICaseEventOverlay {
    private final SelenideElement parent = $$("h1").find(text("Case Event")).closest(".modal-container");
    private final ICPOverlayTemplate caseEventOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement cancelButton = parent.$$("button").find(attribute("title", CANCEL.getName())),
            saveButton = parent.$$("button").find(attribute("title", SAVE.getName())),
            startDateField = $x("//label[text()='Start Date']").parent().$x(".//input"),
            endDateField = $x("//label[text()='End Date']").parent().$x(".//input"),
            eventAsReportedField = $x("//label[text()='Event As Reported']").parent().$x(".//input"),
            medDraSOCField = parent.$x(".//label[text()='Event - MedDRA SOC']").parent().$x(".//input"),
            medDraHLGTField = parent.$x(".//label[text()='Event - MedDRA HLGT']").parent().$x(".//input"),
            medDraHLTField = parent.$x(".//label[text()='Event - MedDRA HLT']").parent().$x(".//input"),
            medDraPTField = parent.$x(".//label[text()='Event - MedDRA PT']").parent().$x(".//input"),
            medDraLLTField = parent.$x(".//label[text()='Event - MedDRA LLT']").parent().$x(".//input"),
            diagnosisDropdown = parent.$x(".//label[text()='Diagnosis / Symptom']").parent().$x(".//button"),
            outcomeField = parent.$x(".//label[text()='Outcome']").parent().$x(".//button"),
            eventAsReportedMedDRA = parent.$x(".//label[text() = 'Event As Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[@title = 'MedDRA Launcher']"),
            warningSeriosnessArea = parent.$x(".//*[@class = 'slds-section slds-is-open custom-validity-business_warnings_section']"),

            closeButton = $x(".//button[text()='" + UIStrings.CLOSE + "']");
    private final SelenideElement aesiEventOverrideJustification = $x("//label[text()='" + UiSheetLabelsFromSnowflake_A_C.AESI_EVENT_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel() + "']").parent().$x(".//textarea");
    private final SelenideElement dmeOverrideJustification = $x("//label[text()='" + UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel() + "']").parent().$x(".//textarea");

    @Override
    public ICaseEventOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> caseEventOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> caseEventOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyComboboxFieldsDisabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> caseEventOverlay.verifyComboboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyComboboxFieldsEnabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> caseEventOverlay.verifyComboboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> caseEventOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> caseEventOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyCheckboxSelected(CaseEventOverlayFields checkbox, boolean isSelected) {
        caseEventOverlay.verifyCheckboxIsSelected(checkbox.getName(), isSelected);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay clickCheckbox(CaseEventOverlayFields checkbox) {
        caseEventOverlay.clickCheckbox(checkbox.getName());
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay selectDiagnosis(String value) {
        diagnosisDropdown.execute(jsClick());
        parent.$$x(".//span").find(exactText(value)).execute(jsClick());
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay isCheckboxExist(CaseEventOverlayFields checkbox, boolean isExist) {
        caseEventOverlay.verifyIsCheckboxExist(checkbox.getName(), isExist);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay isCheckboxEnabled(CaseEventOverlayFields checkbox, boolean isEnabled) {
        caseEventOverlay.verifyIsCheckboxEnabled(checkbox.getName(), isEnabled);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyCheckboxFieldsDisabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(CHECKBOX.getName()))
                .forEach(r -> caseEventOverlay.verifyCheckboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyCheckboxFieldsEnabled() {
        EnumUtil.getEnumString(CaseEventOverlayFields.class, r -> r.getKey().equals(CHECKBOX.getName()))
                .forEach(r -> caseEventOverlay.verifyCheckboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyAllFieldsDisabled() {
        verifyInputFieldsDisabled();
        verifyComboboxFieldsDisabled();
        verifyTextareaFieldsDisabled();
        verifyCheckboxFieldsDisabled();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyAllFieldsEnabled() {
        verifyInputFieldsEnabled();
        verifyComboboxFieldsEnabled();
        verifyTextareaFieldsEnabled();
        verifyCheckboxFieldsEnabled();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay fillStartDate(String startDate) {
        startDateField.setValue(startDate).pressEnter();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay fillEndDate(String endDate) {
        endDateField.setValue(endDate).pressEnter();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay fillEventAsReported(String eventAsReported) {
        eventAsReportedField.sendKeys(eventAsReported);
        initiateUserAutoCoding();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay fillOutcome(String outcomeValue) {
        outcomeField.execute(jsClick());
        parent.$$x(".//span").find(exactText(outcomeValue)).execute(jsClick());
        return CaseIntakePageFactory.getCaseEventOverlay();
    }


    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage save() {
        waitForHTML();
        saveButton.execute(JavaScriptFunction.jsClick());
        saveButton.shouldNotBe(enabled);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void initiateUserAutoCoding() {
        eventAsReportedField.pressEnter();
        closeButton.shouldBe(exist,Duration.ofSeconds(30)).click();
    }

    @Override
    public ICaseEventOverlay verifyEventAsReportedEndDate(String expectedValue) {
        eventAsReportedField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyMedDraSOC(String expectedValue) {
        medDraSOCField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyMedDraHLGT(String expectedValue) {
        medDraHLGTField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyMedDraHLT(String expectedValue) {
        medDraHLTField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyMedDraPT(String expectedValue) {
        medDraPTField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyMedDraLLT(String expectedValue) {
        medDraLLTField.shouldHave(value(expectedValue));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyEventWarningDisplayed(String warningText, boolean isDisplayed) {
        verifyElementDisplayed($$("li").findBy(exactText(warningText)), isDisplayed);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        eventAsReportedMedDRA.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public ICaseEventOverlay verifyEventMedDRALLT(String encodedValue) {
        Selenide.sleep(1500);
        String value = parent.$x(".//label[text() = 'Event - MedDRA LLT']/../..").shouldBe(visible).getAttribute("title");
        assertEquals(value, encodedValue, "Event - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text() = '%s']", field, errorMessage);
        if (isDisplayed) {
            parent.$x(errorLocator).shouldBe(cssValue("color", "rgba(255, 181, 52, 1)"));
        } else {
            parent.$x(errorLocator).shouldBe(not(visible));
        }
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public CaseEventOverlay waitUntilModalWindowDisappeared() {
        parent.shouldNotBe(visible, Duration.ofSeconds(10));
        return this;
    }

    @Override
    public ICaseEventOverlay isWarningMessageDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(warningSeriosnessArea, isDisplayed);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyStartDate(String startDate) {
        startDateField.shouldHave(Condition.value(startDate));
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay setAesiEventOverrideJustification(String value) {
        aesiEventOverrideJustification.setValue(value);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay setDMEOverrideJustification(String value) {
        dmeOverrideJustification.setValue(value);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay setDME(Boolean value) {
        clickCheckbox(CaseEventOverlayFields.DME);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay setAesiEvent(Boolean value) {
        clickCheckbox(CaseEventOverlayFields.AESI_EVENT);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay setIarAndIrr(Boolean value) {
        clickCheckbox(CaseEventOverlayFields.IAR_IRR);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum CaseEventOverlayFields {
        EVENT_AS_REPORTED(INPUT.getName(), "Event as Reported"),
        SDC_NAME(INPUT.getName(), "SOC Name"),
        HLGT_NAME(INPUT.getName(), "HLGT Name"),
        HLT_NAME(INPUT.getName(), "HLT Name"),
        PT_NAME(INPUT.getName(), "PT Name"),
        LLT_NAME(INPUT.getName(), "LLT Name"),
        START_DATE(INPUT.getName(), "Start Date"),
        END_DATE(INPUT.getName(), "End Date"),
        DURATION(INPUT.getName(), "Duration"),
        UNIT(INPUT.getName(), "Unit"),
        INTENSITY(INPUT.getName(), "Intensity"),
        FREQUENCY(INPUT.getName(), "Frequency"),
        COUNTRY_WHERE_EVENT_OCCURRED(INPUT.getName(), "Country where Event occurred"),
        OUTCOME(INPUT.getName(), "Outcome"),
        DIAGNOSTIC(COMBOBOX.getName(), "Diagnosis / Symptom"),
        MEDICALLY_CONFIRMED(COMBOBOX.getName(), "Medically confirmed"),
        PROGRESSION_OF_DISEASE(CHECKBOX.getName(), "Progression of Disease"),
        TERM_HIGHLIGHTED_BY_REPORTER(CHECKBOX.getName(), "Term Highlighted by Reporter"),
        ALWAYS_SERIOUS(CHECKBOX.getName(), "Always Serious"),
        DME(CHECKBOX.getName(), "DME"),
        SERIOUS(CHECKBOX.getName(), "Serious"),
        NOT_SERIOUS(CHECKBOX.getName(), "Non-Serious"),
        LIFE_TREATENING(CHECKBOX.getName(), "Life Threatening"),
        MEDICALLY_SIGNIFICANT(CHECKBOX.getName(), "Medically Significant"),
        RESULTS_IN_DEATH(CHECKBOX.getName(), "Results in Death"),
        REQUIRING_INTERVENTION(CHECKBOX.getName(), "Requiring Intervention"),
        DISABLING_INCAPACITATING(CHECKBOX.getName(), "Disabling / Incapacitating"),
        CAUSED_PROLONGED(CHECKBOX.getName(), "Caused / Prolonged Hospitalization"),
        CONGENITAL_ANOMALY(CHECKBOX.getName(), "Congenital Anomaly / Birth Defect"),
        NON_DRUG_TREATMENT(TEXTAREA.getName(), "Non-Drug Treatment"),
        OTHER_SERIOUS(CHECKBOX.getName(), "Other Serious"),
        AESI_EVENT(CHECKBOX.getName(), "AESI Event"),
        IAR_IRR(CHECKBOX.getName(), "IAR/IRR");

        public final String key;
        public final String name;
    }
}
