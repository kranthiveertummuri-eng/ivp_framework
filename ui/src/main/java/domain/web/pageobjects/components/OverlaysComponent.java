package domain.web.pageobjects.components;

import com.codeborne.selenide.*;
import data.SystemProperties;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.actions;
import static utils.JavaScriptFunction.jsClick;

public class OverlaysComponent {
    private final SelenideElement parent;
    private final By input = By.xpath(".//input[@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By textArea = By.xpath(".//textarea[not(ancestor::div[contains(@class,'Hide')])]");
    private final By radioInput = By.xpath(".//input[@type='radio'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By radioButton = By.xpath(".//span[@class='slds-radio']//label[not(ancestor::div[contains(@class,'Hide')])]");
    private final By checkBox = By.xpath(".//span[@class='slds-checkbox']//label[not(ancestor::div[contains(@class,'Hide')])]");
    private final By select = By.xpath(".//select[@class='slds-select'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By button = By.xpath(".//button[contains(@class, 'slds-combobox__input')][not(ancestor::div[contains(@class,'Hide')])]");
    private final By comboBox = By.xpath(".//lightning-base-combobox-item[@role = 'option']");
    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";
    private final By gridColumnHeaderItem = By.xpath(".//span[@class='slds-truncate']");
    private final By fieldLabel = By.xpath(".//p[@class='bold-card']");
    private final By gridHeaderRow = By.xpath(".//table//thead//tr");
    private final By messageContent = By.xpath(".//*[contains(@class, 'IVPBASEMessageOverlayContent')]");
    private final By closeThisWindowButton = By.xpath(".//button[@title='Close this window']");


    public OverlaysComponent(SelenideElement parent) {
        this.parent = parent;
    }

    private By fieldParent(String fieldLabel) {
        return By.xpath(".//lightning-input[contains(@class, 'slds-form-element')][.//label[text()='" + fieldLabel + "']]");
    }

    private By textareaParent(String fieldLabel) {
        return By.xpath(".//lightning-textarea[contains(@class, 'slds-form-element')][.//text()='" + fieldLabel + "']");
    }
    private By dropDownParent(String fieldLabel) {
        return By.xpath(".//div[label[contains(@class, 'slds-form-element')][.//text()='" + fieldLabel + "']]");
    }
    private By gridRowThatContainsText(String textInCell) {
        return By.xpath(".//tbody//tr[.//*[contains(text(),'" + textInCell + "')]]");
    }
    private By gridRowThatContainsColumnText(String columnLabel, String textInCell) {
        return By.xpath(".//tbody//tr[(.//th[@data-label='" + columnLabel + "'] | .//td[@data-label='" + columnLabel + "'])//*[contains(text(),'" + textInCell + "')]]");
    }

    private By gridRowWithExactColumnText(String columnLabel, String textInCell) {
        return By.xpath(".//tbody//tr[(.//th[@data-label='" + columnLabel + "'] | .//td[@data-label='" + columnLabel + "'])//*[text()='" + textInCell + "']]");
    }
    private By columnCells(String columnName) {
        return By.xpath(".//*[@data-label='"+columnName+"']//lightning-base-formatted-text");
    }

    private By sectionExpandButton(String sectionLabel) {
        return By.xpath(".//button[@aria-expanded][.//text()='" + sectionLabel + "']");
    }

    private By button(String buttonText) {
        return By.xpath(".//button[.//text()='" + buttonText + "']");
    }
    private By icon(String iconTitle) {
        return By.xpath(".//button[.//@title='" + iconTitle + "']");
    }
    private By rowWithRadioButton(String value) {
        return By.xpath(".//span[.//text() = '" + value + "'][@class='slds-radio']");
    }
    private By headerWithText(String value) {
        return By.xpath(".//h1[.//text() = '" + value + "']");
    }

    private By labelText(String labelText) {
        return By.xpath(".//*[contains(@class,'"+SystemProperties.NAMESPACE_CORE+"ReporterResultPanel "+SystemProperties.NAMESPACE_CORE+"ReporterBrowser')]//thead//div[text()='"+labelText+"']");
    }
    private By option(String optionText) {
        return By.xpath(".//li[.//text() = '" + optionText + "']");
    }
    private By firstGridRow() {
        return By.xpath(".//tbody//tr");
    }

    private By removeButton(String value) {
        return By.xpath(".//*[@title='Remove "+value+"' or @data-value='"+value+"']");
    }

    public void setValueToInputField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .sendKeys(text);
    }
    public void setValueToTextAreaField(String fieldLabel, String text) {
        parent.$(textareaParent(LocalizationUtils.translate(fieldLabel))).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(textArea).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(text);
    }
    public void setValueToSelectField(String fieldLabel, String text) {
        parent.$(dropDownParent(fieldLabel)).$(select)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .selectOptionContainingText(text);
    }

    public void setExactValueToSelectField(String fieldLabel, String text) {
        parent.$(dropDownParent(fieldLabel)).$(select)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .selectOption(text);
    }
    public void fillAndSelectInputField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .setValue("")
                .sendKeys(text);
        TimeUtils.waitABit();
        actions()
                .sendKeys(Keys.ARROW_DOWN)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys(Keys.ENTER)
                .build().perform();
    }
    public void fillAndSelectByClickingInputField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .setValue("")
                .sendKeys(text);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        parent.$(option(text))
                .click();
    }

