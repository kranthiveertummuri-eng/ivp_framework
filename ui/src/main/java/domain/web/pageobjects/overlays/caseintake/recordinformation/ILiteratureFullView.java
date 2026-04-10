package domain.web.pageobjects.overlays.caseintake.recordinformation;

public interface ILiteratureFullView {
    ILiteratureFullView verifyAuthor(final String value);

    ILiteratureFullView verifyTitle(final String value);

    ILiteratureFullView verifyVolume(final String value);

    ILiteratureFullView verifyPages(final String value);

    ILiteratureFullView verifyJournal(final String value);

    ILiteratureFullView verifyYear(final String value);

}
