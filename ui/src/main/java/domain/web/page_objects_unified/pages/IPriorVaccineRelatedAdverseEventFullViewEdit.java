package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.page_objects_unified.overlays.IMeddraBrowserSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;

public interface IPriorVaccineRelatedAdverseEventFullViewEdit {

    IPriorVaccineRelatedAdverseEventFullViewEdit selectPatientRelation(String patientRelationValue);

    IPriorVaccineRelatedAdverseEventFullViewEdit setProductNameAsReported(String prodNameRepoValue);

    IPriorVaccineRelatedAdverseEventFullViewEdit checkProductNameFieldDisabled();

    IPriorVaccineRelatedAdverseEventFullViewEdit checkGenericNameFieldDisabled();

    IPriorVaccineRelatedAdverseEventFullViewEdit selectNumberOfDoses(String numDoseValue);

    IPriorVaccineRelatedAdverseEventFullViewEdit selectAgeIntervalAtVaccination(String ageIntAtVacValue);

    IMeddraBrowserSectionOverlay clickOnMedDraLauncher();

    IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReported(String aeAsRepoValue);

    IPriorVaccineRelatedAdverseEventFullViewEdit checkAEMedDRALLTFieldDisabled();

    IPriorVaccineRelatedAdverseEventFullViewEdit checkAEMedDRAPTFieldDisabled();


    IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReportedNewEdit(String aeAsRepoValue);

    ICPJDrugBrowserOverlay clickJDrugBrowserIcon();

    IProductSectionOverlay setValueAndPressEnterProductNameAsReported(String productNameAsReported);

    IPriorVaccineRelatedAdverseEventFullViewEdit setAEAsReportedAndPressEnter(String aeAsReported);

    IPriorVaccineRelatedAdverseEventFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IPriorVaccineRelatedAdverseEventFullViewEdit verifyAeAsReported(String aeAsReported);

    IPriorVaccineRelatedAdverseEventFullViewEdit verifyAEMedDraLLT(String meddraLLT);

    IPriorVaccineRelatedAdverseEventFullViewEdit verifyAEMeDdraPT(String meddraPT);
}
