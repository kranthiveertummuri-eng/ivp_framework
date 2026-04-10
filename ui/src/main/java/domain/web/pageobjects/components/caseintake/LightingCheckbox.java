package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.*;


public class LightingCheckbox implements ILightingCheckbox {

    private SelenideElement checkbox;
    private String name;

    public LightingCheckbox(SelenideElement parent, String checkBoxName) {
        this.name = checkBoxName;
        checkbox = parent.$$("label").find(Condition.exactText(checkBoxName)).parent().$x(".//input");
    }

    @Override
    public void verifyIsFieldEditable(Boolean state) {
        checkbox.shouldNotHave(state ? Condition.enabled.because("CheckBox: " + name + " should be disabled") : Condition.disabled.because("CheckBox: " + name + " should be enabled"));
    }

    @Override
    public void verifyIsCheckboxSelected(boolean state) {
        checkbox.scrollIntoView(true);
        checkbox.shouldBe(state ? selected : not(selected));
    }

    @Override
    public void selectCheckbox() {
        checkbox.execute(JavaScriptFunction.jsClick());
    }

    @Override
    public void isCheckboxExist(boolean isExist) {
        checkbox.shouldBe(isExist ? exist : not(exist));
    }

    @Override
    public void isCheckboxEnabled(boolean isEnabled) {
        checkbox.shouldBe(isEnabled ? enabled : not(enabled));
    }
}