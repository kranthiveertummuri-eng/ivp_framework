package domain.web.pageobjects.overlays.caseprocessing;

import domain.web.page_objects_unified.pages.ILocalPacketView;

public interface ILocalPacketDeleteConfirmOverlay {

    ILocalPacketDeleteConfirmOverlay verifyConfirmationMessage(String expectedMessage);

    ILocalPacketView clickCancel();

    ILocalPacketView clickOK();
}
