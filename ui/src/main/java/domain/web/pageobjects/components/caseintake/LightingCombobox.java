package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.AbstractComponent;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.textsInAnyOrder;
import static com.codeborne.selenide.Condition.*;
import static utils.JavaScriptFunction.jsClick;

public class LightingCombobox<T> extends AbstractComponent implements ILightingCombobox {

    private T page;
    private SelenideElement combobox;
    private String name;

    public LightingCombobox(SelenideElement parent, String comboboxName) {
        this.combobox = parent.$$x(".//label").find(matchText(comboboxName)).parent().$x(".//lightning-base-combobox|button");
        this.name = comboboxName;
    }
    public LightingCombobox(SelenideElement parent, String comboboxName, T page) {
        this.page = page;
        this.combobox = parent.$$x(".//label").filter(visible)
                .find(or("exact or match", exactText(comboboxName), matchText(".*" + comboboxName + ".*")))
                .parent()
                .$x(".//lightning-base-combobox");
        this.name = comboboxName;
    }
    @Override
    public void verifyIsFieldEditable(Boolean state) {
        combobox.shouldNotHave(state ? Condition.enabled.because("Comboboc: " + name + " should be disabled") : Condition.disabled.because("Comboboc: " + name + " should be enabled"));
    }

    public ILightingCombobox<T> verifySelectedItem(String item) {
        combobox.$x(".//button").should(visible).should(text(item));
        return this;
    }

    @Override
    public ILightingCombobox verifyItemsExist(List comboboxItems) {
        combobox.$x(".//button").click();
        combobox.$$x(".//div//lightning-base-combobox-item")
                .shouldHave(textsInAnyOrder(comboboxItems));
        combobox.$x(".//button").click();
        return this;
    }

    @Override
    public void verifyIsFieldVisible(Boolean state) {
        combobox.shouldNotHave(state ? visible.because("Comboboc: " + name + " should be visible") : not(visible.because("Comboboc: " + name + " should not be visible")));
    }

    @Override
    public LightingCombobox selectItem(String item) {
        combobox.scrollIntoView(true);
        combobox.$x(".//input|.//button").scrollIntoView(false).execute(jsClick());
        SelenideElement element = combobox.$$x(".//lightning-base-combobox-item").find(exactText(item));
        element.scrollIntoView(true);
        element.execute(jsClick());
        return this;
    }

    public ILightingCombobox<T> verifyComboboxRedBorder() {
        verifyRedBorder(combobox.parent());
        return this;
    }

//    public ILightingCombobox<T> verifySelectedItem(String item) {
//        combobox.$x(".//input").should(visible).should(value(item));
//        return CaseIntakePageFactory.getLightingCombobox(this);
//    }

//    public ILightingCombobox<T> selectItem(int index) {
//        combobox.$x(".//input").click();
//        combobox.$$x(".//div//lightning-base-combobox-item")
//                .shouldHave(sizeGreaterThan(index).because("Items count of '" + name + "' combobox is less than provided index"))
//                .get(index).click();
//        return CaseIntakePageFactory.getLightingCombobox(this);
//    }

//    public ILightingCombobox<T> verifyErrorMessage(Condition condition) {
//        combobox.closest("lightning-timepicker").$x(".//div[@class='slds-form-element__help']").shouldBe(condition)
//                .shouldHave(exactText(COMPLETE_THIS_FIELD.getMessage()));
//        return CaseIntakePageFactory.getLightingCombobox(this);
//    }
}