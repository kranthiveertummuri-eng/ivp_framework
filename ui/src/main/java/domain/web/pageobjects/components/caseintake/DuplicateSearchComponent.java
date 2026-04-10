package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.SeleniumUtils;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.constans.UIStrings.*;
import static data.enums.caseintake.Button.CREATE_NEW_CASE;
import static data.enums.caseintake.Button.SEARCH;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class DuplicateSearchComponent<T> implements IDuplicateSearchComponent<T> {
    private final T page;
    private final SelenideElement parent, duplicateSearchParent, reporterParent, eventParent, productParent, reporterFirstName, reporterLastName, reporterCountry,
            caseCategory, caseType, localReceiptDate, countryOfIncidence, workflowStatus, caseOverviewParent, patientParent, patientFirstName, patientInitials, ageAtOnset, ageAtOnsetUnit, patientGender, patientSubjectID, patientDateOfBirth,
            patientLastName, eventAsReported, ptText, productName, genericNameInput, simpleSearch, simpleSearchCheckbox, clearAllButton, eventStartDate, studyProtocolID, studyParent, referenceType, referenceID, referenceParent,
            referenceIVPCaseID, searchButton, compareButtonDupSearch;

    public DuplicateSearchComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.duplicateSearchParent = parent.$x(".//article[contains(@class,'DuplicateSearchScreen')]");
        this.reporterParent = $x("//span[text()='Reporter']").closest("div");
        this.caseOverviewParent = duplicateSearchParent.$x(".//span[text()='" + Section.CASE_OVERVIEW.getValue() + "']").closest("div");
        this.patientParent = duplicateSearchParent.$x(".//span[text()='" + Section.PATIENT.getValue() + "']").closest("div");
        this.studyParent = duplicateSearchParent.$x(".//span[text()='" + Section.STUDY.getValue() + "']").closest("div");
        this.referenceParent = duplicateSearchParent.$x(".//span[text()='" + Section.REFERENCES.getValue() + "']").closest("div");
        this.eventParent = duplicateSearchParent.$x(".//span[text()='Event']").closest("div");
        this.productParent = $x("//span[text()='Product']").closest("div");
        this.reporterFirstName = reporterParent.$x(".//label[text()='First Name']").parent().$x(".//input");
        this.reporterLastName = reporterParent.$x(".//label[text()='Last Name']").parent().$x(".//input");
        this.reporterCountry = reporterParent.$x(".//span[text()='Country']").parent().$x(".//lightning-formatted-text");
        this.caseCategory = caseOverviewParent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_A_C.CASE_CATEGORY__CASE_OVERVIEW__NA.getLocalizedLabel() + "']").parent().$x(".//lightning-formatted-text");
        this.caseType = caseOverviewParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_A_C.CASE_TYPE__CASE_OVERVIEW__NA.getLocalizedLabel() + "']").closest("div").$x(".//select");
        this.countryOfIncidence = caseOverviewParent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_A_C.COUNTRY_OF_INCIDENCE__CASE_OVERVIEW__NA.getLocalizedLabel() + "']").parent().$x(".//lightning-formatted-text");
        this.localReceiptDate = caseOverviewParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.LOCAL_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel() + "']").parent().$x(".//input");
        this.workflowStatus = caseOverviewParent.$x(".//span[text()='" + WORKFLOW_STATUS + "']").parent().$x(".//lightning-formatted-text");
        this.patientFirstName = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.patientLastName = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.patientInitials = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.INITIALS__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.ageAtOnset = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_A_C.AGE_AT_ONSET__PATIENT__PATIENT_GRID.getLocalizedLabel() + "']").parent().$x(".//input");
        this.ageAtOnsetUnit = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_A_C.AGE_AT_ONSET_UNIT__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").closest("div").$x(".//select");
        this.patientGender = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.GENDER__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").closest("div").$x(".//select");
        this.patientSubjectID = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.PATIENT_SUBJECT_ID__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.patientDateOfBirth = patientParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_D_L.DATE_OF_BIRTH__PARENT__PARENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.eventAsReported = eventParent.$x(".//span[text()='Event As Reported']").closest("div").$x(".//select");
        this.ptText = eventParent.$x(".//label[text()='PT']").parent().$x(".//input");
        this.eventStartDate = eventParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.START_DATE__EVENT__EVENT_INFORMATION.getLocalizedLabel() + "']").parent().$x(".//input");
        this.studyProtocolID = studyParent.$x(".//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.PROTOCOL_ID__STUDY_BROWSER__RESULTS.getLocalizedLabel() + "']").parent().$x(".//input");
        this.productName = productParent.$x(".//span[text()='Product Name']").closest("div").$x(".//select");
        this.genericNameInput = productParent.$x(".//label[text()='Generic Name']").parent().$x(".//input");
        this.simpleSearch = duplicateSearchParent.$x(".//span[contains(@class,'slds-checkbox_faux')]");
        this.simpleSearchCheckbox = duplicateSearchParent.$$("label").findBy(text("Simple Search")).parent().$x(".//input");
        this.clearAllButton = parent.$$("button").findBy(text("Clear All"));
        this.referenceIVPCaseID = parent.$$("label").findBy(text("Case Number")).parent().$x(".//input");
        this.searchButton = parent.$x(".//button[text()='Search']");
        this.compareButtonDupSearch = parent.$x(".//button[normalize-space()='Compare']");
        this.referenceType = referenceParent.$x(".//label[contains(text(),'" + UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__REFERENCES.getLocalizedLabel() + "')]").parent().$x(".//input");
        this.referenceID = referenceParent.$x(".//label[text()='" + REFERENCE_ID + "']").parent().$x(".//input");
    }

    @Override
    public ICreateNewCaseOverlay createNewCase() {
        getButtonByName(duplicateSearchParent, CREATE_NEW_CASE).shouldBe(Condition.enabled, Duration.ofSeconds(60)).execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeCreateNewCaseOverlay();
    }

    @Override
    public IDuplicateSearchComponent clickSearchBtn() {
        getButtonByName(duplicateSearchParent, SEARCH).shouldBe(Condition.enabled).execute(jsClick());
        waitForSpinnerToDisappear(200000);
        return this;
    }

    @Override
    public IDuplicateSearchComponent<T> isDuplicateSearchComponentDisplayed() {
        verifyElementDisplayed(duplicateSearchParent, true);
        return this;
    }

    @Override
    public IDuplicateSearchComponent verifyReporterFirstNameFilled(String firstName) {
        assertThat(reporterFirstName.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(firstName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyReporterLastNameFilled(String lastName) {
        assertThat(reporterLastName.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(lastName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyReporterCountryFilled(String country) {
        assertThat(reporterCountry.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(country);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyCaseCategoryFilled(String category) {
        assertThat(caseCategory.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(category);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyCaseTypeFilled(String type) {
        assertThat(caseType.scrollIntoView(SeleniumUtils.INLINE_CENTER).getText()).isEqualTo(type);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyCountryOfIncidenceFilled(String country) {
        assertThat(countryOfIncidence.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(country);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyLocalReceiptDateFilled(String date) {
        assertThat(localReceiptDate.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(date);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyWorkflowStatusFilled(String status) {
        assertThat(workflowStatus.scrollIntoView(SeleniumUtils.INLINE_CENTER).getText()).isEqualTo(status);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientFirstNameFilled(String firstName) {
        assertThat(patientFirstName.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(firstName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientLastNameFilled(String lastName) {
        assertThat(patientLastName.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(lastName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientInitialsFilled(String initials) {
        assertThat(patientInitials.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(initials);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientDateOfBirthFilled(String date) {
        assertThat(patientDateOfBirth.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(date);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientAgeAtOnsetFilled(String age) {
        assertThat(ageAtOnset.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(age);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientAgeAtOnsetUnitFilled(String age) {
        assertThat(ageAtOnsetUnit.scrollIntoView(SeleniumUtils.INLINE_CENTER).getText()).isEqualTo(age);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientGenderFilled(String gender) {
        assertThat(patientGender.scrollIntoView(SeleniumUtils.INLINE_CENTER).getText()).isEqualTo(gender);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPatientSubjectIDFilled(String id) {
        assertThat(patientSubjectID.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(id);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyEventStartDateFilled(String date) {
        assertThat(eventStartDate.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(date);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyStudyProtocolIDFilled(String id) {
        assertThat(studyProtocolID.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(id);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyReferenceTypeFilled(String type) {
        assertThat(referenceType.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(type);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyReferenceIDFilled(String id) {
        assertThat(referenceID.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(id);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyFieldLabelNotPresent(String fieldLabel) {
        duplicateSearchParent.$x(".//label[text()='" + fieldLabel + "']").shouldNotBe(visible);
        duplicateSearchParent.$x(".//span[text()='" + fieldLabel + "']").shouldNotBe(visible);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyFieldLabelPresent(String fieldLabel) {
        duplicateSearchParent.$x(".//label[text()='" + fieldLabel + "']").shouldBe(visible);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyEventAsReportedFilled(String event) {
        assertThat(eventAsReported.scrollIntoView(SeleniumUtils.INLINE_CENTER).getSelectedText()).isEqualTo(event);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyPTFilled(String pt) {
        assertThat(ptText.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(pt);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyProductNameFilled(String product) {
        assertThat(productName.scrollIntoView(SeleniumUtils.INLINE_CENTER).getSelectedText()).isEqualTo(product);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent verifyGenericNameFilled(String genericName) {
        assertThat(genericNameInput.scrollIntoView(SeleniumUtils.INLINE_CENTER).getValue()).isEqualTo(genericName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent checkSimpleSearch() {
        if (!simpleSearchCheckbox.isSelected())
            simpleSearchCheckbox.execute(jsClick());
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent fillReporterFirstName(String firstName) {
        reporterFirstName.setValue(firstName);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent clickOnClearAllButton() {
        clearAllButton.shouldBe(visible, Duration.ofSeconds(60)).shouldBe(enabled, Duration.ofSeconds(60));
        clearAllButton.scrollIntoView(true);
        clearAllButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent fillCaseID(String IVPCaseID) {
        referenceIVPCaseID.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).setValue(IVPCaseID);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent clickOnSearchButton() {
        searchButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20));
        searchButton.scrollIntoView(true);
        searchButton.execute(jsClick());
        waitForSpinnerToDisappear(120000);
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }

    @Override
    public IDuplicateSearchComponent clickOnCompareButton() {
        compareButtonDupSearch.shouldBe(visible, Duration.ofSeconds(80)).scrollIntoView(true);
        compareButtonDupSearch.scrollIntoView(true);
        compareButtonDupSearch.execute(jsClick());
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, page);
    }
}