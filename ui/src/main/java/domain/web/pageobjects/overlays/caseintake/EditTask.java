package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class EditTask implements IEditTask{


    SelenideElement parent = $("div.slds-modal__content.slds-p-around--medium");

    SelenideElement save_Btn = parent.$$("button").find(exactText(LocalizationUtils.translate("Save")));

    SelenideElement status = parent.$x(".//span[contains(@class, 'uiPicklistLabel')]").$$("span").findBy(exactText(LocalizationUtils.translate("Status"))).parent().parent().$x(".//a");
    SelenideElement priority = parent.$x(".//span[contains(@class, 'uiPicklistLabel')]//span[text()='"+LocalizationUtils.translate("Priority")+"']").parent().parent().$x(".//a");


    @Override
    public IEditTask updateStatus(String Status) {
        status.shouldBe(visible, Duration.ofSeconds(20)).click();
        SelenideElement inputValue = $x(".//li[contains(@class, 'uiMenuItem')]//a[contains(text(), '"+LocalizationUtils.translate(Status)+"')]");
        inputValue.click();
        return UnifiedPageFactory.getEditTaskView();
    }

    @Override
    public IEditTask updatePriority(String Priority) {
        priority.shouldBe(visible, Duration.ofSeconds(20)).click();
        SelenideElement inputValue = $x(".//li[contains(@class, 'uiMenuItem')]//a[contains(text(), '"+LocalizationUtils.translate(Priority)+"')]");
        inputValue.click();
        return UnifiedPageFactory.getEditTaskView();
    }

    @Override
    public ITask clickOnSaveButton() {
        save_Btn.shouldBe(visible, Duration.ofSeconds(20)).click();
        return UnifiedPageFactory.getTaskView();
    }
}
