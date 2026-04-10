package domain.web.page_objects_unified.pages;


import data.models.caseintake.PatientComponentModel;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.List;

public interface IPatientFullViewEdit {

    IPatientFullViewEdit clickDateofdeathToggle();

    IPatientFullViewEdit clickSaveButton();

    IPatientFullViewEdit clickAutospyperformToggle();

    IPatientFullViewEdit clickDeathSection();

    IPatientFullViewEdit selectInitialNFValue(String nfValue);

    IPatientFullViewEdit setInitial(String initial);

    IPatientFullViewEdit setEmail(String emailID);

    IPatientFullViewEdit setFirstName(String firstName);

    IPatientFullViewEdit setMiddleName(String middleName);

    IPatientFullViewEdit setLastName(String lastName);

    IPatientFullViewEdit setNumberOfPatient(String numberOfPatient);

    IPatientFullViewEdit clearNumberOfPatient();

    IPatientFullViewEdit checkNumberOfPatientFieldDisabled();

    IPatientFullViewEdit setDateOfBirth(String dateOfBirth);

    IPatientFullViewEdit verifyDATEErrorMessage(String dvcMessage);

    IPatientFullViewEdit selectDateOfBirthNFValue(String nfValue);

    IPatientFullViewEdit setAgeAtOnset(String age, String ageUnit);


    IPatientFullViewEdit selectAgeGroup(String ageGroup);

    IPatientFullViewEdit selectPatientGender(String patientGender);

    IPatientFullViewEdit selectGender(String gender);

    IPatientFullViewEdit selectGenderNFValue(String nfValue);

    IPatientFullViewEdit setWeight(String weight, String weightUnit);

    IPatientFullViewEdit setWeightUnit(String label, String UnitValue);

    IPatientFullViewEdit setHeightUnit(String label, String UnitValue);

    IPatientFullViewEdit setAgeAtVaccination(String label, String UnitValue);

    IPatientFullViewEdit setAgeAtOnSet(String label, String UnitValue);

    IPatientFullViewEdit setGestationPeriodValue(String label, String UnitValue);

    IPatientFullViewEdit setUnit(String label, String UnitValue);

    IPatientFullViewEdit setHeight(String height, String heightUnit);

    IPatientFullViewEdit selectPregnantValue(String patientPregnantValue);

    IPatientFullViewEdit setBMI(String bmi);

    IPatientFullViewEdit setBodyArea(String bodyArea);

    IPatientFullViewEdit selectPregnant(String pregnant);

    IPatientFullViewEdit setLMPDate(String lmpDate);

    IPatientFullViewEdit selectBreastFeeding(String breastFeeding);

    IPatientFullViewEdit checkLMPFieldDisabled();

    IPatientFullViewEdit checkBreastFeedingFieldDisabled();

    IPatientFullViewEdit checkPregnancyFieldDisabled();

    IPatientFullViewEdit selectEthnicity(String ethnicity);

    IPatientFullViewEdit selectCountry(String country);

    IPatientFullViewEdit setOccupation(String occupation);

    IPatientFullViewEdit selectCaseSetting(String caseSetting);

    IPatientFullViewEdit setPatientSubjectId(String patientSubjectId);

    IPatientFullViewEdit checkPatientSubjectIdFieldDisabled();

    IPatientFullViewEdit verifyDropOutReasonPickListValue(String label, List<String> expectedList);

    IPatientFullViewEdit verifyDropOutReasonLabel();

    IPatientFullViewEdit setRandomizationNumber(String randomizationNumber);

    IPatientFullViewEdit checkRandomizationNumberFieldDisabled();

    IPatientFullViewEdit setStudyComments(String studyComments);

    //Death Details
    IPatientFullViewEdit setDateOfDeath(String dateOfDeath);

    IPatientFullViewEdit setDateOfDeathNewEditForm(String dateOfDeathValue);

    IPatientFullViewEdit selectDateOfDeathNFValue(String nfValue);

    IPatientFullViewEdit selectWasAnAutopsyPerformed(String wasAnAutopsy);

    IPatientFullViewEdit selectWasAnAutopsyPerformedNewEditForm(String wasAnAutopsyValue);

    IPatientFullViewEdit selectWasAnAutopsyPerformedNFValue(String nfValue);

    IPatientFullViewEdit selectAutopsyResultAvailable(String autopsyResult);

    IPatientFullViewEdit setDeathComments(String deathComments);

    IPatientFullViewEdit checkAutopsyResultAvailableFieldDisabled();

    IPatientFullViewEdit checkDeathCommentsFieldDisabled();

    IPatientFullViewEdit checkDeathSectionDisabled();

    IPatientFullViewEdit checkDeathSectionEnabled();

    //Pregnancy Details
    IPatientFullViewEdit setDueDate(String dueDate);

    IPatientFullViewEdit selectPregnancyType(String pregnancyType);

    IPatientFullViewEdit setNumberOfFetus(String numberOfFetus);

    IPatientFullViewEdit setGestationPeriod(String gestationPeriod, String gestationPeriodUnit);

    IPatientFullViewEdit setPregnancyComments(String pregnancyComments);

    IPatientFullViewEdit checkPregnancySectionDisabled();

    IPatientFullViewEdit checkPregnancySectionEnabled();

    IPatientFullViewEdit expandDeathDetailsSection();

    IPatientFullViewEdit verifyAllFieldsDisabled();

    IPatientFullViewEdit verifyInputFieldsDisabled();

    IPatientFullViewEdit verifyComboboxFieldsDisabled();

    IPatientFullViewEdit verifyTextareaFieldsDisabled();

    IIntakeItemRecordPage cancel();

    IPatientFullViewEdit verifyAllFieldsEnabled();

    IPatientFullViewEdit verifyInputFieldsEnabled();

    IPatientFullViewEdit verifyGenderIdentificationLabel();

    IPatientFullViewEdit verifyGenderIdentificationPickListValues(List<String> expectedValues);

    IPatientFullViewEdit selectGenderIdentificationPickListValue(String value);

    IPatientFullViewEdit verifyComboboxFieldsEnabled();

    IPatientFullViewEdit verifyTextareaFieldsEnabled();

    IPatientFullViewEdit verifyTextareaFieldsNotVisible();

    IPatientFullViewEdit verifyInputFieldsNotVisible();

    IPatientFullViewEdit verifyComboboxFieldsNotVisible();

    IPatientFullViewEdit setLastMenstrualPeriod(String lastMenstrualPeriod);

    IPatientFullViewEdit setStreetAddress(String value);

    IPatientFullViewEdit setCity(String value);

    IPatientFullViewEdit setCounty(String value);

    IPatientFullViewEdit setStateOrProvince(String value);

    IPatientFullViewEdit setPostalCode(String value);

    IPatientFullViewEdit setPhoneNumber(String value);

    IPatientFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    IPatientFullViewEdit selectGenderIdentification(String value);

    IPatientFullViewEdit verifyWarningMessage(String field, String errorMessage, boolean isDisplayed);

    IPatientFullViewEdit verifyPatientWarningDisplayed(String warningText);

    IPatientFullViewEdit fillPatientFields(PatientComponentModel patient);

    IPatientFullViewEdit verifyGenderIdentificationOptions(List<String> options);
    IPatientFullViewEdit selectDropoutReason(String value);

    IPatientFullViewEdit verifyThatRaceFieldIsPresent();

    IPatientFullViewEdit setRace(List<String> races);
}
