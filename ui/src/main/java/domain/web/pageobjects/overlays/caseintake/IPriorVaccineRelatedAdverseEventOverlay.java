package domain.web.pageobjects.overlays.caseintake;

import data.picklists.PatientRelationEnum;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;

public interface IPriorVaccineRelatedAdverseEventOverlay {

    IPriorVaccineRelatedAdverseEventOverlay verifyPopupOpen();

    IPriorVaccineRelatedAdverseEventOverlay fillProductNameAsReported(String value);

    IPriorVaccineRelatedAdverseEventOverlay selectPatientRelation(PatientRelationEnum value);

    IMedDRABrowserOverlay openMedDRABrowser();

    IWhoDrugBrowserOverlay openWhoDrugBrowser();

    IPriorVaccineRelatedAdverseEventOverlay save();

    IPriorVaccineRelatedAdverseEventOverlay verifyAEAsReportedMedDRALLT(String encodedValue);

    IPriorVaccineRelatedAdverseEventOverlay fillAEAsReported(String value);
}
