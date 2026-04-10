package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;

public interface ICauseOfDeathAutopsyOverlay {

    ICauseOfDeathAutopsyOverlay verifyPopupOpen();

    ICauseOfDeathAutopsyOverlay save();

    ICauseOfDeathAutopsyOverlay verifyDescriptionMedDRALLT(String value);

    IMedDRABrowserOverlay openMedDRABrowser();

    ICauseOfDeathAutopsyOverlay fillDescriptionAsReported(String value);

}
