package domain.web.pageobjects.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import org.openqa.selenium.By;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.visible;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;

public class SubmissionsSearchComponent {
    private final SelenideElement parent;
    private final By input = By.xpath(".//input[@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By select = By.xpath(".//select[not(ancestor::div[contains(@class,'Hide')])]");
    private final By searchButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Search") + "']");

    private By button(String text) {
        return By.xpath(".//button[text()='" + text + "']");
    }


    public SubmissionsSearchComponent(SelenideElement parent) {
        this.parent = parent;
    }

    public void verifyThatDropdownContainsOptionAndSelect(String fieldname, String optionNane) {
        parent.$(fieldDropdown(fieldname))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .click();
        parent.$(fieldDropdownOptions(optionNane))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true).click();
    }

    public void setValueToSelectField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(select)
                .selectOption(text);
    }

    private By sectionParent(String sectionName) {
        return By.xpath(".//div[contains(@class,'slds-section')][.//*[contains(text(),'" + sectionName + "')]]");
    }

    private final By fieldParent(String fieldLabel) {
        return By.xpath(".//*[./label[text()='" + LocalizationUtils.translate(fieldLabel) + "']]");
    }

    private final By fieldDropdown(String fieldLabel) {
        return By.xpath(".//label[text()='" + fieldLabel + "']/..//select");
    }

    private final By fieldDropdownOptions(String optionNane) {
        return By.xpath(".//select//option[text()='" + optionNane + "']");
    }

    public String getFieldInputText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).parent().$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public void setValueToInputField(String fieldLabel, String text) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).parent().shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .setValue("")
                .setValue(text);
    }

    public void clickOnSearchButton() {
        parent.$(button(Button.SEARCH.getName()))
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public void clickOnClearButton() {
        parent.$(button(Button.CLEAR.getName()))
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public boolean isButtonVisible(String text) {
        return parent.$(button(Button.SEARCH.getName())).isDisplayed();
    }
    public void clickButton(String text) {
        parent.$(button(text)).execute(jsClick());
    }

}