package domain.web.page_objects_unified.pages;

import data.dto.LocalProductDeviceBooleanDto;

public interface ILocalPacketProdDeviceFullViewEdit {

    ILocalPacketProdDeviceFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketProdDeviceFullViewEdit verifyIfFieldsAreEnabled(LocalProductDeviceBooleanDto localProductVaccineBooleanDto);

    ILocalPacketProdDeviceFullViewEdit clickCancelButton();
}
