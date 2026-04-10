package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.ICaseDetails;

public interface IInformationOverlay {
    IInformationOverlay verifyInformationPopupMessage(String message);

    ICaseDetails ok();

    IInformationOverlay verifyInformationPopupIsNotVisible();
}
