package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ILiteratureOverlay {
    ILiteratureOverlay verifyInputFieldsDisabled();

    ILiteratureOverlay verifyInputFieldsEnabled();

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    ILiteratureOverlay fillAuthor(String author);

    ILiteratureOverlay fillTitle(String title);

    ILiteratureOverlay fillJournal(String journal);

    ILiteratureOverlay fillYear(String year);

    ILiteratureOverlay fillVolume(String volume);

    ILiteratureOverlay fillPages(String pages);

    ILiteratureOverlay fillDigitalObjectIdentifier(String digitalObjectIdentifier);
}
