package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseprocessing.ArchiveCPJustification;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ArchiveCPUIOverlay implements IArchiveCPUIOverlay {

    SelenideElement parent = $(".slds-modal__container"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            cancelButton = parent.$$("button").find(Condition.exactText("Cancel")),
            justificationFld = parent.$x(".//textarea"),
            archiveDropdown = parent.$x(".//label[text() = 'Archive Justification']").parent().$x(".//input"),
            yesButton = $x(".//button[text() = 'Yes']"),
            alertMessage = parent.$x(".//div[@role = 'alert']//p"),
            errorMessage = parent.$x(".//label[text() = 'Archive Justification Other' and not(@for = 'comment')]/../../../following-sibling::lightning-formatted-text");

    @Override
    public IArchiveCPUIOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }

    @Override
    public IArchiveCPUIOverlay typeJustification(String justification) {
        waitForHTML();
        justificationFld.setValue(justification);
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }

    @Override
    public IArchiveCPUIOverlay save() {
        waitForHTML();
        saveButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPUIOverlay selectJustification(ArchiveCPJustification justification) {
        waitForHTML();
        archiveDropdown.execute(jsClick());
        Selenide.sleep(500);
        SelenideElement justificationElement = $x(".//lightning-base-combobox-item//span[text() = '" + justification.getName() + "']");
        justificationElement.execute(jsClick());
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }

    @Override
    public IArchiveCPUIOverlay cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPUIOverlay confirmArchiveBtn() {
        yesButton.shouldBe(visible).execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IArchiveCPUIOverlay verifyNotificationAlert(String error) {
        alertMessage.shouldBe(visible).shouldBe(exactText(error));
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }

    @Override
    public IArchiveCPUIOverlay verifyErrorMessage(String error) {
        errorMessage.shouldBe(visible).shouldBe(exactText(error));
        return CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
    }
}