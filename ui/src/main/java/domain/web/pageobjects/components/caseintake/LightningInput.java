package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;

public class LightningInput implements ILightningInput {

    private SelenideElement inputField;
    private String name;

    public LightningInput(SelenideElement parent, String inputFieldName) {
        this.name = inputFieldName;
        inputField = parent.$$("label").find(Condition.exactText(inputFieldName)).parent().$x(".//input");
    }

    @Override
    public void verifyIsFieldEditable(Boolean state) {
        inputField.shouldHave(state ? Condition.enabled.because("InputField: '" + name + "' should be disabled") : Condition.disabled.because("InputField: '" + name + "' should be enabled"));
    }

    @Override
    public void verifyIsFieldVisible(Boolean state) {
        inputField.shouldHave(state ? Condition.visible.because("InputField: '" + name + "' should be disabled") : not(Condition.visible.because("InputField: '" + name + "' should be enabled")));
    }
    @Override
    public void setValue(String value) {
        inputField.shouldHave(enabled).scrollIntoView(false).click();
        inputField.closest(".slds-combobox").$x(".//ul[@class='slds-listbox slds-listbox_vertical']").$$("li").find(text(value)).click();
    }
}
