package domain.web.pageobjects.components.grid;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.assertj.core.api.Assertions;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static java.time.Duration.ofSeconds;
import static org.assertj.core.api.Assertions.assertThat;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;

public class Grid implements IGrid {
    private final String parentCss, columnCss, rowCss, cellCss;
    private final int startCounter;
    private By parent;

    public Grid(IGridConfiguration configuration, By parent) {
        this.parentCss = new GridLocator(By.cssSelector(new GridLocator(parent).getLocator() + " " + configuration.getParentLocator().getLocator())).getLocator();
        this.columnCss = configuration.getColumnLocator().getLocator();
        this.rowCss = configuration.getRowsLocator().getLocator();
        this.cellCss = configuration.getCellsLocator().getLocator();
        this.startCounter = configuration.getStartColIndex();
        this.parent = parent;
    }

    public Grid(IGridConfiguration configuration) {
        this.parentCss = configuration.getParentLocator().getLocator();
        this.columnCss = configuration.getColumnLocator().getLocator();
        this.rowCss = configuration.getRowsLocator().getLocator();
        this.cellCss = configuration.getCellsLocator().getLocator();
        this.startCounter = configuration.getStartColIndex();
        this.parent = parent;
    }

    @Override
    public void waitForGridContent() {
        $(parent).shouldBe(visible, ofSeconds(150));
    }

    @Override
    public SelenideElement getGridLocator() {
        return $(parentCss);
    }

    @Override
    public void waitForGrid() {
        $(parentCss).$$(rowCss).shouldHave(CollectionCondition.sizeGreaterThan(0));
    }

    @Override
    public void verifyColumns(List<String> columns) {
        waitForHTML();
        List<String> actualCols=new ArrayList<String>();
        Elements columnNames = getGridParent().select(columnCss);
        for (int i = 0; i < columnNames.size(); i++) {
            actualCols.add(columnNames.get(i).attributes().get("title"));
        }
        Assert.assertTrue(new HashSet<>(actualCols).containsAll(columns), "Columns " + actualCols + " are not displayed on UI.");
    }

    @Override
    public void verifyIsColumnExist(String column, Boolean state) {
        WaitUtils.until(() -> {
                    List<String> actualCols = getGridParent().select(columnCss).stream()
                            .map(Element::text).collect(Collectors.toList());
                    if (state) {
                        assertThat(actualCols)
                                .describedAs("Columns should be present in table")
                                .contains(column);
                    } else {
                        assertThat(actualCols)
                                .describedAs("Columns should not be present in table")
                                .doesNotContain(column);
                    }
                }
        );
    }

    @Override
    public void verifyColumnsMissing(List<String> columns) {
        WaitUtils.until(() -> {
                    List<String> actualCols = getGridParent().select(columnCss).stream()
                            .map(Element::text).collect(Collectors.toList());
                    columns.forEach(column -> assertThat(actualCols)
                            .describedAs("Column should not be present: " + column)
                            .doesNotContain(column));
                }
        );
    }

    @Override
    public void verifyRowCount(int expectedCount) {
        WaitUtils.until(() -> {
                    Elements rows = getGridParent().select(rowCss);
                    assertThat(rows)
                            .describedAs("Size of actual rows are not equal to size of expected")
                            .hasSize(expectedCount);
                }
        );
    }

    @Override
    public void verifyAllRows(List<Row> expectedRows) {
        verifyRowCount(expectedRows.size());
        WaitUtils.until(() -> {
                    Elements rows = getGridParent().select(rowCss);
                    List<Row> backedExpectedRows = new ArrayList<>(expectedRows);
                    for (int i = 0; i < rows.size(); i++) {
                        boolean result = isActualRowExistsAmongExpected(rows.get(i), backedExpectedRows);
                        assertThat(result)
                                .describedAs("Actual row doesn't exist among expected\n" +
                                        "Actual row: " + rows.get(i) + "\nExpected rows: " + expectedRows)
                                .isTrue();
                    }
                    assertThat(backedExpectedRows)
                            .describedAs("List of expected rows is not empty after checking it with actual rows")
                            .hasSize(0);
                }
        );
    }

