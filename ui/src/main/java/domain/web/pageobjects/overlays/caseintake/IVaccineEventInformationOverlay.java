package domain.web.pageobjects.overlays.caseintake;

public interface IVaccineEventInformationOverlay {
    IVaccineEventInformationOverlay fillEventMedraPT(String event);
    IVaccineEventInformationOverlay checkVisitToDoctorOffice();
    IVaccineEventInformationOverlay checkVisitToEmergencyRoom();
    IVaccineEventInformationOverlay selectRecovered(String value);
    IVaccineEventInformationOverlay selectHospitalizationDuration(String value);
    IVaccineEventInformationOverlay verifyPopupOpen();
    IVaccineEventInformationOverlay save();
}
