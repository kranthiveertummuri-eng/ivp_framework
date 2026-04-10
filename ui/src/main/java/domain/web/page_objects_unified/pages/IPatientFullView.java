package domain.web.page_objects_unified.pages;


import java.util.List;

public interface IPatientFullView {
    IPatientFullViewEdit clickOnEditButtonFullView();

    IPatientFullView clickOnSaveButtonFullView();

    IPatientFullView verifyInitialNFValue(String nfValue);

    IPatientFullView verifyInitial(String initial);

    IPatientFullView verifyFirstName(String firstName);

    IPatientFullView verifyMiddleName(String middleName);

    IPatientFullView verifyLastName(String lastName);

    IPatientFullView verifyNumberOfPatient(String numberOfPatient);

    IPatientFullView verifyDateOfBirth(String dateOfBirth);

    IPatientFullView verifyDateOfBirthNFValue(String dateOfBirth);

    IPatientFullView verifyGenderIdentificationValue(String dateOfBirth);

    IPatientFullView verifyRaceNullFlavorValue(String value);

    IPatientFullView verifyEthnicityNullFlavorValue(String value);

    IPatientFullView verifyAgeAtOnset(String age, String ageUnit);


    IPatientFullView verifyAgeGroup(String ageGroup);

    IPatientFullView verifyGender(String gender);

    IPatientFullView verifyGenderNFValue(String nfValue);

    IPatientFullView verifyWeight(String weight, String weightUnit);

    IPatientFullView verifyHeight(String height, String heightUnit);

    IPatientFullView verifyBMI(String bmi);

    IPatientFullView verifyBodyArea(String bodyArea);

    IPatientFullView verifyPregnant(String pregnant);

    IPatientFullView verifyLMPDate(String lmpDate);

    IPatientFullView verifyBreastFeeding(String breastFeeding);

    IPatientFullView verifyEthnicity(String ethnicity);

    IPatientFullView verifyStreetAddress(String expectedValue);
    IPatientFullView verifyCity(String expectedValue);
    IPatientFullView verifyCounty(String expectedValue);
    IPatientFullView verifyStateOrProvince(String expectedValue);

    IPatientFullView verifyPostalCode(String expectedValue);
    IPatientFullView verifyPhoneNumber(String expectedValue);

    IPatientFullView verifyEmailAddress(String expectedValue);

    IPatientFullView verifyCountry(String country);

    IPatientFullView verifyOccupation(String occupation);

    IPatientFullView verifyCaseSetting(String caseSetting);

    IPatientFullView verifyPatientSubjectId(String patientSubjectId);

    IPatientFullView verifyRandomizationNumber(String randomizationNumber);

    IPatientFullView verifyStudyComments(String studyComments);

    //Death Details
    IPatientFullView verifyDateOfDeath(String dateOfDeath);

    IPatientFullView verifyDropOutReasonLabel();

    IPatientFullView verifyValueForNFField(String label, String value);

    IPatientFullView verifyDateOfDeathNFValue(String nfValue);

    IPatientFullView verifyWasAnAutopsyPerformed(String wasAnAutopsy);

    IPatientFullView verifyWasAnAutopsyPerformedNFValue(String nfValue);

    IPatientFullView verifyAutopsyResultAvailable(String autopsyResult);

    IPatientFullView verifyDeathComments(String deathComments);

    //Pregnancy Details
    IPatientFullView verifyDueDate(String dueDate);

    IPatientFullView verifyPregnancyType(String pregnancyType);

    IPatientFullView verifyNumberOfFetus(String numberOfFetus);

    IPatientFullView verifyCaseErrorDVCCount(int expectedSize);

    IPatientFullView verifyGestationPeriod(String gestationPeriod, String gestationPeriodUnit);

    IPatientFullView verifyPregnancyComments(String pregnancyComments);

    IPatientFullView expandDeathDetailsSection();

    IPatientLabTestFullViewEdit clickNewPatientsLabTests();

    IPatientMedicalHistoryFullViewEdit clickNewPatientsMedicalHistory();

    IPatientMedicalHistoryFullView clickOnPatientsMedicalHistoryOnGrid(String itemName);

    ICauseOfDeathAutopsyFullViewEdit clickNewCauseOfDeathAutopsy();

    IPriorVaccineRelatedAdverseEventFullViewEdit clickNewPriorVaccineRelatedAdverseEvents();

    IPatientFullView verifyThatPriorVaccineRelatedAdverseEventsItemIsPresentOnGrid(String itemName);

    IPriorVaccineRelatedAdverseEventFullView clickOnPriorVaccineRelatedAdverseEventsOnGrid(String itemName);

    // Patients Product History
    IPatientProductHistoryFullViewEdit clickNewPatientsProductHistory();

    IPatientFullView verifyThatPatientsProductHistoryIsEncoded(String itemName);

    IPatientFullView verifyThatPatientsProductHistoryIsEncoded(String itemName, boolean shouldBeEncoded);

    IPatientProductHistoryFullView clickOnPatientsProductHistoryOnGrid(String itemName);

    //  Patient's Vaccine History
    IPatientVaccineHistoryFullViewEdit clickNewPatientVaccineHistory();

    IPatientFullView verifyThatPatientVaccineHistoryItemIsPresentOnGrid(String itemName);

    IPatientVaccineHistoryFullView clickOnPatientVaccineHistoryOnGrid(String itemName);

    ICauseOfDeathAutopsyFullView clickOnCauseOfDeathAutopsyInGrid(String causeOfDeathAutopsy);

    IPatientFullView verifyAge(final int value);
    IPatientFullView verifyAgeUnit(final String value);

   IPatientFullView verifyGestationPeriod(final int value);
   IPatientFullView verifyGestationPeriodUnit(final String value);
   IPatientFullView verifyWeight(final double value);
    IPatientFullView verifyHeight(final double value);

    IPatientFullView verifyPatientComment(final String value);

    IPatientFullView verifyRace(List<String> expectedRaces);
}
