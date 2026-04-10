package domain.web.page_objects_unified.pages;

public interface IVaccineHistoryFullView {

    IVaccineHistoryFullView verifyVaccinationDate(String vacDateValue);

    IVaccineHistoryFullView verifyRouteOfAdministration(String routeAdminValue);

    IVaccineHistoryFullView verifyProductNameAsReported(String prodNameRepoValue);

    IVaccineHistoryFullView verifyProductName(String prodNameValue);

    IVaccineHistoryFullView verifyGenericName(String genericNameValue);

    IVaccineHistoryFullView verifyVaccinationSite(String vacSiteValue);

    IVaccineHistoryFullView verifyNumberOfDoses(String numDoseValue);

    IVaccineHistoryFullView verifyManufacturer(String manufactValue);

    IVaccineHistoryFullView verifyBatchLotId(String batchLotValue);

    IVaccineHistoryFullView verifyIncludeInBlock14CB(String inclBlock14CB);


}
