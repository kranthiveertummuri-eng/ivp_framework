package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseprocessing.ArchiveCPJustification;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ArchiveCPWorklistOverlay implements IArchiveCPWorklistOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Archive")).closest(".slds-modal__container"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            cancelButton = parent.$$("button").find(Condition.exactText("Cancel")),
            justificationDropdown = parent.$x(".//*[@class = 'select']"),
            archiveJustificationOther = parent.$x(".//textarea"),
            errorMessage = parent.$x(".//ul[@class = 'errorsList']/li"),
            confirmMultipleCaseArchive = $x(".//button[@title = 'OK']");

    @Override
    public IArchiveCPWorklistOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedArchiveCPOverlay();
    }

    @Override
    public IArchiveCPWorklistOverlay verifyErrorMessage(String caseNumber) {
        waitForHTML();
        String errorText = String.format("Case #%s cannot be archived as they are not yet closed in the workflow", caseNumber);
        errorMessage.shouldHave(exactText(errorText))
                .getCssValue("color").equals("rgba(234, 0, 30, 1)");
        return CaseIntakePageFactory.getWrappedArchiveCPOverlay();
    }

    @Override
    public IArchiveCPWorklistOverlay save() {
        waitForHTML();
        saveButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay selectJustification(ArchiveCPJustification justification) {
        waitForHTML();
        justificationDropdown.execute(jsClick());
        Selenide.sleep(1000);
        SelenideElement justificationElement = $x(".//li[@role = 'presentation']/a[text() = '" + justification.getName() + "']");
        justificationElement.click();
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay typeJustification(String comment) {
        archiveJustificationOther.setValue(comment);
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay verifyArchiveError(String comment) {
        errorMessage.shouldHave(exactText(comment));
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay confirmMultipleArchiveCase() {
        confirmMultipleCaseArchive.shouldBe(visible).execute(jsClick());
        waitForHTML();
        return this;
    }





}