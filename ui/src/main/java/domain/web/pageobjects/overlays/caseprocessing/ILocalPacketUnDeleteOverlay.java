package domain.web.pageobjects.overlays.caseprocessing;

public interface ILocalPacketUnDeleteOverlay {

    ILocalPacketUnDeleteOverlay verifyUnDeleteJustification(String expectedDeleteJustification);

    ILocalPacketUnDeleteOverlay setUnDeleteJustification(String deleteJustification);

    ILocalPacketUnDeleteOverlay setUnDeleteJustificationOther(String deleteJustificationOther);

    ILocalPacketUnDeleteOverlay clickUnDelete();
}
