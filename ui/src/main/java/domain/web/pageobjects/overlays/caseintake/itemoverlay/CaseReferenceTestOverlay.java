package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.openqa.selenium.Keys;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Button.CANCEL;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CaseReferenceTestOverlay implements ICaseReferenceTestOverlay {

    private final SelenideElement parent = $$("h1").find(ownText("Case Reference")).closest(".modal-container");
    private SelenideElement cancelButton = parent.$$("button").find(attribute("title",CANCEL.getName()));
    private SelenideElement saveButton = parent.$$("button").find(exactText("Save"));
    private SelenideElement internalExternalDropdown = parent.$x(".//label[contains(text(), 'Internal/External')]/..//lightning-base-combobox");
    private SelenideElement typeField = parent.$x(".//label[contains(text(), 'Type')]/..//input");

    private ElementsCollection inputField = parent.$$x(".//label");
    private ElementsCollection dropdownOptions = parent.$$x(".//lightning-base-combobox-item//span");
    private SelenideElement referenceIdTooltip=parent.$x(".//div/label[text()='Reference Id']").parent().$x(".//lightning-primitive-icon");
    private SelenideElement noteTooltip=parent.$x(".//div/label[text()='Note']").parent().$x(".//lightning-primitive-icon");

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICaseReferenceTestOverlay fillReferenceId(String value) {
        inputField.find(text("Reference Id")).parent().$x(".//input").sendKeys(value);
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay fillNote(String value) {
        inputField.find(text("Note")).parent().$x(".//input").sendKeys(value);
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay verifyReference(String value) {
        inputField.find(ownText("Reference Id")).shouldHave(text(value));
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay fillType(String value) {
        typeField.sendKeys(value);
        Selenide.actions().sendKeys(Keys.ARROW_DOWN).pause(200).sendKeys(Keys.ENTER).build().perform();
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay verifyPopUp(boolean isDisplayed) {
        SeleniumUtils.verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay selectValueFromDropdown(String option) {
        internalExternalDropdown.click();
        Selenide.sleep(500);
        dropdownOptions.find(text(option)).execute(jsClick());
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        waitForHTML();
        saveButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICaseReferenceTestOverlay verifyReferenceIDToolTip() {
        waitForHTML();
        referenceIdTooltip.shouldNot(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }
    @Override
    public ICaseReferenceTestOverlay verifyNotesToolTip() {
        waitForHTML();
        noteTooltip.shouldNot(visible, Duration.ofSeconds(10));
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum InternalExternalEnum {
        NONE("--None--"),
        INTERNAL("Internal"),
        EXTERNAL("External");

        public String value;
    }
}
