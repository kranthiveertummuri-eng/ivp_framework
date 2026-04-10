package domain.web.pageobjects.components;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import org.openqa.selenium.By;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.*;
import static utils.TimeUtils.waitABit;

public class GridComponent {
    private final SelenideElement parent;
    private By newButton = By.xpath(".//button[contains(@title, '" + LocalizationUtils.translate("New") + "') or contains(@title,'New')]");
    private By reorderButton = By.xpath(".//button[text()='" + UIStrings.REORDER + "']");
    private By expandButton = By.xpath(".//button[contains(@class, 'title-action')]");
    private By rowViewButton = By.xpath(".//button[@name='view']");
    private By rowEditButton = By.xpath(".//button[@name='edit']");
    private By rowDeleteButton = By.xpath(".//button[@name='delete']");
    private By rowEncodedCell = By.xpath(".//td[contains(@class, 'product_encoded')] | .//*[text() = 'product_partially_encoded']");
    private By rowEncodingAwaitingCell = By.xpath(".//td[contains(@class, 'product_awaiting')]");
    private By gridColumnHeaderItem = By.xpath(".//a//span[@class='slds-truncate']");
    private By viewAllButton = By.xpath(".//button[@title='View All']");
    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";

    private By gridParent(String gridHeader) {
        return By.xpath(".//span[contains(@data-aura-class, 'CSR_Grid')][.//header[.//text() = \"" + gridHeader + "\"]]");
    }

    private By gridCellViewButton(String buttonText) {
        return By.xpath(".//button[@name='view' or contains(@name,'show')][contains(text(), \"" + buttonText + "\")]");
    }
    private By gridHyperlinkWithExactTextInRow(String exactText) {
        return By.xpath(".//button[@name='view'][.//ancestor::tr[.//text()='" + exactText + "']]");
    }

    private By gridRowThatContainsText(String textInRow) {
        return By.xpath(".//tbody//tr//*[contains(text(),\"" + textInRow + "\")]/ancestor::tr");
    }

    private By gridRowWithExactText(String textInRow) {
        return By.xpath(".//tbody//tr[.//*[text()=\"" + textInRow + "\"]]");
    }

    private By gridRowCellForColumn(String columnName) {
        return By.xpath(".//td[@role='gridcell'][@data-label=\"" + columnName + "\"]  | th[@data-label=\"" + columnName + "\"]");
    }

    private By gridRowCellForColumnNew(String columnName) {
        return By.xpath(".//*[@data-label=\"" + columnName + "\"] [@aria-readonly='true']");
    }

    private By gridRowCellForPartialColumnName(String columnName) {
        return By.xpath(".//td[@role='gridcell'][contains(@data-label,'" + columnName + "')]");
    }

    private By gridColumnCells(String columnName) {
        return By.xpath(".//div[contains(@class,'slds-section')]//*[@data-label='" + columnName + "']//button");
    }
    private By gridColumnCellsByColumnName(String columnName) {
        return By.xpath(".//div[contains(@class,'slds-section')]//*[@data-label='" + columnName + "']//lightning-base-formatted-text");
    }

    private By gridParentNew(String gridHeader) {
        return By.xpath(".//span[contains(text(),'"+gridHeader +"')]/ancestor::section[1]");
    }

    public GridComponent(SelenideElement parent) {
        this.parent = parent;
    }
    public GridComponent(String sObjectName) {
        this.parent = Selenide.$x("//div[./article/div/p[contains(@id, '" + sObjectName + "')]]");
    }

