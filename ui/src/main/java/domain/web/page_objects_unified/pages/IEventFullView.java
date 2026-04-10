package domain.web.page_objects_unified.pages;

import data.picklists.EventSeriousnessSnowflake;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;

public interface IEventFullView {
    IEventFullViewEdit clickOnEditButtonFullView();

    IEventFullView clickOnSaveButtonFullView();

    IEventFullView verifyTretmentProductText(String TreatmentProText);

    IEventFullView clickHospitalizationCB();

    IEventFullView verifyEventasReported(String eventasReported);

    IEventFullView verifyEventMedDRASOC(String eventMedDraSOC);

    IEventFullView verifyEventMedDRAHLGT(String eventMedDraHLGT);

    IEventFullView verifyEventMedDRAHLT(String eventMedDraHLT);

    IEventFullView verifyEventMedDRAPT(String eventMedDraPT);

    IEventFullView verifyEventMedDRALLT(String eventMedDraLLT);

    IEventFullView verifyEventAsReportedLocalLanguage(String eventAsReportedLocalLanguage);

    IEventFullView verifyEventLocalLanguage(String eventLocalLanguage);

    IEventFullView verifyStartDate(String startDate);

    IEventFullView verifyDateEventBecameSerious(String date);

    IEventHospitalizationsOverlay clickNewEventHospitalization();

    IEventFullView verifyDMEOverrideJustification(String dmeJustificatiom);

    IEventFullView verifyAESIEventOverrideJustificationFieldValue(String startDate);

    IEventFullView verifyStartDateNFValue(String nfValue);

    IEventFullView verifyEndDate(String endDate);

    IEventFullView verifyEndDateNFValue(String nfValue);

    IEventFullView verifyEventSeriousnessDVCRule();

    IEventFullView verifyDiagnosisSymptomValue(String DiagSympvalue);

    IEventFullView verifyDurationValue(String duration);

    IEventFullView verifyUnitValue(String unit);

    IEventFullView verifyIntensityValue(String Intensity);

    IEventFullView verifyFrequencyValue(String Frequency);

    IEventFullView verifyCountryEventoccurredValue(String EvntOcc);

    IEventFullView verifyMedicallyconfValue(String Medicallyconf);

    IEventFullView verifyNonDrugTreatmentValue(String NonDrugTreatment);

    IEventFullView verifyOutcomeValue(String outcome);

    IEventFullView verifyHospitalizationStartDateInEventHospitalizationsGrid(String hospitalName, String hospitalizationStartDate);

    IEventFullView verifyHospitalizationEndDateInEventHospitalizationsGrid(String hospitalName, String hospitalizationEndDate);

    IHospitalizationFullViewEdit clickEventHospitalizationsEditIcon(String hospitalName);

    IEventFullView verifyTermHighlightedByReporterValue(String highlighted);

    IEventFullView verifyDurationUnitValue(String unit);

    IEventFullView verifySeriousness(EventSeriousnessSnowflake seriousness);

    IEventFullView verifyMedicallySignificantCheckboxState(boolean expectedState);

    IEventFullView verifyAESIEventCheckboxState(boolean expectedState);

    IEventFullView verifyDMEEventCheckboxState(boolean expectedState);

    IEventFullView verifyIarIrrEventCheckboxState(boolean expectedState);

    IEventFullView verifyAlwaysSeriousCheckboxState(boolean expectedState);

    IEventFullView verifyHierarchyFields(boolean isCoded);

    IEventFullView verifyIfDmeOverrideJustificationFieldIsVisible(boolean isVisible);

    IEventFullView verifyDmeOverrideJustification(String expectedValue);

    IEventFullView verifyIfIarIrrFieldIsVisible(boolean isVisible);

    IEventFullView verifyIarIrrField(boolean isChecked);

    void closeRecordTab();
}
