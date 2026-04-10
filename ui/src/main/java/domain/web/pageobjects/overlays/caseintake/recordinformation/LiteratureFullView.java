package domain.web.pageobjects.overlays.caseintake.recordinformation;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.time.Duration;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LiteratureFullView implements ILiteratureFullView {

    private final SelenideElement parent = $x("//p[contains(@id, 'CSR_Literature__c')]");
    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";

    private final SelenideElement author = parent.$x(String.format(fieldFormat, "Author")),
            title = parent.$x(String.format(fieldFormat, "Title")),
            volume = parent.$x(String.format(fieldFormat, "Volume")),
            journal = parent.$x(String.format(fieldFormat, "Journal")),
            pages = parent.$x(String.format(fieldFormat, "Pages")),
            year = parent.$x(String.format(fieldFormat, "Year"));


    @Override
    public ILiteratureFullView verifyAuthor(String value) {
        author.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyTitle(String value) {
        title.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyVolume(String value) {
        volume.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyPages(String value) {
        pages.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyJournal(String value) {
        journal.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }

    @Override
    public ILiteratureFullView verifyYear(String value) {
        year.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(value(value));
        return CaseIntakePageFactory.getLiteratureFullView();
    }
}
