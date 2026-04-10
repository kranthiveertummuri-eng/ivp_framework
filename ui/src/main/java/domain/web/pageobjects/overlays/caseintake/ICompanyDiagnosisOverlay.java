package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;

public interface ICompanyDiagnosisOverlay {

    ICompanyDiagnosisOverlay verifyPopupOpen();

    ICompanyDiagnosisOverlay save();

    ICompanyDiagnosisOverlay verifyCompanyDiagnosisMedDRALLT(String encodedValue);

    ICompanyDiagnosisOverlay fillCompanyDiagnosisFld(String value);

    IMedDRABrowserOverlay openMedDRABrowser();


}