    public boolean checkIfGridContainsColumnsInCertainOrder(List<String> listOfColumns) {

        return getListOfGridColumns().equals(listOfColumns);
    }

    public List<String> getListOfGridColumns() {
        ElementsCollection existingList = parent
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(gridColumnHeaderItem);
        existingList.first().shouldBe(visible)
                .scrollIntoView("{block: 'center', inline: 'nearest'}");
        return existingList.texts();
    }

    public void clearFieldInput(String fieldLabel) {
        parent.$(fieldParent(fieldLabel)).$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .clear();
    }
    public void selectRadioButtonByColumnAndValue(String column, String cellValue) {
        parent
                .$(gridRowWithExactColumnText(column, cellValue))
                .$(radioButton).shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }

    public boolean checkIfRowWithColumnTextExists(String column, String cellValue) {
        return parent
                .$(gridRowThatContainsColumnText(column, cellValue))
                .scrollIntoView(INLINE_CENTER)
                .exists();
    }
    public List<String> getListOfColumnValues(String columnName) {
        TimeUtils.tryWaitUntil(() -> parent.$$(columnCells(columnName)).size() > 0);
        return parent.$$(columnCells(columnName))
                .texts();
    }

    public void expandSection(String sectionLabel) {
        TimeUtils.tryWaitUntil(() -> parent.$$(sectionExpandButton(sectionLabel)).size() > 0);
        parent
                .$(sectionExpandButton(sectionLabel)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }
    public boolean checkIfButtonExists(String buttonText) {
        return parent
                .$(button(LocalizationUtils.translate(buttonText)))
                .exists();
    }
    public boolean checkIfButtonIsEnabled(String buttonText) {
        return parent
                .$(button(LocalizationUtils.translate(buttonText)))
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .isEnabled();
    }

    public void clickButton(String buttonText) {
        parent
                .$(button(buttonText)).shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }
    public void clickIcon(String iconTitle) {
        parent
                .$(icon(iconTitle)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .click();
    }
    public int getCountOfRowsInGrid() {
        parent
                .$(gridRowThatContainsText(""))
                .scrollIntoView(INLINE_CENTER);
        return parent
                .$$(gridRowThatContainsText("")).size();
    }

    public String getLabelNameOfRowsInGrid(String labelName) {
        String labelname=parent
                .$(labelText(labelName))
                .scrollIntoView(INLINE_CENTER).getText();
        return labelname;
    }

    public void setValueToInputFieldAndPressTab(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .setValue("")
                .setValue(text)
                .sendKeys(Keys.TAB);
        Selenide.sleep(4000);
    }

    public String getInputFieldValue(String labelName) {
        return parent
                .$(fieldParent(labelName))
                .$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }
    public String getComboboxFieldValue(String labelName) {
        return parent
                .$(dropDownParent(labelName))
                .$(button)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getText();
    }

    public boolean checkIfInputFieldIsEnabled(String labelName) {
        return parent
                .$(fieldParent(labelName))
                .$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .isEnabled();
    }
    public boolean checkIfTextAreaFieldIsEnabled(String labelName) {
        return parent
                .$(textareaParent(labelName))
                .$(textArea)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .isEnabled();
    }
    public boolean checkIfIFieldIsPresent(String labelName) {
        return parent
                .$(fieldParent(labelName))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .exists();
    }
    public void scrollToResultTableHeaderRow() {
        parent.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridHeaderRow).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER);
    }
    public void selectFirstFoundRadioButtonInTable() {
        parent
                .$(firstGridRow())
                .$(radioButton).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .click(ClickOptions.usingJavaScript());
    }
    public void selectCheckBoxByColumnAndValue(String column, String cellValue) {
        parent
                .$(gridRowWithExactColumnText(column, cellValue))
                .$(checkBox).shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
    }
    public boolean checkIfCheckBoxWithColumnAndValueSelected(String column, String cellValue) {
        return parent
                .$(gridRowWithExactColumnText(column, cellValue))
                .$(radioInput).shouldBe(selected, TimeUtils.TIMEOUT_XL)
                .isSelected();
    }
    public List<String> getListOfFieldLabelsUnderParentElement() {
        parent.scrollIntoView(INLINE_CENTER);
        return parent
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(fieldLabel)
                .texts();
    }

    public void selectComboboxField(String fieldLabel, String optionNane) {
        parent.$(dropDownParent(fieldLabel)).$(button)
                .execute(jsClick());
        parent.$(fieldDropdownOptions(optionNane))
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }

    private final By fieldDropdownOptions(String optionNane) {
        return By.xpath(".//lightning-base-combobox-item[@role = 'option']//span[@title='"+optionNane+"']");
    }
    public String getDialogMessage() {
        return parent
                .$(messageContent).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .getText();
    }
    public void clickOnCloseThisWindowButton() {
        parent.$(closeThisWindowButton)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }
    public void selectRadioButton(String value) {
        parent.$(rowWithRadioButton(value)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(radioInput).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .click(ClickOptions.usingJavaScript());
    }
    public boolean checkIfOverlayHeaderIsDisplayed(String header) {
        return parent.$(headerWithText(header))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .isDisplayed();
    }

    public void deSelectInputValue(String text) {
        parent.$(removeButton(text))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_L)
                .scrollIntoView(INLINE_CENTER)
                .click();
          }
}