package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.ICaseDetails;

public interface ICopyCaseOverlay {

    ICopyCaseOverlay verifyRemovePIIInformationButtonState(Boolean expectedState);

    ICopyCaseOverlay verifyRemovePIIInformationButtonActiveInactive(Boolean expectedActiveState);

    ICaseDetails clickCreateButton();

    ICopyCaseOverlay switchOffPIIToggle();

}
