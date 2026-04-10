package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.picklists.TaskPriority;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class Task implements ITask{

    SelenideElement modalParent = $("div.flexipageBaseRecordHomeTemplateDesktop");

    SelenideElement subject = modalParent.$$("span").findBy(exactText(LocalizationUtils.translate("Subject")));
    SelenideElement subject_Txt = modalParent.$x(".//span[text()='"+LocalizationUtils.translate("Subject")+"']/../..//span[contains(@class, 'field-value')]");

    SelenideElement status = modalParent.$$("span").findBy(exactText(LocalizationUtils.translate("Status")));

    SelenideElement status_Txt = modalParent.$x(".//span[text()='"+LocalizationUtils.translate("Status")+"']/../..//span[contains(@class, 'field-value')]");

    SelenideElement createdBy = modalParent.$$("span").findBy(exactText(LocalizationUtils.translate("Created By")));
    SelenideElement createdBy_Txt = modalParent.$$("span").findBy(Condition.exactText(LocalizationUtils.translate("Created By"))).parent().parent().$x(".//a");

    SelenideElement description_Label = modalParent.$$("span").findBy(exactText(LocalizationUtils.translate("Description")));

    SelenideElement description_Txt = modalParent.$x(".//span[text()='"+LocalizationUtils.translate("Description")+"']/../..//span[contains(@class, 'field-value')]");

    SelenideElement priority_Label = modalParent.$$("span").findBy(exactText(LocalizationUtils.translate("Priority")));
    SelenideElement priority_Txt = modalParent.$x(".//span[text()='"+LocalizationUtils.translate("Priority")+"']/../..//span[contains(@class, 'field-value')]");

    SelenideElement edit_Btn = modalParent.$$("a").findBy(Condition.text(LocalizationUtils.translate("Edit")));






    @Override
    public ITask verifySubjectValue(String subject) {
        subject_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(Condition.text(subject));
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public ITask verifyStatusValue(String status) {
        status_Txt.shouldBe(Condition.visible, Duration.ofSeconds(20)).shouldHave(Condition.text(status));
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public ITask verifyDescriptionValue(String description) {
        description_Txt.shouldBe(Condition.visible, Duration.ofSeconds(20)).shouldHave(Condition.text(description));
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public ITask verifyCreatedByValue(String createdBy) {
        createdBy_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(Condition.text(createdBy));
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public ITask verifyPriorityValue(TaskPriority priority) {
        priority_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(Condition.text(String.valueOf(LocalizationUtils.translate(priority.getName()))));
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public IEditTask clickOnEdit() {
        edit_Btn.shouldBe(Condition.visible, Duration.ofSeconds(20)).click();
        return UnifiedPageFactory.getEditTaskView();
    }
}
