package domain.web.page_objects_unified.pages;

public interface IVaccineHistoryFullViewEdit {

    IVaccineHistoryFullViewEdit setVaccinationDate(String vacDateValue);

    IVaccineHistoryFullViewEdit selectRouteOfAdministration(String routeAdminValue);

    IVaccineHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue);

    IVaccineHistoryFullViewEdit checkProductNameFieldDisabled();

    IVaccineHistoryFullViewEdit checkGenericNameFieldDisabled();

    IVaccineHistoryFullViewEdit selectVaccinationSite(String vacSiteValue);

    IVaccineHistoryFullViewEdit selectNumberOfDoses(String numDoseValue);

    IVaccineHistoryFullViewEdit setManufacturer(String manufactValue);

    IVaccineHistoryFullViewEdit setBatchLotId(String batchLotValue);

    IVaccineHistoryFullViewEdit selectIncludeInBlock14CB(String inclBlock14CB);


}
