package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import lombok.extern.java.Log;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import org.openqa.selenium.Keys;
import data.sobjectfields.PatientFields;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import data.models.caseintake.PatientComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.*;

import java.util.Objects;
import java.util.stream.Collectors;


import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Elements.*;
import static data.enums.caseintake.Elements.COMBOBOX;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.TimeUtils.waitABit;

@Log
public class PatientFullViewEdit implements IPatientFullViewEdit {

    private final SelenideElement parent = $x("//article[.//div[contains(@id,'PatientDetails_section_details')]]");

    private final ICPOverlayTemplate patientOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement patientParent = $x("//div[contains(@class,'slds-modal__content slds-p-around--medium')]");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(PatientFields.CSR_PATIENT_SOBJECT_NAME);

    private final SelenideElement firstName = parent.$$("span").findBy(text("First Name")).parent().$x(".//input");
    private final SelenideElement middleName = parent.$$("label").findBy(text("Middle Name")).parent().$x(".//input");
    private final SelenideElement lastName = parent.$$("label").findBy(text("Last Name")).parent().$x(".//input");
    private final SelenideElement noOfPatients = $x("//label[text()='Number of Patients']/following-sibling::div/input");
    private final SelenideElement dob = $x("//input[contains(@name,'__Birth_Date__c')]");
    private final SelenideElement ageAtOnset = parent.$$("label").findBy(text("Age at Onset")).parent().$x(".//input");
    private final SelenideElement ageUnit = parent.$$("label").findBy(text("Unit")).parent().$x(".//input[contains(@name, 'Age_Unit')]");

