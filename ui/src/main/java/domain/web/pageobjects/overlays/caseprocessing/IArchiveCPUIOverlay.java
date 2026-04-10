package domain.web.pageobjects.overlays.caseprocessing;

import data.enums.caseprocessing.ArchiveCPJustification;

public interface IArchiveCPUIOverlay {

    IArchiveCPUIOverlay verifyPopupOpen();

    IArchiveCPUIOverlay save();

    IArchiveCPUIOverlay cancel();

    IArchiveCPUIOverlay typeJustification(String caseNumber);

    IArchiveCPUIOverlay selectJustification(ArchiveCPJustification justification);

    IArchiveCPUIOverlay confirmArchiveBtn();

    IArchiveCPUIOverlay verifyNotificationAlert(String error);

    IArchiveCPUIOverlay verifyErrorMessage(String error);
}
