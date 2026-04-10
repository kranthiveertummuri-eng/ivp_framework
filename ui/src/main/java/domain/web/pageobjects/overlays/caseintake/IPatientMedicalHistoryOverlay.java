package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;

public interface IPatientMedicalHistoryOverlay {

    IPatientMedicalHistoryOverlay verifyPopupOpen();


    IPatientMedicalHistoryOverlay save();

    IPatientMedicalHistoryOverlay fillConditionAsReported(String value);

    IMedDRABrowserOverlay openMedDRABrowser();

    IPatientMedicalHistoryOverlay verifyConditionMedDRALLT(String encodedValue);

    IPatientMedicalHistoryOverlay verifyDATEErrorMessage(String dvcMessage);

    IPatientMedicalHistoryOverlay fillStartDate(String value);
    IPatientMedicalHistoryOverlay fillEndDate(String value);

}
