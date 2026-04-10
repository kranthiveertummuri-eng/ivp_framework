package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;

public interface IPatientVaccineHistoryOverlay {

    IPatientVaccineHistoryOverlay verifyPopupOpen();

    IPatientVaccineHistoryOverlay fillProductNameAsReported(String value);

    ICPDBrowserOverlay openCPDBrowser();

    IWhoDrugBrowserOverlay openWhoDrugBrowser();

    IPatientVaccineHistoryOverlay save();
}
