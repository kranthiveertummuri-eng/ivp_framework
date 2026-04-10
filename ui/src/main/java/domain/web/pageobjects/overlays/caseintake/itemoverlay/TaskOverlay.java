package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.TaskPriority;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.SAVE;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.overlays.caseintake.itemoverlay.TaskOverlay.TaskFields.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class TaskOverlay extends AbstractOverlay implements ITaskOverlay {

    private final SelenideElement parent = $$("h2").find(Condition.exactText("New Task")).closest(".slds-modal__container"),
            saveBtn = parent.$x(".//button[text()='" + UIStrings.SAVE + "']"),
            subjectFld = parent.$x(".//*[text()='" + LocalizationUtils.translate(SUBJECT.getName()) + "']/following-sibling::*//input"),
            priorityDropdown = parent.$$("label").find(text(LocalizationUtils.translate(PRIORITY.getName()))).$x("./following-sibling::div//button"),
            descriptionFld = parent.$$("label").find(text(LocalizationUtils.translate(DESCRIPTION.getName()))).$x("./following-sibling::div//textarea"),
            clearUserButton = parent.$$("button").find(attribute("title", "Clear")),
            searchOwner = parent.$x(".//label[text() = 'Assignee user']/..//input"),
            priorityErrorMessage = parent.$$x(".//label[text() = 'Priority']/following-sibling::div").find(text("Complete this field."));

    ElementsCollection priorityValue = parent.$$x(".//lightning-base-combobox-item");

    @Override
    public ITaskOverlay save() {
        saveBtn.shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay verifyPopupOpen() {
        verifyElementDisplayed(parent, true);
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay verifyPriorityErrorMessage(boolean isDisplayed) {
        verifyElementDisplayed(priorityErrorMessage, isDisplayed);
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay populateSubject(String value) {
        subjectFld.shouldBe(visible, TimeUtils.TIMEOUT_XL).sendKeys(value);
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay populateDescription(String value) {
        descriptionFld.sendKeys(value);
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay selectPriority(TaskPriority value) {
        $x(".//div[./label//text()='" + PRIORITY.getName() + "']//select").shouldBe(visible).selectOption(value.getName());
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay changeUser(String userName) {
        clearUserButton.execute(jsClick());
        searchOwner.click();
        searchOwner.sendKeys(userName);
        Selenide.sleep(1000);
        parent.$x(".//li//div[@data-name = '" + userName + "']").scrollIntoView(true).click();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Override
    public ITaskOverlay selectPriorityCI(String value) {
        getCaseProcessingComponents(parent, LocalizationUtils.translate(PRIORITY.getName()), this).selectItem(value);
        return CaseIntakePageFactory.getWrappedTaskOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum TaskFields {
        PRIORITY("Priority"),
        SUBJECT("Subject"),
        DESCRIPTION("Description");

        String name;
    }
}

