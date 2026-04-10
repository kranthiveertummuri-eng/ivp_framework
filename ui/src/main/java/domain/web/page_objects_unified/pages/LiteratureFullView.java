package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LiteratureFullView implements ILiteratureFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");


    @Override
    public ILiteratureFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyAuthor(String author) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Author", author);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyTitle(String title) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Title", title);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyTitleNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Title NF", nfValue);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyJournal(String journal) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Journal", journal);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyYear(String year) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Year", year);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyVolume(String volume) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Volume", volume);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyPages(String pages) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Pages", pages);
        return UnifiedPageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyDigitalObjectIdentifier(String digitalObjectIdentifier) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Digital Object Identifier", digitalObjectIdentifier);
        return UnifiedPageFactory.getLiteratureFullView();
    }
}
