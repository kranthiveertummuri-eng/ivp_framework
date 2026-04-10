package domain.web.pageobjects.overlays.IntakeForm;

import java.util.List;

public interface ICaseEventSectionOverlay {

    ICaseEventSectionOverlay pressEnter();

    ICaseEventSectionOverlay fillEventAsReported(String eventAsReported);

    ICaseEventSectionOverlay selectDiagnosisSymptom(String diagnosisSymptom);

    ICaseEventSectionOverlay fillStartDate(String startDate);

    ICaseEventSectionOverlay fillEndDate(String endDate);

    ICaseEventSectionOverlay fillDuration(String duration);

    ICaseEventSectionOverlay selectUnit(String unit);

    ICaseEventSectionOverlay selectIntensity(String intensity);

    ICaseEventSectionOverlay selectFrequency(String frequency);

    ICaseEventSectionOverlay selectCountryWhereEventOccurred(String countryWhereEventOccurred);

    ICaseEventSectionOverlay selectMedicallyConfirmed(String medicallyConfirmed);

    ICaseEventSectionOverlay selectTermHighlightedByReporter(String term);

    ICaseEventSectionOverlay checkProgressionOfDisease();

    ICaseEventSectionOverlay fillNonDrugTreatment(String nonDrugTreatment);

    ICaseEventSectionOverlay checkDME();

    ICaseEventSectionOverlay checkAlwaysSerious();

    ICaseEventSectionOverlay selectOutcome(String outcome);

    ICaseEventSectionOverlay checkNonSerious();

    ICaseEventSectionOverlay checkMedicallySignificant();

    ICaseEventSectionOverlay checkRequiringIntervention();

    ICaseEventSectionOverlay checkCausedProlongedHospitalization();

    ICaseEventSectionOverlay checkLifeThreatening();

    ICaseEventSectionOverlay checkResultsInDeath();

    ICaseEventSectionOverlay checkDisablingIncapacitating();

    ICaseEventSectionOverlay checkCongenitalAnomalyBirthDefect();

    ICaseEventSectionOverlay fillHospitalName(String hospitalName);

    ICaseEventSectionOverlay fillHospitalCity(String city);

    ICaseEventSectionOverlay fillHospitalStateOrProvince(String stateOrProvince);

    ICaseEventSectionOverlay fillHospitalizationStartDate(String hospitalizationStartDate);

    ICaseEventSectionOverlay fillHospitalizationEndDate(String hospitalizationEndDate);

    ICaseEventSectionOverlay checkHospitalizationOngoing();

    ICaseEventSectionOverlay checkEventCausedHospitalization();

    ICaseEventSectionOverlay checkHospitalizationProlonged();

    ICaseEventSectionOverlay selectNullFlavorInEventStartDate(String nullFlavor);

    ICaseEventSectionOverlay verifyEventEncoding();

    ICaseEventSectionOverlay clickOnSaveButton();

    ICaseEventSectionOverlay clickOnCancelButton();

    ICaseEventSectionOverlay verifyBlankEventWarningMessage();

    ICaseEventSectionOverlay verifyEventWarningMessage();

    String getSOCValue();

    ICaseEventSectionOverlay verifyEventInformationSection();

    ICaseEventSectionOverlay verifyEventSeriousnessCriteriaSection();

    ICaseEventSectionOverlay verifyHospitalizationSection();

    ICaseEventSectionOverlay clickOnCreateNewEventHospitalizationButton();

    ICaseEventSectionOverlay verifyEventSectionCheckbox();

    ICaseEventSectionOverlay setEventStart(String date, String month, String year);

    ICaseEventSectionOverlay saveEventHospitalization();

    ICaseEventSectionOverlay checkOtherSerious();

    ICaseEventSectionOverlay fillEventAsReportedWithEncoding(String value);

    ICaseEventSectionOverlay fillEventAsReportedWithoutEncoding(String value);

    ICaseEventSectionOverlay selectEventOutcome(String outcome);

    ICaseEventSectionOverlay selectDropdownOption(String dropdownName, String dropdownOptionName);

    ICaseEventSectionOverlay clickOnEditButtonForOpenedEvent();

    ICaseEventSectionOverlay clickOnSaveButtonForOpenedEvent();
}
