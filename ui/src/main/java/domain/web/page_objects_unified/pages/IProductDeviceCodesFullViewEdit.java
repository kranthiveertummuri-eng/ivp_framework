package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.IProductDeviceCodeOverlay;

public interface IProductDeviceCodesFullViewEdit {
    IProductDeviceCodesFullViewEdit selectInvestigatorType(String investigatorType);

    IProductDeviceCodesFullViewEdit setDeviceCodingField(String deviceCodingField);

    IProductDeviceCodeOverlay clickDeviceCodingBrowserIcon();

    IProductDeviceCodeOverlay verifyTermPath(String expectedTermPath);
}