    private boolean isActualRowExistsAmongExpected(Element actualRow, List<Row> expectedRows) {
        Elements targetActualCells = actualRow.select(cellCss);
        for (int i = 0; i < expectedRows.size(); i++) {
            List<Cell> cells = expectedRows.get(i).getCells();
            for (int j = 0; j < cells.size(); j++) {
                int columnIndex = getColumnIndex(cells.get(j).getColumnName());
                Element cell;
                try {
                    cell = targetActualCells.get(startCounter + columnIndex);
                } catch (IndexOutOfBoundsException e) {
                    throw new IndexOutOfBoundsException("Couldn't find cell on '" + (startCounter + columnIndex) + "' index");
                }
                if (!isCellPresent(cell, cells.get(j))) {
                    break;
                }
                if (j == cells.size() - 1) {
                    /**
                     * Removing the element from the list of expected rows means that the actual row is equal to the current
                     * row from the list of expected so it should not appear in the next iteration.
                     * */
                    expectedRows.remove(expectedRows.get(i));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void verifyRowPresent(Row row) {
        WaitUtils.until(() ->
                assertThat(getRow(row))
                        .describedAs("Couldn't find row: " + row)
                        .isNotNull()
        );
    }

    @Override
    public void verifyRowMissing(Row row) {
        WaitUtils.until(() ->
                assertThat(getRow(row))
                        .describedAs("Row is present but shouldn't be: " + row)
                        .isNull()
        );
    }
    @Override
    public void verifyRedatcedRowPresent(Row row) {
        WaitUtils.until(() ->
                assertThat(getRedactedRow(row))
                        .describedAs("Couldn't find row: " + row)
                        .isNotNull()
        );
    }

    @Override
    public void jsClickOnElementInRow(Row row, GridLocator locatorToClick) {
        WaitUtils.until(() -> {
            Element row1 = getRow(row);
            assertThat(row1)
                    .describedAs("Couldn't find row: " + row)
                    .isNotNull();
            $(getClippedLocator(row1.cssSelector())).$(locatorToClick.getLocator()).scrollIntoView(false).execute(jsClick());
        });
    }
    @Override
    public void clickOnElementInRow(Row row, GridLocator locatorToClick) {
        WaitUtils.until(() -> {
            Element row1 = getRow(row);
            assertThat(row1)
                    .describedAs("Couldn't find row: " + row)
                    .isNotNull();
            $(getClippedLocator(row1.cssSelector())).$(locatorToClick.getLocator()).scrollIntoView(INLINE_CENTER).click();
        });
    }

    @Override
    public void clickOnCell(Row row, String columnToClick, GridLocator locatorToClick) {
        WaitUtils.until(() -> {
            Element cell = getCell(row, columnToClick);
            Element row1 = getRow(row);
            if (locatorToClick != null) {
                Element element = cell.selectFirst(locatorToClick.getLocator());
                Objects.requireNonNull(
                        element,
                        "Couldn't find '" + locatorToClick.getLocator() + "' element in " +
                                "'" + cell.toString() + "' cell in '" + row1 + "' row"
                );
                $(element.cssSelector()).execute(JavaScriptFunction.jsClick());
//                $(element.cssSelector()).toWebElement().click();
            } else {
                $(cell.cssSelector()).toWebElement().click();
            }
        });
    }

    @Override
    public void selectItem(GridLocator locatorToClick, GridLocator locatorToSelect, String status) {
        WaitUtils.until(() -> {
            $(locatorToClick.getLocator()).toWebElement().click();
            $$(locatorToSelect.getLocator()).shouldHave(CollectionCondition.sizeGreaterThan(0)).find(Condition.exactText(status)).toWebElement().click();
        });

    }

    private String updateCssSelector(String selector) {
        int length = selector.length();
        int index = Integer.parseInt(selector.substring(length - 2, length - 1));
        return new StringBuffer(selector).replace(length - 2, length, index + 1 + ")").toString();
    }

    @Override
    public void jsClickOnCell(Row row, String columnToClick, String cellContentXpath) {
        WaitUtils.until(() -> {
            Element cell = getCell(row, columnToClick);
            Element row1 = getRow(row);
            if (cellContentXpath != null) {
                SelenideElement element = $(updateCssSelector(cell.cssSelector())).$x(cellContentXpath);
                Objects.requireNonNull(
                        element,
                        "Couldn't find '" + cellContentXpath + "' element in " +
                                "'" + cell.toString() + "' cell in '" + row1 + "' row"
                );
                element.execute(jsClick());
            } else {
                $(updateCssSelector(cell.cssSelector())).execute(jsClick());
            }
        });
    }


    @Override
    public void jsClickOnCellWithXPath(Row row, By gridParent, String cellContentXpath) {
        WaitUtils.until(() -> {
            Element row1 = getRow(row);
            if (cellContentXpath != null) {
                SelenideElement editButton = $(gridParent).$x(cellContentXpath);
                Objects.requireNonNull(
                        editButton,
                        "Couldn't find '" + cellContentXpath + "' element in " +
                                "'" + "' cell in '" + row1 + "' row"
                );
                editButton.shouldBe(Condition.enabled).execute(jsClick());
            }
        });
    }

    @Override
    public void jsClickOnCellWithXPath(Row row, int rowIndex, By gridParent, String cellContentXpath) {
        int index = --rowIndex;
        WaitUtils.until(() -> {
            Element row1 = getRow(row);
            if (cellContentXpath != null) {
                SelenideElement editButton = $(gridParent).$$x(cellContentXpath).get(index);
                Objects.requireNonNull(
                        editButton,
                        "Couldn't find '" + cellContentXpath + "' element in " +
                                "'" + "' cell in '" + row1 + "' row"
                );
                editButton.shouldBe(Condition.enabled).execute(jsClick());
            }
        });
    }

    @Override
    public SelenideElement getCellElement(Row row, String columnToClick, String cellContentXpath) {
        Element cell = getCell(row, columnToClick);
        Element row1 = getRow(row);
        if (cellContentXpath != null) {
            SelenideElement element = $(updateCssSelector(cell.cssSelector())).$x(cellContentXpath).scrollIntoView(false);
            Objects.requireNonNull(
                    element,
                    "Couldn't find '" + cellContentXpath + "' element in " +
                            "'" + cell.toString() + "' cell in '" + row1 + "' row"
            );
            return element;
        } else {
            return $(updateCssSelector(cell.cssSelector())).scrollIntoView(false);
        }
    }

    @Override
    public SelenideElement getCellElement(Row row, String columnToClick) {
        Element cell = getCell(row, columnToClick);
        return $(cell.cssSelector()).scrollIntoView(false);
    }

    @Override
    public String getTextFromCellElement(Row row, String columnToClick) {
        Element cell = getCell(row, columnToClick);
        return cell.text();
    }

    @Override
    public SelenideElement getElementInRow(Row row, String rowElementXpath) {
        Element row1 = getRow(row);
        SelenideElement element = $(getClippedLocator(row1.cssSelector())).$x(rowElementXpath);
        Objects.requireNonNull(
                element,
                "Couldn't find '" + rowElementXpath + "' element in " + row1 + "' row"
        );
        return element;
    }

    @Override
    public boolean isRowPresent(Row row) {
        return Objects.nonNull(getRow(row));
    }

    private Element getCell(Row row, String columnToClick) {
        int columnIndex = getColumnIndex(columnToClick);
        Element row1 = getRow(row);
        assertThat(row1)
                .describedAs("Couldn't find row: " + row)
                .isNotNull();
        Elements cells = row1.select(cellCss);
        Element cell;
        try {
            cell = cells.get(startCounter + columnIndex);
        } catch (IndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException("Couldn't find cell on '" + (startCounter + columnIndex) + "' index");
        }
        return cell;
    }

    @Override
    public Boolean isTableEmpty() {
        return getGridParent().select(rowCss).isEmpty();
    }


    private Element getRow(Row row) {
        Elements rows = getGridParent().select(rowCss);
        for (int i = 0; i < rows.size(); i++) {
            for (int j = 0; j < row.getCells().size(); j++) {
                int columnIndex = getColumnIndex(row.getCells().get(j).getColumnName());
                Elements cells = rows.get(i).select(cellCss);
                Element cell;
                try {
                    cell = cells.get(startCounter + columnIndex);
                } catch (IndexOutOfBoundsException e) {
                    throw new IndexOutOfBoundsException("Couldn't find cell on '" + (startCounter + columnIndex) + "' index");
                }
                Cell cell1 = row.getCells().get(j);
                if (!isCellPresent(cell, cell1)) {
                    break;
                }
                if (j == row.getCells().size() - 1) {
                    return rows.get(i);
                }
            }
        }
        return null;
    }

    private boolean isCellPresent(Element actualCell, Cell providedCell) {
        switch (providedCell.getType()) {
            case CONTENT: {
                if (providedCell.getSubLocator() == null) {
                    return actualCell.text().equals(providedCell.getValue());
                } else {
                    Element element = actualCell.selectFirst(providedCell.getSubLocator().getLocator());
                    element.className();
                    element.removeAttr("class");
                    return element != null && element.text().equals(providedCell.getValue());
                }
            }
            case ELEMENT: {
                Objects.requireNonNull(
                        providedCell.getSubLocator(),
                        "Sub selector is not provided on '" + CellType.ELEMENT + "' cell type"
                );
                Element element = actualCell.selectFirst(providedCell.getSubLocator().getLocator());
                return element != null && $(element.cssSelector()).isDisplayed();
            }
            case EMPTY: {
                if (providedCell.getSubLocator() == null) {
                    return actualCell.children().size() == 0;
                } else {
                    Element element = actualCell.selectFirst(providedCell.getSubLocator().getLocator());
                    Objects.requireNonNull(
                            element,
                            "Element with provided css by sub locator wasn't found '" + providedCell.getSubLocator().getLocator() + "'"
                    );
                    return element.children().size() == 0;
                }
            }
            default:
                throw new RuntimeException("Provide implementation for '" + providedCell.getType() + "' row type");
        }
    }

    private int getColumnIndex(String columnName) {
        Elements columns = getGridParent().select(columnCss);
        for (int i = 0; i < columns.size(); i++) {
            if (columns.get(i).attributes().get("title").contains(LocalizationUtils.translate(columnName))) {
                return i;
            }
        }
        Assertions.fail("Couldn't find '" + LocalizationUtils.translate(columnName) + "' column\n" +
                "Columns: " + columns.stream().map(Element::text).collect(Collectors.toList()));
        return -1;
    }

    private Element getGridParent() {
        Document doc = Jsoup.parse(WebDriverRunner.getWebDriver().getPageSource(), "", Parser.htmlParser());
        Element parent = doc.selectFirst(parentCss);
        Objects.requireNonNull(parent, "Couldn't find grid parent by '" + parentCss + "'");
        return parent;
    }

    private String getClippedLocator(String locator) {
        if (locator.startsWith("#")) {
            return locator.substring(locator.indexOf("> ") + 2);
        } else {
            return locator;
        }
    }
    private Element getRedactedRow(Row row) {
        Elements rows = getGridParent().select(rowCss);
        for (int i = 0; i < rows.size(); i++) {
            for (int j = 1; j < row.getCells().size(); j++) {
                int columnIndex = getColumnIndex(row.getCells().get(j).getColumnName());
                Elements cells = rows.get(i).select(cellCss);
                Element cell;
                try {
                    cell = cells.get(startCounter + columnIndex);
                } catch (IndexOutOfBoundsException e) {
                    throw new IndexOutOfBoundsException("Couldn't find cell on '" + (startCounter + columnIndex) + "' index");
                }
                Cell cell1 = row.getCells().get(j);
                if(!((Element) cell.parentNode()).select(cellCss).eachText().get(1).contains("_redacted")){
                    break;
                }
                else{
                    String actualCell=((Element) cell.parentNode()).select(cellCss).eachText().get(1).replaceAll("[0-9]","");
                    String providedCell=cell1.getValue();
                    assertEquals(actualCell, providedCell, "Redacted file name is not same");
                }
                if (j == row.getCells().size() - 1) {
                    return rows.get(i);
                }
            }
        }
        return null;
    }


}
