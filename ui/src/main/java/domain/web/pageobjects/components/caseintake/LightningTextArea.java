package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;

public class LightningTextArea implements ILightningTextArea {

    private SelenideElement textAreaField, parent1;
    private String name;

    public LightningTextArea(SelenideElement parent, String textareaName) {
        this.name = textareaName;
        textAreaField = parent.$$("label").find(Condition.exactText(textareaName)).parent().$x(".//textarea");
    }

    @Override
    public void verifyIsFieldEditable(Boolean state) {
        textAreaField.shouldHave(state ? Condition.enabled.because("Textarea: " + name + " should be disabled") : Condition.disabled.because("Textarea: " + name + " should be enabled"));
    }

    @Override
    public void verifyIsFieldVisible(Boolean state) {
        textAreaField.shouldHave(state ? visible.because("Textarea: " + name + " should not be exist") : not(visible.because("Textarea: " + name + " should be exist")));
    }

    @Override
    public void verifyIsFieldExist(Boolean state) {
        textAreaField.shouldHave(state ? exist : not(exist));
    }
}
