package domain.web.pageobjects.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.ArrayList;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;

public class SearchPagesComponent {
    private final SelenideElement parent;
    private final By input = By.xpath(".//input[@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    private final By select = By.xpath(".//select[not(ancestor::div[contains(@class,'Hide')])]");
    private final By saveButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Search") + "']");
    private final By clearButton = By.xpath(".//button[@title='" + LocalizationUtils.translate("Clear") + "']");
    SelenideElement potentialDuplicatesParent = $("article." + SystemProperties.IN_PACKAGE + "DuplicateSearchResult");
    ElementsCollection potentialDuplicatesHeaderColumns = potentialDuplicatesParent.$$x(".//thead//tr//th[@scope=\"col\"]/div/*[1]/*[1]");
    SelenideElement potentialDuplicatesResultsParentGrid = $x("//article[contains(@class,'" + SystemProperties.IN_PACKAGE + "DuplicateSearchResult')]");


    public SearchPagesComponent(SelenideElement parent) {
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

    public void verifyThatDropdownContainsOption(String fieldname, String optionNane) {
        parent.$(fieldInputDropdown(fieldname))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER);
    }

    public void verifyDuplicateDropdownOptionCount(String fieldname, String optionNane, Integer count) {
        ElementsCollection optionCount = parent.$$x(".//div[@data-name='" + optionNane + "']//span[contains(@class,'slds-listbox__option')]");
        Assert.assertEquals(optionCount.size(), count);
    }

    public void selectCodeListOption(String optionNane) {
        parent.$(codeListDropdownOptions(optionNane))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER).click();
    }

    public void setValueToSelectField(String fieldLabel, String text) {
        parent.$(fieldParent(fieldLabel)).parent()
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(select)
                .selectOption(text);
    }

    private By sectionParent(String sectionName) {
        return By.xpath(".//div[contains(@class,'slds-section')][.//*[contains(text(),'" + sectionName + "')]]");
    }

    private final By fieldParent(String fieldLabel) {
        return By.xpath(".//*[./*[text()='" + LocalizationUtils.translate(fieldLabel) + "']]");
    }

    public void setValueToInputFieldAndPressEnter(String section, String fieldLabel, String text) {
        parent.$(sectionParent(LocalizationUtils.translate(section))).$(fieldParent(LocalizationUtils.translate(fieldLabel))).parent().shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .setValue("")
                .setValue(text)
                .pressEnter();
        Selenide.sleep(4000);
    }

    public void setValueToInputField(String section, String fieldLabel, String text) {
        parent.$(sectionParent(LocalizationUtils.translate(section))).$(fieldParent(LocalizationUtils.translate(fieldLabel))).parent().shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .setValue("")
                .sendKeys(text);
    }

    public void clearInputField(String section, String fieldLabel) {
        parent.$(sectionParent(LocalizationUtils.translate(section))).$(fieldParent(LocalizationUtils.translate(fieldLabel))).parent().shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(input).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(true)
                .clear();
        Selenide.sleep(4000);
    }

    private final By fieldDropdown(String fieldLabel) {
        return By.xpath(".//label[text()='" + fieldLabel + "']/..//select");
    }

    private final By fieldInputDropdown(String fieldLabel) {
        return By.xpath(".//label[text()='" + fieldLabel + "']/..//input");
    }

    private final By fieldDropdownOptions(String optionNane) {
        return By.xpath(".//select//option[text()='" + optionNane + "']");
    }

    private final By codeListDropdownOptions(String optionNane) {
        return By.xpath(".//div[@data-name='" + optionNane + "']//span[contains(@class,'slds-listbox__option')]");
    }

    public String getFieldInputText(String fieldLabel) {
        return parent.$(fieldParent(fieldLabel)).parent().$(input)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .getValue();
    }

    public void clickOnSearchButton() {
        parent.$(saveButton)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick())
                .shouldBe(Condition.disappear, TimeUtils.TIMEOUT_XXL);
    }

    public void clickOnClearButton() {
        parent.$(clearButton)
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL)
                .execute(jsClick())
                .shouldBe(Condition.disappear, TimeUtils.TIMEOUT_XXL);
    }

    public int getResultGridColumnIndex(String column) {
        ArrayList<String> values = new ArrayList<String>();
        int columnIndex;
        if (potentialDuplicatesHeaderColumns.isEmpty()) {
            clickOnSearchButton();
        }
        potentialDuplicatesHeaderColumns.get(1).scrollIntoView(true);
        for (SelenideElement headercol : potentialDuplicatesHeaderColumns) {
            values.add(headercol.getText());
        }
        columnIndex = values.indexOf(LocalizationUtils.translate(column)) + 1;
        return columnIndex;
    }

    public String getResultGridColumnValue(String caseNumber, String column) {
        SelenideElement cell = parent.$x(".//table//tr[@data-row-key-value = '" + caseNumber + "']//td[@data-label='" + column + "']");
        if (cell.exists()) {
            cell.scrollIntoView(INLINE_CENTER);
            JavaScriptFunction.scrollDown(200);
            return cell.getText();
        } else {
            return "";
        }
    }
}