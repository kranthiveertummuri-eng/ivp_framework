package domain.web.page_objects_unified.pages;

public interface IEventFullViewEdit {

    IEventFullViewEdit selectStartDateNFValue(String nfValue);

    IEventFullViewEdit setStartDate(String startDateValue);

    IEventFullViewEdit selectEndDateNFValue(String nfValue);

    IEventFullViewEdit setEndDate(String endDateValue);

    IEventFullViewEdit cleareventAsReported();

    IEventFullViewEdit setEventAsReported(String EventAsReported);

    IEventFullViewEdit clearstartDate();

    IEventFullViewEdit enterstartDate(String StartDate);

    IEventFullViewEdit clearendDate();

    IEventFullViewEdit enterendDate(String EndDate);

    IEventFullViewEdit clearDuration();

    IEventFullViewEdit enterDuration(String Duration);

    IEventFullViewEdit clearUnit();

    IEventFullViewEdit clearnonDrugTreatment();

    IEventFullViewEdit enternonDrugTreatment(String NonDrugTreatment);

    IEventFullViewEdit clearintensity();

    IEventFullViewEdit clearfrequency();

    IEventFullViewEdit clearcountryEventoccur();

    IEventFullViewEdit clearoutcome();

    IEventFullViewEdit searchDiagnosisSymptom(String diagnosisSymp);

    IEventFullViewEdit searchFrequency(String freq);

    IEventFullViewEdit searchCountrywhereEventoccurred(String countryEvnt);

    IEventFullViewEdit searchOutcome(String outcome);

    IEventFullViewEdit searchIntensity(String intensity);

    IEventFullViewEdit searchMedicallyconfirmed(String medconfirm);

    IEventFullViewEdit clickTermHighlightedCB();

    IEventFullViewEdit clickProgressionofDiseaseCB();

    IEventFullViewEdit clickDMECB();

    IEventFullViewEdit clickAlwaysSeriousCB();

    IEventFullViewEdit selectDeselectAlwaysSeriousCB(Boolean state);

    IEventFullViewEdit clickNonSeriousCB();

    IEventFullViewEdit clickMedicallySignificantCB();

    IEventFullViewEdit selectDeselectMedicallySignificantCB(Boolean state);

    IEventFullViewEdit clickRequiringInterventionCB();

    IEventFullViewEdit clickCausedProlongedHospitalizationCB();

    IEventFullViewEdit clickLifeThreateningCB();

    IEventFullViewEdit clickResultsinDeathCB();

    IEventFullViewEdit clickDisablingIncapacitatingCB();

    IEventFullViewEdit clickCongenitalAnomalyBirthDefectCB();

    IEventFullViewEdit verifyDateEventBecameSeriousFieldIsVisible();

    IEventFullViewEdit setDateEventBecameSeriousFieldIsVisible(String date);

    IEventFullViewEdit verifyFutureDateFieldErrorMessage(String field, String errorMessage);

    IEventFullViewEdit verifyFieldWarningMessage(String field, String errorMessage);

    IEventFullViewEdit verifyAESIEventIsVisible();

    IEventFullViewEdit verifyAESIEventOverrideJustificationIsVisible();

    IEventFullViewEdit clickAESIEventCheckBox(boolean status);

    IEventFullViewEdit clickDMEEventCheckBox(boolean status);

    IEventFullViewEdit verifyAESIEventOverrideJustificationFieldStatus(boolean status);

    IEventFullViewEdit setAESIEventOverrideJustificationFieldValue(String status);

    IEventFullViewEdit verifyAESIEventOverrideJustificationFieldMaxLength(String value);

    IEventFullViewEdit setValueToIarIrrCheckbox(boolean isChecked);

    IEventFullViewEdit setValueToDMECheckbox(boolean isChecked);

    IEventFullViewEdit verifyIfDmeOverrideJustificationFieldIsVisible(boolean shouldBeVisible);

    IEventFullViewEdit verifyIfDmeOverrideJustificationFieldIsEnabled(boolean shouldBeEnabled);

    IEventFullViewEdit setValueToDmeOverrideJustificationField(String value);

    IEventFullViewEdit verifyDmeOverrideJustificationFieldMaxLength(String value);

    IEventFullViewEdit verifyIfIarIrrFieldIsVisible(boolean shouldBeVisible);

    ICaseDetails clickOnSaveButton();

    IEventFullViewEdit clickOnSaveButtonToVerifyWarningErrorMsg();

    IEventFullViewEdit setEventAsReportedAndPressEnter(String eventAsReported);

    IEventFullViewEdit verifyEncodedFailureMessageAndClickClose();

    IEventFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IEventFullViewEdit verifyEventAsReported(String eventAsReported);

    IEventFullViewEdit verifyEventMedDraSOC(String eventMedDraSOC);

    IEventFullViewEdit verifyEventMedDraHLGT(String eventMedDraHLGT);

    IEventFullViewEdit verifyEventMedDraHLT(String eventMedDraHLT);

    IEventFullViewEdit verifyEventMedDraLLT(String eventMedDraLLT);

    IEventFullViewEdit verifyEventMedDraPT(String eventMedDraPT);
}
