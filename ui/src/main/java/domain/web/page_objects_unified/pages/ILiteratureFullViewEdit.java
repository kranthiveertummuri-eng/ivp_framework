package domain.web.page_objects_unified.pages;

public interface ILiteratureFullViewEdit {
    ILiteratureFullViewEdit setAuthor(String author);

    ILiteratureFullViewEdit setTitle(String title);

    ILiteratureFullViewEdit selectTitleNFValue(String nfValue);

    ILiteratureFullViewEdit setJournal(String journal);

    ILiteratureFullViewEdit setYear(String year);

    ILiteratureFullViewEdit setVolume(String volume);

    ILiteratureFullViewEdit setPages(String pages);

    ILiteratureFullViewEdit setDigitalObjectIdentifier(String digitalObjectIdentifier);

    ILiteratureFullViewEdit saveLiteratureDetails();

    ILiteratureFullViewEdit cancelLiteratureDetails();

    ILiteratureFullViewEdit verifyLiteraturePageLayout();
}
