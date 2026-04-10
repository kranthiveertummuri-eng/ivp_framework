package domain.web.page_objects_unified.pages;

public interface IPatientVaccineHistoryFullView {
    IPatientVaccineHistoryFullView verifyVaccinationDate(String VaccDate);

    IPatientVaccineHistoryFullView verifyRouteofAdministration(String routeofAdm);

    IPatientVaccineHistoryFullView verifyProductNameasRepo(String prodName);

    IPatientVaccineHistoryFullView verifyProductName(String prodName);

    IPatientVaccineHistoryFullView verifyGenericName(String genName);

    IPatientVaccineHistoryFullView verifyVaccinationSite(String vaccSite);

    IPatientVaccineHistoryFullView verifyNumberofDose(String numDose);

    IPatientVaccineHistoryFullView verifyManufacturer(String Manufacturer);

    IPatientVaccineHistoryFullView verifyBatchLotId(String BatchLotId);

    IPatientVaccineHistoryFullView verifyValueForNFField(String label, String value);

    IPatientVaccineHistoryFullView verifyIncludeInBlock14(String IncludeInBlock14);

    IPatientVaccineHistoryFullView verifyMPIDLabel(String label);

    IPatientVaccineHistoryFullView verifyLabelVaccineGivenWithinFourWeeks(String label);

    IPatientVaccineHistoryFullView verifyMPIDVersionLabel(String label);
}
