package domain.web.page_objects_unified.pages;

public interface ILiteratureFullView {
    ILiteratureFullView clickOnEditButtonFullView();

    ILiteratureFullView clickOnSaveButtonFullView();

    ILiteratureFullView verifyAuthor(String author);

    ILiteratureFullView verifyTitle(String title);

    ILiteratureFullView verifyTitleNFValue(String nfValue);

    ILiteratureFullView verifyJournal(String journal);

    ILiteratureFullView verifyYear(String year);

    ILiteratureFullView verifyVolume(String volume);

    ILiteratureFullView verifyPages(String pages);

    ILiteratureFullView verifyDigitalObjectIdentifier(String digitalObjectIdentifier);

}
