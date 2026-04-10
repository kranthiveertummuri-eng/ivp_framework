package domain.web.pageobjects.components.grid;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.List;

public interface IGrid {
    void waitForGridContent();

    void waitForGrid();

    void verifyColumns(List<String> columns);

    void verifyColumnsMissing(List<String> columns);

    void verifyIsColumnExist(String column, Boolean state);

    void verifyRowCount(int expectedCount);

    void verifyAllRows(List<Row> rows);

    void verifyRowPresent(Row row);

    void verifyRowMissing(Row row);

    void jsClickOnElementInRow(Row row, GridLocator locatorToClick);

    void clickOnElementInRow(Row row, GridLocator locatorToClick);

    void clickOnCell(Row row, String columnToClick, GridLocator locatorToClick);

    void selectItem(GridLocator locatorToclick, GridLocator locatorToSelect, String status);

    void jsClickOnCell(Row row, String columnToClick, String elementLocator);

    void jsClickOnCellWithXPath(Row row, By gridParent, String cellContentXpath);

    SelenideElement getCellElement(Row row, String columnToClick, String cellLocator);

    SelenideElement getElementInRow(Row row, String rowElementXpath);

    SelenideElement getCellElement(Row row, String columnToClick);

    boolean isRowPresent(Row row);
    public Boolean isTableEmpty();

    SelenideElement getGridLocator();

    String getTextFromCellElement(Row row, String columnToClick);

    void jsClickOnCellWithXPath(Row row, int rowIndex, By gridParent, String cellContentXpath);
    void verifyRedatcedRowPresent(Row row);
}
