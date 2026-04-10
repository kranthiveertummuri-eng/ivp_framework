package domain.web.pageobjects.components;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import data.sobjectfields.SObjectFields;
import org.openqa.selenium.support.ui.Select;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;
import static data.constans.UIStrings.PICKLIST_NONE;
import static utils.JavaScriptFunction.jsClick;

public class FullViewEditComponent {
    private final SelenideElement parent;
    private final By saveButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Save") + "']");
    private final By saveAndNewButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Save and New") + "']");
    private final By cancelButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Cancel") + "']");
    private final By closeThisWindowButton = By.xpath(".//button[@title='Close this window']");
    private final By input = By.xpath(".//input[@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By checkbox = By.xpath(".//input[@type='checkbox'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By select = By.xpath(".//select[not(ancestor::div[contains(@class,'Hide')])]");
    private final By optionExcludingNone = By.xpath(".//option[not(starts-with(text(), '--'))][not(ancestor::div[contains(@class,'Hide')])]");
    private final By textArea = By.xpath(".//textarea[not(ancestor::div[contains(@class,'Hide')])]");
    private final By button = By.xpath(".//button[not(ancestor::div[contains(@class,'Hide')])][not(ancestor::div[contains(@part,'help-text')])]//span");
    private final By moveSelectionToChosenButton = By.xpath(".//button[contains(@title, '" + UIStrings.MOVE_TO_CHOSEN + "')]");
    private final By errorMessage = By.xpath(".//*[@role='alert']");
    private final By fieldText = By.xpath(".//lightning-formatted-text[not(ancestor::div[contains(@class,'Hide')])]");

    private final By sectionBody = By.xpath(".//div[contains(@class, 'slds-card__body')]");

    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";
    private final SelenideElement encodedMessageForMedDraEncoding = $x("//section[@role='alertdialog']//li");
    private final SelenideElement encodedMessageForProductEncoding = $x("//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage')]");
    private final By translationButton = By.xpath(".//button[.//span[text()='翻訳オン']]");
    private final By multilingualFields = By.xpath(".//div[contains(@class, 'multilingualField')]//label[@class='slds-form-element__label' or @class='slds-form-element__label']");
    private final By fieldWarningMessage = By.xpath(".//ul[li][not(ancestor::div[contains(@class,'Hide')])]");
    private final By fieldHelpErrorMessage = By.xpath(".//div[contains(@id,'help')]");
    private final By disabled = By.xpath(".//*[contains(@class, 'disabled') or @disabled]");

    private final By input(SObjectFields field) {
        return By.xpath(".//*[@name='" + field.getName() + "'][not(ancestor::div[contains(@class,'Hide')])]");
    }

    private final By fieldParent(String fieldLabel) {
        return By.xpath(".//*[contains(@class, 'slds-form-element_stacked') or contains(@class, 'IVPBASECSRField') or contains(@class, 'customShow')][normalize-space(.//text())=\"" + LocalizationUtils.translate(fieldLabel) + "\"][not(ancestor::div[contains(@class,'Hide')])]");
    }

    private final By fieldParentNew(String fieldLabel) {
        return By.xpath(".//*[contains(@class, 'slds-form-element_stacked') or contains(@class, 'IVPBASECSRField') or contains(@class, 'customShow')][.//text()=\"" + LocalizationUtils.translate(fieldLabel) + "\" or normalize-space() =\"" + LocalizationUtils.translate(fieldLabel) + "\"][not(ancestor::div[contains(@class,'Hide')])]");
    }

    private final By sectionLabels(String sectionName) {
        return By.xpath(".//span[text()='" + sectionName + "']/ancestor::h3/parent::div //label[contains(@class,'label')]");
    }

    private final By fieldParentContains(String fieldLabel) {
        return By.xpath(".//*[contains(@class, 'slds-form-element_stacked') or contains(@class, 'IVPBASECSRField') or contains(@class, 'IVPBASENullFlavor')][.//text()[contains(., \"" + fieldLabel + "\")]]");
    }

    private final By fieldParentByPartialName(String fieldLabel) {
        return By.xpath(".//*[contains(@class, 'slds-form-element_stacked')][.//*[contains(text(), '" + fieldLabel + "')]]");
    }

    private By medDraFieldsInput(String fieldLabel) {
        return By.xpath(".//label[text() = '" + fieldLabel + "']//parent::div//input");
    }

    private final By comboBoxItem(String itemText) {
        return By.xpath(".//lightning-base-combobox-item//span[text()=\"" + itemText + "\"]");
    }
    private final By duelingListItem(String itemText) {
        return By.xpath(".//li[.//text() = '" + itemText + "']");
    }

    private By button(String buttonText) {
        return By.xpath(".//button[.//text()='" + buttonText + "']");
    }

    private By sectionParent(String sectionName) {
        return By.xpath(".//div[contains(@class,'slds-section')][.//*[contains(text(),'" + sectionName + "')]]");
    }

    public FullViewEditComponent(SelenideElement parent) {
        this.parent = parent;
    }

    public FullViewEditComponent(String sObjectName) {
        this.parent = Selenide.$x("//div[./article/div/p[contains(@id, '" + sObjectName + "')]]");
    }

    public void fillAndSelectInputField(String fieldLabel, String text) {
        if (text.isEmpty()) {
            parent.$(fieldParent(fieldLabel)).$(input)
                    .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .clear();
            return;
        }
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
        TimeUtils.waitABit();
        actions()
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ENTER)
                .build().perform();
    }

