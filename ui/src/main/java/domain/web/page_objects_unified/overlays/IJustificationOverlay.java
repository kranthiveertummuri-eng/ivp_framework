package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.ICaseDetails;

public interface IJustificationOverlay {


    IJustificationOverlay verifyInvalidJustificationText(String justificationReason);

    ICaseDetails clickOnOKButton();
}
