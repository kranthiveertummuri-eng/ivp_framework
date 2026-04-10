package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.ParentFields;

import db.labels.UiSheetLabelsFromSnowflake_D_L;
import data.sobjectfields.PatientFields;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import helpers.DateHelper;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.constans.UIStrings.NULL_FLAVOR_PREFIX;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;

public class PatientFullView implements IPatientFullView {

    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private final SelenideElement expandDeathSectionIcon = $x("//div[contains(@id, '" + LocalizationUtils.translate("DeathDetails") + "_section_open')  and not(@class='disableField')]//button");
    private final SelenideElement dropOutReason = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_D_L.DROPOUT_REASON__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']");
    private final GridComponent gridComponent = new GridComponent(parent);
    private FullViewComponent fullViewComponent = new FullViewComponent(PatientFields.CSR_PATIENT_SOBJECT_NAME);
    private final SelenideElement countryElem = $x(".//p[contains(@id, 'IVPBASE__CSR_Patient__c')]//*[text()='Country']/following-sibling::lightning-formatted-text");

    @Override
    public IPatientFullViewEdit clickOnEditButtonFullView() {
        SelenideElement editBtn = $x("//div[contains(@class,'windowViewMode-maximized active')]//button[text()='"+LocalizationUtils.translate("Edit")+"']");
        editBtn.shouldBe(visible, Duration.ofSeconds(40)).scrollIntoView(true);
        editBtn.shouldBe(enabled, Duration.ofSeconds(40)).scrollIntoView(INLINE_CENTER);
        Selenide.executeJavaScript("arguments[0].click();",editBtn);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyInitialNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Initials (NullFlavor)", nfValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyInitial(String initial) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Initials", initial);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyFirstName(String firstName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Name", firstName);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyMiddleName(String middleName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Middle Name", middleName);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyLastName(String lastName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Name", lastName);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyNumberOfPatient(String numberOfPatient) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Patients", numberOfPatient);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDateOfBirth(String dateOfBirth) {
        if (dateOfBirth == "") {
            getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(ParentFields.DATE_OF_BIRTH.getLabel()), dateOfBirth);
        } else {
            getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(ParentFields.DATE_OF_BIRTH.getLabel()), DateHelper.convertDMYToDMYWithDash(dateOfBirth).toUpperCase());
        }
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDateOfBirthNFValue(String dateOfBirth) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Date of Birth (NullFlavor)", dateOfBirth);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyGenderIdentificationValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.GENDER_IDENTIFICATION, value);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyRaceNullFlavorValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + NULL_FLAVOR_PREFIX), value);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyEthnicityNullFlavorValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.ETHNICITY__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + NULL_FLAVOR_PREFIX), value);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyAgeAtOnset(String age, String ageUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Age at Onset", age, ageUnit);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyAgeGroup(String ageGroup) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Age Group", ageGroup);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyGender(String gender) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Gender", gender);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyGenderNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Gender"+ NULL_FLAVOR_PREFIX, nfValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyWeight(String weight, String weightUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Weight", weight, weightUnit);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyHeight(String height, String heightUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Height", height, heightUnit);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyBMI(String bmi) {
        Assert.assertEquals(fullViewComponent.getFieldText("BMI"), bmi);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyBodyArea(String bodyArea) {
        Assert.assertEquals(fullViewComponent.getFieldText("Body Area [m^2]"), bodyArea);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPregnant(String pregnant) {
        Assert.assertEquals(fullViewComponent.getFieldText("Pregnant"), pregnant);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyLMPDate(String lmpDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate("Last Menstrual Period"), lmpDate);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyBreastFeeding(String breastFeeding) {
        Assert.assertEquals(fullViewComponent.getFieldText("Breastfeeding"), breastFeeding);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyEthnicity(String ethnicity) {
        Assert.assertEquals(fullViewComponent.getFieldText("Ethnicity"), ethnicity);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyStreetAddress(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("Street Address"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyCity(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("City"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyCounty(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("County"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyStateOrProvince(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("State or Province"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPostalCode(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("Postal Code"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPhoneNumber(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getPhoneNumberFieldText("Phone Number"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyEmailAddress(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getEmailFieldText("Email Address"), expectedValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyCountry(String country) {
        Assert.assertEquals(countryElem.getText(), country);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyOccupation(String occupation) {
        Assert.assertEquals(fullViewComponent.getFieldText("Occupation"), occupation);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyCaseSetting(String caseSetting) {
        Assert.assertEquals(fullViewComponent.getFieldText("Case Setting"), caseSetting);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPatientSubjectId(String patientSubjectId) {
        Assert.assertEquals(fullViewComponent.getFieldText("Patient / Subject ID"), patientSubjectId);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyRandomizationNumber(String randomizationNumber) {
        Assert.assertEquals(fullViewComponent.getFieldText("Randomization Number"), randomizationNumber);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyStudyComments(String studyComments) {
        Assert.assertEquals(fullViewComponent.getFieldText("Study Comments"), studyComments);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDateOfDeath(String dateOfDeath) {
        Assert.assertEquals(fullViewComponent.getFieldText("Date of Death"), dateOfDeath);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDropOutReasonLabel() {
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.DROPOUT_REASON__PATIENT__PATIENT_DETAILS.getLocalizedLabel());
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyValueForNFField(String label, String value) {
        Assert.assertEquals(fullViewComponent.getFieldText( LocalizationUtils.translate(label).concat(NULL_FLAVOR_PREFIX)),
                LocalizationUtils.translate(value));
        return UnifiedPageFactory.getPatientFullViewPage();
    }
    @Override
    public IPatientFullView verifyDateOfDeathNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Date of Death"+NULL_FLAVOR_PREFIX, nfValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyWasAnAutopsyPerformed(String wasAnAutopsy) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Was an Autopsy Performed?", wasAnAutopsy);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyWasAnAutopsyPerformedNFValue(String nfValue) {
        getCaseProcessingComponents(ACTIVE_WINDOW_PARENT, this).verifyTextInFullView(parent, "Was an Autopsy Performed?"+NULL_FLAVOR_PREFIX, nfValue);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyAutopsyResultAvailable(String autopsyResult) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Autopsy Results Available?", autopsyResult);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDeathComments(String deathComments) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", deathComments, 0);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyDueDate(String dueDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Due Date", dueDate);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPregnancyType(String pregnancyType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Pregnancy Type", pregnancyType);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyNumberOfFetus(String numberOfFetus) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Fetus(es)", numberOfFetus);
        return UnifiedPageFactory.getPatientFullViewPage();
    }


    @Override
    public IPatientFullView verifyCaseErrorDVCCount(int expectedSize) {
        JavaScriptFunction.waitForPageLoadNew();
        ElementsCollection dvcCount = parent.$$x(".//div[contains(@class,'business_warnings') or contains(@class,'business_errors')]");
        Assert.assertEquals(expectedSize, dvcCount.size());
        return UnifiedPageFactory.getPatientFullViewPage();
    }


    @Override
    public IPatientFullView verifyGestationPeriod(String gestationPeriod, String gestationPeriodUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Gestation Period", gestationPeriod, gestationPeriodUnit);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyPregnancyComments(String pregnancyComments) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", "pregnancyComments");
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView expandDeathDetailsSection() {
        expandDeathSectionIcon.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientLabTestFullViewEdit clickNewPatientsLabTests() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PATIENTS_LAB_TESTS.getText()));
        return UnifiedPageFactory.getPatientLabTestFullViewEdit();
    }

    @Override
    public IPatientMedicalHistoryFullViewEdit clickNewPatientsMedicalHistory() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PATIENTS_MEDICAL_HISTORY.getText()));
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IPatientMedicalHistoryFullView clickOnPatientsMedicalHistoryOnGrid(String itemName) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.PATIENTS_MEDICAL_HISTORY.getText()), itemName);
        return UnifiedPageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public ICauseOfDeathAutopsyFullViewEdit clickNewCauseOfDeathAutopsy() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.CAUSE_OF_DEATH_AUTOPSY.getText()));
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewEditPage();
    }

    //  Prior Vaccine Related Adverse Events
    @Override
    public IPriorVaccineRelatedAdverseEventFullViewEdit clickNewPriorVaccineRelatedAdverseEvents() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS.getText()));
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewEditPage();
    }

    @Override
    public IPatientFullView verifyThatPriorVaccineRelatedAdverseEventsItemIsPresentOnGrid(String itemName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(translate(RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS.getText()), itemName));
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(translate(RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS.getText()), itemName));
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView clickOnPriorVaccineRelatedAdverseEventsOnGrid(String itemName) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.PRIOR_VACCINE_RELATED_ADVERSE_EVENTS.getText()), itemName);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }


    // Patients Product History
    @Override
    public IPatientProductHistoryFullViewEdit clickNewPatientsProductHistory() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PATIENTS_PRODUCTS_HISTORY.getText()));
        return UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public IPatientFullView verifyThatPatientsProductHistoryIsEncoded(String itemName) {
        Assert.assertTrue(gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.PATIENTS_PRODUCTS_HISTORY.getText()), itemName));
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientFullView verifyThatPatientsProductHistoryIsEncoded(String itemName, boolean shouldBeEncoded) {
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.PATIENTS_PRODUCTS_HISTORY.getText()), itemName), shouldBeEncoded);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientProductHistoryFullView clickOnPatientsProductHistoryOnGrid(String itemName) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.PATIENTS_PRODUCTS_HISTORY.getText()), itemName);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    //  Patient's Vaccine History
    @Override
    public IPatientVaccineHistoryFullViewEdit clickNewPatientVaccineHistory() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(LocalizationUtils.translate(RelatedList.PATIENTS_VACCINE_HISTORY.getText())), TimeUtils.TIMEOUT_XXL);
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PATIENTS_VACCINE_HISTORY.getText()));
        return UnifiedPageFactory.getPatientVaccineHistoryFullViewEdit();
    }

    @Override
    public IPatientFullView verifyThatPatientVaccineHistoryItemIsPresentOnGrid(String itemName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.PATIENTS_VACCINE_HISTORY.getText()), itemName));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(translate(RelatedList.PATIENTS_VACCINE_HISTORY.getText()), itemName));
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientVaccineHistoryFullView clickOnPatientVaccineHistoryOnGrid(String itemName) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.PATIENTS_VACCINE_HISTORY.getText()), itemName);
        return UnifiedPageFactory.getPatientVaccineHistoryFullView();
    }

    @Override
    public ICauseOfDeathAutopsyFullView clickOnCauseOfDeathAutopsyInGrid(String causeOfDeathAutopsy) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.CAUSE_OF_DEATH_AUTOPSY.getText()), causeOfDeathAutopsy);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewPage();
    }

    @Override
    public IPatientFullView verifyAge(int value) {
        return verifyNumberField(String.valueOf(value), "Age at Onset");
    }

    @Override
    public IPatientFullView verifyAgeUnit(String value) {
        return verifyField(value, "Age at Onset [Unit]");
    }

    @Override
    public IPatientFullView verifyGestationPeriod(int value) {
        return verifyNumberField(String.valueOf(value), "Gestation Period");
    }

    @Override
    public IPatientFullView verifyGestationPeriodUnit(String value) {
        return verifyField(value, "Gestation Period [Unit]");
    }

    @Override
    public IPatientFullView verifyWeight(double value) {
        return verifyNumberField(String.valueOf(value), LocalizationUtils.translate("Weight"));
    }

    @Override
    public IPatientFullView verifyHeight(double value) {
        return verifyNumberField(String.valueOf(value), LocalizationUtils.translate("Height"));
    }

    @Override
    public IPatientFullView verifyPatientComment(String value) {
        return verifyField(value, "Comments");
    }

    @Override
    public IPatientFullView verifyRace(List<String> expectedRaces) {
        JavaScriptFunction.waitForHTML(); waitABit();
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel()).split(";").length == expectedRaces.size());
        List<String> actualRaces = Arrays.asList(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel()).split(";"));
        Assert.assertEqualsNoOrder(actualRaces, expectedRaces, "Races do not match. Expected: " + expectedRaces + " Actual: " + actualRaces);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    private IPatientFullView verifyField(final String value, final String fieldName) {
        Assert.assertEquals(fullViewComponent.getFieldText(fieldName), value);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    private IPatientFullView verifyNumberField(final String value, final String fieldName) {
        Assert.assertEquals(fullViewComponent.getNumberFieldText(fieldName), value);
        return UnifiedPageFactory.getPatientFullViewPage();
    }
}
