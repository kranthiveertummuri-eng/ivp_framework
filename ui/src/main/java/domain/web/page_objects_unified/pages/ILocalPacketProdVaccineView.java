package domain.web.page_objects_unified.pages;



import data.models.caseprocessing.LocalProductVaccineModel;

import java.util.Map;

public interface ILocalPacketProdVaccineView {

    ILocalPacketProdVaccineView verifyIfFieldsArePresent(Map<String, Boolean> fieldsShouldBePresent);

    ILocalPacketProdVaccineView verifyVaccineAdministerBy(String expectedValue);

    ILocalPacketProdVaccineView verifyTitle(String expectedValue);

    ILocalPacketProdVaccineView verifyMiddleName(String expectedValue);

    ILocalPacketProdVaccineView verifyFirstName(String expectedValue);

    ILocalPacketProdVaccineView verifyLastName(String expectedValue);

    ILocalPacketProdVaccineView verifyAllFields(LocalProductVaccineModel vaccineModel);
}
