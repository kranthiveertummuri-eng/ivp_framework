package domain.web.page_objects_unified.pages;



import data.dto.LocalProductVaccineBooleanDto;

public interface ILocalPacketProdVaccineFullViewEdit {

    ILocalPacketProdVaccineFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketProdVaccineFullViewEdit verifyIfFieldsAreEnabled(LocalProductVaccineBooleanDto localProductVaccineBooleanDto);

    ILocalPacketProdVaccineFullViewEdit clickCancelButton();
}
