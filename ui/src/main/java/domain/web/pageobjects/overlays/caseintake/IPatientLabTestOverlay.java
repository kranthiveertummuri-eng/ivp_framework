package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.IPatientLabTestFullView;

public interface IPatientLabTestOverlay {

    IPatientLabTestOverlay verifyPopupOpen();

    IPatientLabTestOverlay save();

    IPatientLabTestOverlay fillLabTestReported(String value);

    IMedDRABrowserOverlay openMedDRABrowser();

    IPatientLabTestOverlay fillResultField(String value);

    IPatientLabTestOverlay fillLabTestField();
    IPatientLabTestOverlay fillLabTestDate(String date);
    IPatientLabTestFullView clickOnRecord(String result, String recordName);
    IPatientLabTestOverlay closeSection();
    IPatientLabTestOverlay closePatientLabTests();

}