    private final SelenideElement ageGroup = parent.$$("label").findBy(text("Age Group")).parent().$x(".//input");
    private final SelenideElement gender = parent.$x(".//*[text()='" + UiSheetLabelsFromSnowflake_D_L.GENDER__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']//parent::*//button[contains(@class,'slds-combobox__input')]");
    private final SelenideElement dropoutReason = parent.$x(".//*[text()='" + UiSheetLabelsFromSnowflake_D_L.DROPOUT_REASON__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']//parent::*//button[contains(@class,'slds-combobox__input')]");
    private final SelenideElement weight = parent.$$("label").findBy(text("Weight")).parent().$x(".//input");
    private final SelenideElement weightUnit = parent.$$("label").findBy(text("Unit")).parent().$x(".//input[contains(@name, 'Weight_Unit')]");
    private final SelenideElement height = parent.$$("label").findBy(text("Height")).parent().$x(".//input");
    private final SelenideElement heightUnit = parent.$$("label").findBy(text("Unit")).parent().$x(".//input[contains(@name, 'Height_Unit')]");

    private final SelenideElement lmp = $x("//input[contains(@name,'__LMP_Date__c')]");
    private final SelenideElement genderLabel = $x(".//label[text()='" + LocalizationUtils.translate("Gender") + "']");

    private final SelenideElement streetAddress = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement city = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_A_C.CITY__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement county = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_A_C.COUNTY__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement stateOrProvince = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement postalCode = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.POSTAL_CODE__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement phoneNumber = parent.$x(".//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.PHONE_NUMBER__PATIENT__PATIENT_DETAILS.getLocalizedLabel() + "']").parent().$x(".//input");

    private final SelenideElement bmi = parent.$$("label").findBy(text("BMI")).parent().$x(".//input");
    private final SelenideElement bodyArea = parent.$$("label").findBy(text("Body Area [m^2]")).parent().$x(".//input");
    private final SelenideElement occupation = parent.$$("label").findBy(text("Occupation")).parent().$x(".//input");
    private final SelenideElement patSubjectID = parent.$$("label").findBy(text("Patient / Subject ID")).parent().$x(".//input");
    private final SelenideElement randomNum = parent.$$("label").findBy(text("Randomization Number")).parent().$x(".//input");
    private final SelenideElement studyComments = parent.$$("label").findBy(text("Study Comments")).parent().$x("*//textarea[contains(@name, 'Study_Comment_EN')]");

    private final SelenideElement pregnant_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'Pregnant__c')]");
    private final SelenideElement lmp_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'LMP_Date__c')]");
    private final SelenideElement breastfeeding_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'Breastfeeding__c')]");

    //Pregnancy Details
    private final SelenideElement lastMenstrualPeriod = parent.$x(".//label[text()='Last Menstrual Period']").parent().$x(".//input");
    private final SelenideElement pregSection_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'sPregnancy')]");
    private final SelenideElement pregSection_enabled = parent.$x(".//div[not(contains(@class, 'disableField')) and contains(@id, 'sPregnancy')]");
    private final SelenideElement dueDate = $x("//input[contains(@name,'__Due_Date__c')]");
    private final SelenideElement numOfFetus = $x("//*[text()='Number of Fetus(es)']/parent::*//input[contains(@name,'Number_of_Fetus')]");
    private final SelenideElement pregComments = $x("//div[contains(@id, 'Pregnancy')]//*[text()='Comments']/parent::*//textarea[contains(@name, 'Comment') and not(contains(@name, 'Death'))]");

    //Death Details
    private SelenideElement dod = $x("//input[contains(@name,'__Death_Date__c')]");
    private SelenideElement dodNewEditForm = patientParent.$x(".//*[text()='" + LocalizationUtils.translate("Date of Death") + "']/parent::*//input");
    private final SelenideElement pds_comments = parent.$$("label").findBy(text("Comments")).parent().$x("*//textarea[contains(@name, 'Death_Comment')]");
    private final SelenideElement pds_disabled = parent.$x(".//div[@class='disableField' and contains(@id, 'DeathDetails')]");
    private final SelenideElement pds_enabled = parent.$x(".//div[contains(@id, 'DeathDetails') and not(@class='disableField')]");
    private final SelenideElement deathSection = $x("//span[text()='" + LocalizationUtils.translate("Death Details") + "']/parent::*/child::div[1]/button");
    private final SelenideElement autospyperformToggle = $x("//input[contains(@name,'Autopsy_Done__c_NF_Toggle')]");
    private final SelenideElement expandDeathSectionIcon = $x("//div[contains(@id, '" + LocalizationUtils.translate("DeathDetails") + "_section_open')  and not(@class='disableField')]//button");
    private final SelenideElement dateofDeathToggle = $x("//div[contains(@id,'Death_Date__c')]//input[contains(@name,'NF_Toggle')]");
    private final SelenideElement fullviewSave = $x("//button[@type='submit']");
    private final SelenideElement email = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.EMAIL_ADDRESS) + "']/parent::*//input");
    private final SelenideElement cancelButton = parent.$x(".//button[text()='" + CANCEL.getName() + "']");
    private final SelenideElement gender_Identification = parent.$x(".//div//span[text()='" + LocalizationUtils.translate(UIStrings.GENDER_IDENTIFICATION) + "']//following-sibling::div//select");

    @Override
    public IPatientFullViewEdit clickDateofdeathToggle() {
        dateofDeathToggle.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit clickSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }


    @Override
    public IPatientFullViewEdit clickAutospyperformToggle() {
        autospyperformToggle.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit clickDeathSection() {
        Selenide.sleep(2000);
        deathSection.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectInitialNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Initial", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Initial", nfValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setInitial(String initialValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.INITIALS, initialValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setEmail(String emailID) {
        fullViewEditComponent.setValueToInputField(PatientFields.EMAIL_ADDRESS, emailID);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setFirstName(String firstNameValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.FIRST_NAME, firstNameValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setMiddleName(String middleNameValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.MIDDLE_NAME, middleNameValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setLastName(String lastNameValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.LAST_NAME, lastNameValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setNumberOfPatient(String numberOfPatientValue) {
        noOfPatients.shouldBe(visible, Duration.ofSeconds(3)).setValue(numberOfPatientValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit clearNumberOfPatient() {
        Selenide.sleep(4000);
        noOfPatients.should(visible, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkNumberOfPatientFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Number_Of_Patients__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setDateOfBirth(String dateOfBirthValue) {
        dob.shouldBe(visible, Duration.ofSeconds(30)).clear();
        dob.sendKeys(dateOfBirthValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyDATEErrorMessage(String dvcMessage) {

        $x("//*[text()='" + dvcMessage + "']")
                .shouldBe(visible, Duration.ofSeconds(25))
                .scrollIntoView(SeleniumUtils.INLINE_CENTER)
                .exists();

        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectDateOfBirthNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Birth", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Birth", nfValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setAgeAtOnset(String age, String ageUnitValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.AGE, age);
        getCaseProcessingComponents(parent, PatientFields.AGE_AT_ONSET_UNIT.getLabel(), this).selectItem(ageUnitValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectAgeGroup(String ageGroupValue) {
        getCaseProcessingComponents(parent, PatientFields.AGE_GROUP.getLabel(), this).selectItem(ageGroupValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectPatientGender(String patientGender) {
        selectItem($("div.slds-modal__content.slds-p-around--medium"), ".//label[text()='" + LocalizationUtils.translate("Gender") + "']", patientGender);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    public void selectItem(SelenideElement parent, String comboBoxLabelXpath, String item) {
        SelenideElement comboboxInput = parent.$x(comboBoxLabelXpath).parent().$x(".//input");
        comboboxInput.sendKeys(item);
        Selenide.sleep(2000);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).sendKeys(Keys.TAB).build().perform();
    }

    @Override
    public IPatientFullViewEdit selectGender(String genderValue) {
        gender.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        SelenideElement justificationElement = $x(".//lightning-base-combobox-item//span[text() = '" + genderValue + "']");
        justificationElement.shouldHave(enabled).click();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectGenderNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Gender", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Gender", nfValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setWeight(String weight, String weightUnitValue) {
        fullViewEditComponent.setValueToInputField(PatientFields.WEIGHT, weight);
        getCaseProcessingComponents(parent, PatientFields.WEIGHT_UNIT.getLabel(), this).selectItem(weightUnitValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }


    @Override
    public IPatientFullViewEdit setWeightUnit(String label, String unitValue) {
        return setUnit(label, unitValue);
    }

    @Override
    public IPatientFullViewEdit setHeightUnit(String label, String unitValue) {
        return setUnit(label, unitValue);
    }

    @Override
    public IPatientFullViewEdit setAgeAtVaccination(String label, String unitValue) {
        return setUnit(label, unitValue);
    }

    @Override
    public IPatientFullViewEdit setAgeAtOnSet(String label, String unitValue) {
        return setUnit(label, unitValue);
    }

    @Override
    public IPatientFullViewEdit setGestationPeriodValue(String label, String unitValue) {
        return setUnit(label, unitValue);
    }


    @Override
    public IPatientFullViewEdit setUnit(String label, String unitValue) {
        SelenideElement comboUnitEle = $x(".//*[text()='" + LocalizationUtils.translate(label) + " [" + LocalizationUtils.translate("Unit") + "]']/parent::*//input");
        if (unitValue.length() > 1) {
            comboUnitEle.setValue(unitValue);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER, Keys.TAB).build().perform();
        }
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setHeight(String height, String heightUnitValue) {
        SelenideElement comboTextEle = $x(".//*[text()='" + LocalizationUtils.translate("Height") + "']/parent::*//input");
        SelenideElement comboUnitEle = $x(".//*[text()='" + LocalizationUtils.translate("Height") + " [" + LocalizationUtils.translate("Unit") + "]']/parent::*//input");
        comboTextEle.shouldBe(visible, Duration.ofSeconds(40)).setValue(height);
        if (heightUnitValue.length() > 1) {
            comboUnitEle.setValue(heightUnitValue);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        }
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectPregnantValue(String patientPregnantValue) {

        SelenideElement combobox = $x("//div[contains(@class,'modal-body')]//label[text()='" + LocalizationUtils.translate(UIStrings.PREGNANT) + "']/parent::*//button")
                .shouldBe(visible, Duration.ofSeconds(20));
        combobox.scrollIntoView(false).execute(jsClick());
        SelenideElement element = $$x("//div[contains(@class,'modal-body')]//label[text()='" + LocalizationUtils.translate(UIStrings.PREGNANT) + "']/parent::* //lightning-base-combobox-item")
                .find(exactText(LocalizationUtils.translate(patientPregnantValue)));
        element.shouldBe(exist, Duration.ofSeconds(20)).scrollIntoView(true);
        element.execute(jsClick());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setBMI(String bmiValue) {
        bmi.shouldBe(visible, Duration.ofSeconds(3)).setValue(bmiValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setBodyArea(String bodyAreaValue) {
        bodyArea.shouldBe(visible, Duration.ofSeconds(3)).setValue(bodyAreaValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectPregnant(String pregnantValue) {
        getCaseProcessingComponents(parent, LocalizationUtils.translate("Pregnant"), this)
                .selectItem(LocalizationUtils.translate(pregnantValue));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setLMPDate(String lmpDateValue) {
        lmp.shouldBe(visible, Duration.ofSeconds(30)).clear();
        lmp.sendKeys(lmpDateValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectBreastFeeding(String breastFeedingValue) {
        getCaseProcessingComponents(parent, "Breastfeeding", this).selectItem(breastFeedingValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkLMPFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "LMP_Date__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkBreastFeedingFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Breastfeeding__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkPregnancyFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Pregnant__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectEthnicity(String ethnicityValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Ethnicity", ethnicityValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectCountry(String countryValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Country", countryValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setOccupation(String occupationValue) {
        occupation.shouldBe(visible, Duration.ofSeconds(3)).setValue(occupationValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectCaseSetting(String caseSettingValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Case Setting", caseSettingValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setPatientSubjectId(String patientSubjectIdValue) {
        patSubjectID.shouldBe(visible, Duration.ofSeconds(3)).setValue(patientSubjectIdValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkPatientSubjectIdFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Subject_Id__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyDropOutReasonPickListValue(String label, List<String> expectedList) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(label);

        System.out.println(expectedList);
        System.out.println(actualValues);

        Assert.assertEquals(expectedList, actualValues
                , "Actual Picklist is not matching for label --> " + label + " -->  " + actualValues);

        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyDropOutReasonLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.DROPOUT_REASON__PATIENT__PATIENT_DETAILS.getLocalizedLabel());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }


    @Override
    public IPatientFullViewEdit setRandomizationNumber(String randomizationNumberValue) {
        randomNum.shouldBe(visible, Duration.ofSeconds(3)).setValue(randomizationNumberValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkRandomizationNumberFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Randomization_Number__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setStudyComments(String studyCommentsValue) {
        studyComments.shouldBe(visible, Duration.ofSeconds(3)).setValue(studyCommentsValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setDateOfDeath(String dateOfDeathValue) {
        dod.shouldBe(visible, Duration.ofSeconds(20)).clear();
        dod.sendKeys(dateOfDeathValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setDateOfDeathNewEditForm(String dateOfDeathValue) {
        dodNewEditForm.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true).setValue(dateOfDeathValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectDateOfDeathNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Death_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Death_Date", nfValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectWasAnAutopsyPerformed(String wasAnAutopsyValue) {
        getCaseProcessingComponents(parent, LocalizationUtils.translate("Was an Autopsy Performed?"), this).selectItem(LocalizationUtils.translate(wasAnAutopsyValue));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectWasAnAutopsyPerformedNewEditForm(String wasAnAutopsyValue) {
        getCaseProcessingComponents(patientParent, LocalizationUtils.translate("Was an Autopsy Performed?"), this).selectItem(LocalizationUtils.translate(wasAnAutopsyValue));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectWasAnAutopsyPerformedNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Autopsy_Done", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Autopsy_Done", nfValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectAutopsyResultAvailable(String autopsyResultValue) {
        getCaseProcessingComponents(parent, "Autopsy Results Available?", this).selectItem(autopsyResultValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setDeathComments(String deathCommentsValue) {
        pds_comments.shouldBe(visible, Duration.ofSeconds(3)).setValue(deathCommentsValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkAutopsyResultAvailableFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Autopsy_Results_Available__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();

    }

    @Override
    public IPatientFullViewEdit checkDeathCommentsFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Death_Comment_EN__c");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkDeathSectionDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "DeathDetails");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkDeathSectionEnabled() {
        pds_enabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getPatientFullViewEditPage();

    }

    @Override
    public IPatientFullViewEdit setDueDate(String dueDateValue) {
        dueDate.shouldBe(visible, Duration.ofSeconds(30)).clear();
        dueDate.sendKeys(dueDateValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectPregnancyType(String pregnancyTypeValue) {
        getCaseProcessingComponents(parent, "Pregnancy Type", this).selectItem(pregnancyTypeValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setNumberOfFetus(String numberOfFetusValue) {
        numOfFetus.shouldBe(visible, Duration.ofSeconds(3)).setValue(numberOfFetusValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setGestationPeriod(String gestationPeriod, String gestationPeriodUnitValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Gestation Period", gestationPeriod, gestationPeriodUnitValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setPregnancyComments(String pregnancyCommentsValue) {
        pregComments.shouldBe(visible, Duration.ofSeconds(3)).setValue(pregnancyCommentsValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit checkPregnancySectionDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "sPregnancy");
        return UnifiedPageFactory.getPatientFullViewEditPage();

    }

    @Override
    public IPatientFullViewEdit checkPregnancySectionEnabled() {
        pregSection_enabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit expandDeathDetailsSection() {
        expandDeathSectionIcon.shouldBe(visible, Duration.ofSeconds(45)).execute(jsClick());
        Selenide.sleep(2000);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyAllFieldsDisabled() {
        verifyInputFieldsDisabled();
        verifyComboboxFieldsDisabled();
        verifyTextareaFieldsDisabled();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> patientOverlay.verifyInputFieldDisabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyComboboxFieldsDisabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> patientOverlay.verifyComboboxFieldDisabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> patientOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(jsClick());
        JavaScriptFunction.waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IPatientFullViewEdit verifyAllFieldsEnabled() {
        verifyInputFieldsEnabled();
        verifyComboboxFieldsEnabled();
        verifyTextareaFieldsEnabled();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> patientOverlay.verifyInputFieldEnabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyGenderIdentificationLabel() {

        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.GENDER_IDENTIFICATION));

        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyGenderIdentificationPickListValues(List<String> expectedValues) {
        Assert.assertEquals(expectedValues, fullViewEditComponent.getSelectPicklistValues(UIStrings.GENDER_IDENTIFICATION));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectGenderIdentificationPickListValue(String value) {
        fullViewEditComponent.setValueToSelectField(UIStrings.GENDER_IDENTIFICATION, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyComboboxFieldsEnabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> patientOverlay.verifyComboboxFieldEnabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> patientOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyTextareaFieldsNotVisible() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> patientOverlay.verifyTextAreaFieldNotVisible(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyInputFieldsNotVisible() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> patientOverlay.verifyInputFieldNotVisible(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyComboboxFieldsNotVisible() {
        EnumUtil.getEnumString(PatientFullViewEdit.PatientOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> patientOverlay.verifyComboboxFieldNotVisible(r.getName()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setLastMenstrualPeriod(String lastMenstrualPeriodValue) {
        lastMenstrualPeriod.setValue(lastMenstrualPeriodValue);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setStreetAddress(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.STREET_ADDRESS, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setCity(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.CITY, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setCounty(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.COUNTY, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setStateOrProvince(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.STATE_OR_PROVINCE, value);
        SeleniumUtils.selectFirstItemFromDropDown();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setPostalCode(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.POSTAL_CODE, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setPhoneNumber(String value) {
        fullViewEditComponent.setValueToInputField(PatientFields.PHONE_NUMBER, value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }


    @Override
    public IPatientFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue) {

        label = LocalizationUtils.translate(label);
        nfValues = nfValues.stream().map(value-> LocalizationUtils.translate(value)).collect(Collectors.toList());

        fullViewEditComponent.turnNFToggleOn(label);
        List<String> actual = new ArrayList<>();
        try { //select
            actual = fullViewEditComponent.getSelectPicklistValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
            Assert.assertEquals(actual, nfValues);
            fullViewEditComponent.setValueToSelectField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        } catch (Throwable t) { //picklist
            log.info("Exception raised from select picklist due to -- " + t);
            actual = fullViewEditComponent.getPickListValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
            Assert.assertEquals(actual, nfValues);
            fullViewEditComponent.setValueToComboBoxField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        }
        return UnifiedPageFactory.getPatientFullViewEditPage();

    }



    @Override
    public IPatientFullViewEdit selectGenderIdentification(String value) {
        fullViewEditComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_D_L.GENDER_IDENTIFICATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), value);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyWarningMessage(String field, String errorMessage, boolean isDisplayed) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text() = \"%s\"]", field, errorMessage);
        if (isDisplayed) {
            parent.$x(errorLocator).shouldBe(cssValue("color", "rgba(255, 181, 52, 1)"));
        } else {
            parent.$x(errorLocator).shouldBe(not(visible));
        }
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyPatientWarningDisplayed(String warningText) {
        verifyElementDisplayed($$("li").findBy(exactText(warningText)), true);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit fillPatientFields(PatientComponentModel patientModel) {
        if (Objects.nonNull(patientModel.getInitials()))
            setInitial(patientModel.getInitials());

        if (Objects.nonNull(patientModel.getDateOfBirth()))
            setDateOfBirth(patientModel.getDateOfBirth());

        if (Objects.nonNull(patientModel.getAge()))
            setAgeAtOnset(patientModel.getAge().toString(), patientModel.getUnit());

        if (Objects.nonNull(patientModel.getGender()))
            selectGender(patientModel.getGender());

        if (Objects.nonNull(patientModel.getPregnant()))
            selectPregnant(patientModel.getPregnant());

        if (Objects.nonNull(patientModel.getFirstName()))
            setFirstName(patientModel.getFirstName());

        if (Objects.nonNull(patientModel.getMiddleName()))
            setMiddleName(patientModel.getMiddleName());

        if (Objects.nonNull(patientModel.getLastName()))
            setLastName(patientModel.getLastName());

        if (Objects.nonNull(patientModel.getLastMenstrualPeriod()))
            setLastMenstrualPeriod(patientModel.getLastMenstrualPeriod());

        if (Objects.nonNull(patientModel.getDueDate()))
            setDueDate(patientModel.getDueDate());

        if (Objects.nonNull(patientModel.getStreetAddress()))
            setStreetAddress(patientModel.getStreetAddress());

        if (Objects.nonNull(patientModel.getCity()))
            setCity(patientModel.getCity());

        if (Objects.nonNull(patientModel.getCounty()))
            setCounty(patientModel.getCounty());

        if (Objects.nonNull(patientModel.getCountry()))
            selectCountry(patientModel.getCountry().getLabelLocalized());

        if (Objects.nonNull(patientModel.getStateOrProvince()))
            setStateOrProvince(patientModel.getStateOrProvince());

        if (Objects.nonNull(patientModel.getPostalCode()))
            setPostalCode(patientModel.getPostalCode());

        if (Objects.nonNull(patientModel.getPhoneNumber()))
            setPhoneNumber(patientModel.getPhoneNumber());

        if (Objects.nonNull(patientModel.getEmailAddress()))
            setEmail(patientModel.getEmailAddress());

        if (Objects.nonNull(patientModel.getRandomizationNumber()))
            setRandomizationNumber(patientModel.getRandomizationNumber());

        if (Objects.nonNull(patientModel.getGenderIdentification())) {
            selectGenderIdentification(patientModel.getGenderIdentification());
        }

        if (Objects.nonNull(patientModel.getDropoutReason()))
            selectDropoutReason(patientModel.getDropoutReason());

        if (Objects.nonNull(patientModel.getAgeAtOnset()))
            setAgeAtOnset(patientModel.getAgeAtOnset(),patientModel.getAgeAtOnsetUnit());

        if (Objects.nonNull(patientModel.getPWeight()))
            setWeight(patientModel.getPWeight(),patientModel.getWeightUnit());

        if (Objects.nonNull(patientModel.getAgeGroup()))
            selectAgeGroup(patientModel.getAgeGroup());


        /*
        if (Objects.nonNull(patientModel.getWasAnAutopsyPerformed()))
            selectWasAnAutopsyPerformed(patientModel.getWasAnAutopsyPerformed());

        if (Objects.nonNull(patientModel.getPatientSubjectId()))
            setPatientSubjectId(patientModel.getPatientSubjectId());*/

        waitABit();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyGenderIdentificationOptions(List<String> options) {
        fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.GENDER_IDENTIFICATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel());
        Assert.assertEquals(fullViewEditComponent.getSelectFieldOptionsExcludingNone(UiSheetLabelsFromSnowflake_D_L.GENDER_IDENTIFICATION__PATIENT__PATIENT_DETAILS.getLocalizedLabel()), options,
                "Gender Identification options do not match");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit selectDropoutReason(String value) {
        dropoutReason.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        SelenideElement justificationElement = $x(".//lightning-base-combobox-item//span[text() = '" + value + "']");
        justificationElement.shouldHave(enabled).execute(jsClick());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit verifyThatRaceFieldIsPresent() {
        JavaScriptFunction.waitForHTML(); waitABit();
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel()));
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel()), "Race field is not present");
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit setRace(List<String> races) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel()));
        fullViewEditComponent.setValuesToChosenInDuelingList(UiSheetLabelsFromSnowflake_M_Z.RACE__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), races);
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Getter
    @AllArgsConstructor
    public enum PatientOverlayFields {
        INITIALS(INPUT.getName(), "Initials"),
        FIRST_NAME(INPUT.getName(), "First Name"),
        MIDDLE_NAME(INPUT.getName(), "Middle Name"),
        LAST_NAME(INPUT.getName(), "Last Name"),
        NUMBER_OF_PATIENTS(INPUT.getName(), "Number of Patients"),
        DATE_OF_BIRTH(INPUT.getName(), "Date of Birth"),
        AGE_GROUP_AT_ONSET(INPUT.getName(), "Age at Onset"),
        AGE_GROUP(INPUT.getName(), "Age Group"),
        GENDER(INPUT.getName(), "Gender"),
        WEIGHT(INPUT.getName(), "Weight"),
        HEIGHT(INPUT.getName(), "Height"),
        BMI(INPUT.getName(), "BMI"),
        BODY_AREA(INPUT.getName(), "Body Area [m^2]"),
        LAST_MENSTRUAL_PERIOD(INPUT.getName(), "Last Menstrual Period"),
        ETHNICITY(INPUT.getName(), "Ethnicity"),
        COUNTRY(INPUT.getName(), "Country"),
        OCCUPATION(INPUT.getName(), "Occupation"),
        CASE_SETTING(INPUT.getName(), "Case Setting"),
        PATIENT_SUBJECT_ID(INPUT.getName(), "Patient / Subject ID"),
        RANDOMIZATION_NUMBER(INPUT.getName(), "Randomization Number"),
        DUE_DATE(INPUT.getName(), "Due Date"),
        NUMBER_OF_FETUS(INPUT.getName(), "Number of Fetus(es)"),
        GESTATION_PERIOD(INPUT.getName(), "Gestation Period"),
        STUDY_COMMENTS(TEXTAREA.getName(), "Study Comments"),
        COMMENTS(TEXTAREA.getName(), "Comments"),
        PREGNANT(COMBOBOX.getName(), "Pregnant"),
        BREASTFEEDING(COMBOBOX.getName(), "Breastfeeding"),
        PREGNANCY_TYPE(COMBOBOX.getName(), "Pregnancy Type");

        public final String key;
        public final String name;
    }
}

