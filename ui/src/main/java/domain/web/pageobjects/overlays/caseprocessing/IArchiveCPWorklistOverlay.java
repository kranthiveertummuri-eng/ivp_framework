package domain.web.pageobjects.overlays.caseprocessing;

import data.enums.caseprocessing.ArchiveCPJustification;

public interface IArchiveCPWorklistOverlay {

    IArchiveCPWorklistOverlay verifyPopupOpen();

    IArchiveCPWorklistOverlay save();

    IArchiveCPWorklistOverlay cancel();

    IArchiveCPWorklistOverlay selectJustification(ArchiveCPJustification justification);

    IArchiveCPWorklistOverlay verifyErrorMessage(String caseNumber);

    IArchiveCPWorklistOverlay typeJustification(String comment);

    IArchiveCPWorklistOverlay verifyArchiveError(String comment);

    IArchiveCPWorklistOverlay confirmMultipleArchiveCase();

}
