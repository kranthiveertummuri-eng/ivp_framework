package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LiteratureFullViewEdit implements ILiteratureFullViewEdit {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    SelenideElement authorFieldValue = parent.$$("div").findBy(text("Author")).$x(".//input");
    SelenideElement titleFieldValue = parent.$$("div").findBy(text("Title")).$x(".//input");
    SelenideElement journalFieldValue = parent.$$("div").findBy(text("Journal")).$x(".//input");
    SelenideElement yearFieldValue = parent.$$("div").findBy(text("Year")).$x(".//input");
    SelenideElement volumeFieldValue = parent.$$("div").findBy(text("Volume")).$x(".//input");
    SelenideElement pagesFieldValue = parent.$$("div").findBy(text("Pages")).$x(".//input");
    SelenideElement digitalObjectIdentifierFieldValue = parent.$$("div").findBy(text("Digital Object Identifier")).$x(".//input");
    SelenideElement literatureSave = parent.$x(".//button[@title='Save']");
    SelenideElement literatureCancel = parent.$x(".//button[@title='Cancel']");

    @Override
    public ILiteratureFullViewEdit setAuthor(String author) {
        authorFieldValue.shouldBe(enabled).setValue(author);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setTitle(String title) {
        titleFieldValue.shouldBe(enabled).setValue(title);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit selectTitleNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Title", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Title", nfValue);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setJournal(String journal) {
        journalFieldValue.shouldBe(enabled).setValue(journal);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setYear(String year) {
        yearFieldValue.shouldBe(enabled).setValue(year);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setVolume(String volume) {
        volumeFieldValue.shouldBe(enabled).setValue(volume);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setPages(String pages) {
        pagesFieldValue.shouldBe(enabled).setValue(pages);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit setDigitalObjectIdentifier(String digitalObjectIdentifier) {
        digitalObjectIdentifierFieldValue.shouldBe(enabled).setValue(digitalObjectIdentifier);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit verifyLiteraturePageLayout() {
        authorFieldValue.shouldBe(visible);
        titleFieldValue.shouldBe(visible);
        journalFieldValue.shouldBe(visible);
        yearFieldValue.shouldBe(visible);
        volumeFieldValue.shouldBe(visible);
        pagesFieldValue.shouldBe(visible);
        digitalObjectIdentifierFieldValue.shouldBe(visible);
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit saveLiteratureDetails() {
        literatureSave.click();
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }

    @Override
    public ILiteratureFullViewEdit cancelLiteratureDetails() {
        literatureCancel.click();
        return UnifiedPageFactory.getLiteratureFullViewEditPage();
    }
}