    public void expandGrid(String gridHeader) {

        SelenideElement expandButton = parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(this.expandButton).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER);
        if (expandButton.getAttribute("aria-expanded").equalsIgnoreCase("false")) {
            expandButton.execute(jsClick());
        }

    }

    public void clickNewButtonOnGrid(String gridHeader) {
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .$(newButton).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .execute(jsClick());
        JavaScriptFunction.waitForHTML(); waitABit();

    }
    public boolean checkIfNewButtonIsDisplayed(String gridHeader) {
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .$(newButton).isDisplayed();
    }
    public boolean checkIfReorderButtonIsDisplayed(String gridHeader) {
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .$(reorderButton).isDisplayed();
    }

    public boolean checkIfGridIsDisplayed(String gridHeader) {
        return parent
                .$(gridParent(gridHeader))
                .isDisplayed();
    }

    public void clickOnCellButtonThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(exist, TimeUtils.TIMEOUT_XXL)
                .$(gridCellViewButton(cellText)).shouldBe(visible, TimeUtils.TIMEOUT_XXL)
                .execute(jsClick());
        JavaScriptFunction.waitForHTML(); waitABit();
    }

    public void clickOnViewButtonInRowThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(rowViewButton)
                .scrollIntoView(true)
                .execute(jsClick());
    }
    public void clickOnHyperlinkByCellWithExactText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .$(gridHyperlinkWithExactTextInRow(cellText)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());    }

    public void clickOnTaskButtonThatContainsText(String taskSubject) {
        parent.$x(".//a[text()='"+taskSubject+"']").scrollIntoView(true)
                .execute(jsClick());
    }

    public void clickOnEditButtonInRowThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(rowEditButton)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }
    public boolean checkIfEditButtonIsEnabledInRowThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$(rowEditButton).scrollIntoView(INLINE_CENTER)
                .isEnabled();
    }

    public void clickOnDeleteButtonInRowThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(rowDeleteButton)
                .scrollIntoView(INLINE_CENTER)
                .execute(jsClick());
    }
    public void clickOnDeleteButtonInRowThatContainsCellWithExactText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowWithExactText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(rowDeleteButton)
                .execute(jsClick());
    }

    public boolean checkIfDeleteButtonIsEnabledInRowThatContainsText(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$(rowDeleteButton).scrollIntoView(INLINE_CENTER)
                .isEnabled();
    }

    public boolean checkIfRowWithTextHasEncodedCell(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView("{block: 'center', inline: 'nearest'}")
                .$(rowEncodedCell).exists();
    }
    public boolean checkIfRowWithTextHasEncodingAwaitingCell(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(cellText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView("{block: 'center', inline: 'nearest'}")
                .$(rowEncodingAwaitingCell).exists();
    }

    public String getCellText(String gridHeader, String rowText, String column) {
        expandGrid(gridHeader);
        SelenideElement sel = $("");
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(rowText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(gridRowCellForColumn(column))
                .getText();
    }

    public String getCellTextByPartialColumnName(String gridHeader, String rowText, String column) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(rowText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(gridRowCellForPartialColumnName(column))
                .getText();
    }

    public boolean checkIfRowWithTextExists(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER)
                .$(gridRowThatContainsText(cellText)).exists();
    }

    public boolean checkIfRowWithTwoTextFieldsExists(String gridHeader, String cellText, String otherCellText) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER)
                .$$(gridRowThatContainsText(cellText))
                .stream().anyMatch(el -> el.$(gridRowThatContainsText(otherCellText)).exists());
    }

    public boolean checkIfRowWithExactTextExists(String gridHeader, String cellText) {
        expandGrid(gridHeader);
        JavaScriptFunction.waitForHTML();
        waitForSpinner();
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .$(gridRowWithExactText(cellText)).exists();
    }
    public int getRowsCount(String gridHeader) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL)
                .scrollIntoView(INLINE_CENTER)
                .$$(gridRowThatContainsText(""))
                .size();
    }

    public boolean checkIfGridContainsColumnsInCertainOrder(String gridHeader, List listOfColumns) {
        waitForHTML();
        expandGrid(gridHeader);
        ElementsCollection existingList = parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(gridColumnHeaderItem);
        existingList.last().shouldBe(visible).scrollIntoView(INLINE_CENTER);
        return existingList.texts().equals(listOfColumns);
    }

    public List<String> getListOfGridColumnValues(String columnName) {
        TimeUtils.tryWaitUntil(() -> parent.$$(gridColumnCells(columnName)).size() > 0);
        return parent.$$(gridColumnCells(columnName))
                .texts();
    }
    public List<String> getListOfGridColumnValues(String gridHeader, String columnName) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER);
        return getListOfGridColumnValues(columnName);
    }
    public List<String> getListOfGridValuesByColumn(String gridHeader, String columnName) {
        expandGrid(gridHeader);
        parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER);
        TimeUtils.tryWaitUntil(() -> parent.$$(gridColumnCellsByColumnName(columnName)).size() > 0);
        return parent.$$(gridColumnCellsByColumnName(columnName))
                .texts();
    }
    public boolean checkIfViewAllButtonExists(String gridHeader) {
        expandGrid(gridHeader);
        return parent
                .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(viewAllButton).exists();
    }

    public void clickViewAllButtonOnExpandedGrid(String gridHeader) {
        if (checkIfViewAllButtonExists(gridHeader) == true) {
            parent
                    .$(gridParent(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                    .$(viewAllButton)
                    .scrollIntoView(INLINE_CENTER)
                    .execute(jsClick());
        }
    }
    public List<String> getListOfGridColumns(String gridHeader) {
        expandGrid(gridHeader);
        return parent.$(gridParent(gridHeader))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(gridColumnHeaderItem).texts();
    }

    public boolean checkGridContainsColumnsInCertainOrderNew(String gridHeader, List listOfColumns) {
        ElementsCollection existingList = parent
                .$(gridParentNew(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(gridColumnHeaderItem);
        existingList.last().shouldBe(visible).scrollIntoView(INLINE_CENTER);
        return existingList.texts().equals(listOfColumns);
    }

    public String getCellTextNew(String gridHeader, String rowText, String column) {
        return parent
                .$(gridParentNew(gridHeader)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$(gridRowThatContainsText(rowText)).shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .$(gridRowCellForColumnNew(column))
                .getText();
    }

}
