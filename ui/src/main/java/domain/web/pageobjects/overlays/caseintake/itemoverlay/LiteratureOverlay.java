package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;

import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Elements.INPUT;
import static utils.JavaScriptFunction.waitForHTML;

public class LiteratureOverlay implements ILiteratureOverlay {

    private final SelenideElement parent = $$("h2").find(Condition.exactText("New Literature")).closest(".modal-container");
    private final ICPOverlayTemplate studyOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement cancelButton = $$("button").find(Condition.exactText("Cancel")),
            saveButton = $$("button").find(Condition.exactText("Save")),
            authorInput = $x("//label[text()='Author']").parent().$x(".//input"),
            titleTextArea = $x("//label[text()='Title']").parent().$x(".//textarea"),
            journalInput = $x("//label[text()='Journal']").parent().$x(".//input"),
            yearInput = $x("//label[text()='Year']").parent().$x(".//input"),
            volumeInput = $x("//label[text()='Volume']").parent().$x(".//input"),
            pagesInput = $x("//label[text()='Pages']").parent().$x(".//input"),
            digitalIdentifierTextArea = $x("//label[text()='Digital Object Identifier']").parent().$x(".//textarea");

    @Override
    public ILiteratureOverlay verifyInputFieldsDisabled() {
        for (LiteratureOverlayFields c : LiteratureOverlayFields.values()) {
            if (c.label.equals(INPUT.getName())) {
                studyOverlay.verifyInputFieldDisabled(c.name);
            }
        }
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay verifyInputFieldsEnabled() {
        for (LiteratureOverlayFields c : LiteratureOverlayFields.values()) {
            if (c.label.equals(INPUT.getName())) {
                studyOverlay.verifyInputFieldEnabled(c.name);
            }
        }
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.shouldBe(Condition.enabled).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveButton.shouldBe(Condition.enabled).execute(JavaScriptFunction.jsClick());
        SeleniumUtils.waitUntil(parent, not(visible));
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ILiteratureOverlay fillAuthor(String author) {
        authorInput.sendKeys(author);
        waitForHTML();
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillTitle(String title) {
        titleTextArea.sendKeys(title);
        waitForHTML();
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillJournal(String journal) {
        journalInput.sendKeys(journal);
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillYear(String year) {
        yearInput.sendKeys(year);
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillVolume(String volume) {
        volumeInput.sendKeys(volume);
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillPages(String pages) {
        pagesInput.sendKeys(pages);
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ILiteratureOverlay fillDigitalObjectIdentifier(String digitalObjectIdentifier) {
        digitalIdentifierTextArea.sendKeys(digitalObjectIdentifier);
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    public enum LiteratureOverlayFields {
        AUTHOR(INPUT.getName(), "Author"),
        TITLE(INPUT.getName(), "Title"),
        JOURNAL(INPUT.getName(), "Journal"),
        YEAR(INPUT.getName(), "Year"),
        VOLUME(INPUT.getName(), "Volume"),
        PAGES(INPUT.getName(), "Pages"),
        DIGITAL_OBJECT_IDENTIFIER(INPUT.getName(), "Digital Object Identifier");

        public final String label;
        public final String name;

        LiteratureOverlayFields(String label, String name) {
            this.label = label;
            this.name = name;
        }
    }
}
