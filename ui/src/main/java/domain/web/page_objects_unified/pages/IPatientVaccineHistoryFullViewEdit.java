package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;

import java.util.List;

public interface IPatientVaccineHistoryFullViewEdit {
    IPatientVaccineHistoryFullViewEdit setAge(String vaccDate);

    IPatientVaccineHistoryFullViewEdit setbatchLotID(String batchlotid);

    IPatientVaccineHistoryFullViewEdit setManufacturer(String manufact);

    IPatientVaccineHistoryFullViewEdit selectRouteofAdministration(String routeofAdm);

    IPatientVaccineHistoryFullViewEdit selectVaccinationSite(String VaccinatioSite);

    IPatientVaccineHistoryFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    IPatientVaccineHistoryFullViewEdit verifyMPIDLabel(String label);

    IPatientVaccineHistoryFullViewEdit verifyLabelVaccineGivenWithinFourWeeks(String label);

    IPatientVaccineHistoryFullViewEdit verifyMPIDVersionLabel(String label);

    ICaseDetails clickSave();

    IPatientVaccineHistoryFullViewEdit selectNumberofDoses(String NumberofDoses);

    IPatientVaccineHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue);

    ICPJDrugBrowserOverlay clickJDrugBrowserIcon();

    IProductSectionOverlay setValueAndPressEnterProductNameAsReported(String productNameAsReported);
}