    public void fillAndSelectInputFieldWithSearchItem(String fieldLabel, String text) {
        if (text.isEmpty()) {
            parent.$(fieldParent(fieldLabel)).$(input)
                    .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .clear();
            return;
        }
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        actions()
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ENTER)
                .build().perform();
    }

    public void fillAndSelectInputField(SObjectFields field, String text) {
        fillAndSelectInputField(field.getLabel(), text);
    }

    public void setValueToInputField(String fieldLabel, String text) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
    }
    public void clearValueToInputField(String fieldLabel) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .clear();
    }


    public void setValueToInputField(SObjectFields field, String text) {
        parent.$(input(field)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
    }

    public void setValueToSelectField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(select)
                .selectOption(text);
    }

    public List<String> getSelectPicklistValues(String fieldLabel) {
        return  parent.$(fieldParent(fieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(select)
                .getOptions().stream().map(e -> e.getText()).filter(s-> !(s.equals(LocalizationUtils.translate(PICKLIST_NONE))))
                .collect(Collectors.toList());
    }

    public void setValueToCheckboxField(String fieldLabel, boolean isChecked) {
        SelenideElement checkboxElement = parent.$(fieldParentContains(fieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(checkbox);
        if (checkboxElement.isSelected() != isChecked) {
            checkboxElement.execute(jsClick());
        }
    }

    public void setValueToComboBoxField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel))
                .scrollIntoView(INLINE_CENTER)
                .$(button).shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());

        parent.$(fieldParent(fieldLabel)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(comboBoxItem(text))
                .execute(jsClick());
    }

    public void clickOnComboBoxField(String fieldLabel) {
        parent.$(fieldParent(fieldLabel))
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }

    public String getTextFromButtonField(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel))
                .$(button)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public String getFieldInputText(SObjectFields fieldLabel) {
        return parent.$(input(fieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public String getFieldInputText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public List<String> getLabelsFromSection(String section) {
        return parent.$$(sectionLabels(section))
                .stream()
                .map(se -> se.shouldBe(visible, Duration.ofSeconds(20)).getText())
                .collect(Collectors.toList());

    }

    public String getFieldMedDraText(String medDraFieldLabel) {
        return parent.$(medDraFieldsInput(medDraFieldLabel))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public String getFieldTextAreaText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(textArea)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public String getFieldTextMaxLength(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getAttribute("maxlength");

    }

    public String getTextFieldTextMaxLength(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(textArea)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getAttribute("maxlength");
    }

    public String getToolTipTextMessage(String label) {
        SelenideElement element;
        try {
            element = $x("//*[text()='" + label.trim() + "']/parent::* //button").shouldBe(exist, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        } catch (Throwable t) {
            element = $x("//*[normalize-space(text())='" + label.trim() + "']/parent::* //button").shouldBe(exist, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);

        }
        Selenide.executeJavaScript("arguments[0].focus();", element);
        TimeUtils.waitABit();
        Selenide.executeJavaScript("arguments[0].click();", element);
        TimeUtils.waitABit();
        return $x("//div[contains(@class,'tooltip fix')]//div").getText();
    }


    public String getFieldErrorMessage(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(errorMessage)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public boolean checkIfFieldIsEnabled(String fieldLabel) {
        return !parent.$(fieldParent(fieldLabel))
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(disabled)
                .exists();
    }

    public boolean checkIfFieldIsEnabledNew(String fieldLabel) {
        return !parent.$(fieldParentNew(fieldLabel))
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(disabled)
                .exists();

    }
    public boolean checkIfTextAreaFieldIsEnabled(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(textArea)
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .isEnabled();
    }

    public boolean checkIfTextAreaFieldIsDisabled(String fieldLabel) {
        return ! parent.$(fieldParent(fieldLabel)).$(textArea)
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .isEnabled();
    }

    public boolean isSaveButtonEnabled() {
        return parent.$(saveButton)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled)
                .isEnabled();
    }

    public void clickOnSaveButton() {
        Selenide.sleep(2000);
        parent.$(saveButton)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
        parent.$(saveButton)
                .shouldBe(Condition.disappear, TimeUtils.TIMEOUT_XXL);
    }

    public void clickSaveAndNew() {
        Selenide.sleep(2000);
        parent.$(saveAndNewButton)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public void clickOnSaveButtonToVerifyDVC() {
        parent.$(saveButton)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public void clickOnCancelButton() {
        parent.$(cancelButton)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick())
                .shouldBe(Condition.disappear, TimeUtils.TIMEOUT_XXL);
    }

    public void clickButton(String buttonText) {
        parent
                .$(button(LocalizationUtils.translate(buttonText))).shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public boolean checkIfButtonExists(String buttonText) {
        return parent
                .$(button(LocalizationUtils.translate(buttonText)))
                .exists();
    }

    public void clickOnCloseThisWindowButton() {
        parent.$(closeThisWindowButton)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }

    public String getFieldTextByPartialFieldName(String fieldLabel) {
        return parent.$(fieldParentByPartialName(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public void setValueToInputByPartialFieldName(String fieldLabel, String text) {
        Selenide.sleep(2000);
        parent.$(fieldParentByPartialName(fieldLabel)).$(input)
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text)
                .pressTab();
    }


    public void setValueToInputFieldAndPressEnter(String fieldLabel, String text) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text)
                .pressEnter();
        Selenide.sleep(4000);
    }

    public void setValueToInputFieldAndPressEnter(SObjectFields field, String text) {
        parent.$(input(field)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text)
                .pressEnter();
    }

    public boolean checkIfFieldExists(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel))
                .scrollIntoView(INLINE_CENTER)
                .exists();
    }

    public boolean checkIfFieldIsVisible(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .is(visible);
    }

    public boolean checkIfEncodedSuccessfullyMessageExist() {
        return encodedMessageForMedDraEncoding
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .shouldHave(exactText(LocalizationUtils.translate(UIStrings.ENCODED_SUCCESSFULLY)))
                .exists();
    }

    public boolean checkIfMedDraEncodedFailureMessageExist() {
        return encodedMessageForMedDraEncoding
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(exactText(LocalizationUtils.translate(UIStrings.NO_MATCH_FOUND_TO_ENCODE)))
                .exists();
    }

    public boolean checkIfProductEncodedSuccessfullyMessageExist() {
        return encodedMessageForProductEncoding
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(exactText(LocalizationUtils.translate(UIStrings.THE_PRODUCT_HAS_BEEN_ENCODED_SUCCESSFULLY)))
                .exists();
    }

    public void setValueToTextAreaField(String fieldLabel, String text) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(textArea).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text);
    }

    public void setValueToTextAreaFieldAndPressEnter(String fieldLabel, String text) {
        parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(textArea).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text)
                .pressEnter();
    }
    public void setValuesToChosenInDuelingList(String fieldLabel, List<String> values) {
        for (String value : values) {
            parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .scrollIntoView(INLINE_CENTER)
                    .$(duelingListItem(value))
                    .click();
            parent.$(fieldParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .$(moveSelectionToChosenButton)
                    .execute(jsClick());
        }
    }

    public List<String> getPickListValues(String fieldLabel) {

        SelenideElement pickListDropDownButton = parent.$(fieldParent(fieldLabel))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(visible).$(button);
        pickListDropDownButton.execute(jsClick());
        Selenide.sleep(2500);
        //$x("//*[text()='"+fieldLabel+"']/parent::* //button[contains(@id,'button')]")
        //.shouldBe(visible,TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER).click(ClickOptions.usingJavaScript());

        List<String> pickListValues = $$x("//*[text()='" + fieldLabel + "']/parent::* //lightning-base-combobox-item //span[@title!='"+LocalizationUtils.translate(PICKLIST_NONE)+"']")
                .stream().map(e -> e.getAttribute("textContent")).collect(Collectors.toList());

        return pickListValues;
    }


    public List<String> getComboListValue(String fieldLabel) {
        SelenideElement field = $x("//*[text()='" + fieldLabel + "']/parent::* //input")
                .shouldBe(Condition.visible, Duration.ofSeconds(25))
                .scrollIntoView(INLINE_CENTER);
        Selenide.executeJavaScript("arguments[0].focus();", field);
        Selenide.executeJavaScript("arguments[0].click();", field);

        List<String> comboListValues = $$x("//*[text()='" + fieldLabel + "']/ancestor::div[@role='combobox']/div[@role='listbox'] //span")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        return comboListValues;


    }

    public boolean checkIfSectionIsPresent(String sectionName) {
        return parent.$(sectionBody).$(sectionParent(sectionName))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .exists();
    }

    public void clickOnTranslationButton() {
        parent.$$(translationButton)
                .last()
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_L)
                .click(ClickOptions.usingJavaScript());
    }

    public boolean isTranslationButtonOn() {
        return parent.$$(translationButton).last().getWrappedElement().getAttribute("class").contains("slds-is-selected");
    }

    public List<String> getMultilingualFields() {
        return parent.$$(multilingualFields).texts();
    }

    public String getFieldWarningMessage(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(fieldWarningMessage)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    } public String getFieldHelpErrorMessage(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(fieldHelpErrorMessage)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public void turnNFToggleOn(String label) {
        parent.$x(".//div[contains(@class, 'IVPBASENullFlavor') or @role = 'combobox' or contains(@class,'IVPBASEPartialDate')][.//text() = '" + label + "']//input[@type = 'checkbox']")
                .shouldBe(visible,TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public String getFieldTextInputMode(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getAttribute("inputmode");
    }

    public String getToolTipFirstTextMessage(String label) {
        SelenideElement element;
        try {
            element = $$x("//*[text()='" + label.trim() + "']/parent::* //button").first().shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        } catch (Throwable t) {
            element = $$x("//*[normalize-space(text())='" + label.trim() + "']/parent::* //button").first().shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        }
        Selenide.executeJavaScript("arguments[0].focus();", element);
        TimeUtils.waitABit();
        element.click(ClickOptions.usingJavaScript());
        return $$x("//div[contains(@class,'tooltip fix')]//div").texts().get(0);
    }

    public List<String> getSelectFieldOptionsExcludingNone(String fieldLabel) {
        parent.$(fieldParent(fieldLabel))
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
        return parent.$(fieldParent(fieldLabel))
                .$$(optionExcludingNone)
                .shouldBe(CollectionCondition.sizeGreaterThan(0))
                .texts();
    }


    public String getFormattedTextAreaText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).$(fieldText)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public void fillAndSelectInputFieldWithSearchItemNew(String fieldLabel, String text) {
        if (text.isEmpty()) {
            parent.$(fieldParentNew(fieldLabel)).$(input)
                    .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .clear();
            return;
        }
        parent.$(fieldParentNew(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        actions()
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ENTER)
                .build().perform();
    }

    public void setValueToComboBoxFieldNew(String fieldLabel, String text) {
        parent.$(fieldParentNew(fieldLabel))
                .scrollIntoView(INLINE_CENTER)
                .$(button).shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());

        parent.$(fieldParentNew(fieldLabel)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(comboBoxItem(text))
                .execute(jsClick());
    }

}
