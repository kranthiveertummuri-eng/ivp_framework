package domain.web.pageobjects.overlays.caseprocessing;

import domain.web.page_objects_unified.pages.ILocalPacketView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ILocalPacketDeleteOverlay {

    ILocalPacketDeleteOverlay verifyDeleteJustification(String expectedDeleteJustification);

    ILocalPacketDeleteOverlay setDeleteJustification(String deleteJustification);

    ILocalPacketDeleteOverlay setDeleteJustificationOther(String deleteJustificationOther);

    ILocalPacketDeleteConfirmOverlay clickDelete();
}
