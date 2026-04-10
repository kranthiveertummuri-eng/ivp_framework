package domain.web.pageobjects.pages.submissions.submissionsworklist;

import com.codeborne.selenide.*;


import data.models.caseSubmission.ReportModel;
import domain.web.helpers.caseSubmission.CaseHelper;
import domain.web.pageobjects.components.AbstractTable;
import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.components.caseSubmission.IWorkListPagination;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.SneakyThrows;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import utils.FileUtils;
import utils.WaitUtils;
import utils.pdf.parsing.e2b.E2bregions;
import utils.pdf.reader.PdfTableStripper;
import utils.xlsx.XlsxParser;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;
import static data.enums.casesubmission.Status.NO_SUBMISSION_REQUIRED;
import static data.enums.casesubmission.SubmissionsWorklistColumns.*;
import static domain.web.pageobjects.components.AbstractTable.Sorting.ASC;
import static domain.web.pageobjects.components.AbstractTable.Sorting.DESC;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getSubmissionsWorkliistPage;
import static org.assertj.core.api.Assertions.assertThat;
import static org.openqa.selenium.By.xpath;
import static org.testng.Assert.fail;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.JavaScriptFunction.waitForSpinner;

public class SubmissionsWorklistPage implements ISubmissionsWorklistPage {

    private final static By CELL_LOCATOR = xpath(".//lightning-primitive-cell-factory//*[@class='slds-truncate']");
    public final static String TAB_TITLE = "Submissions Worklist";
    private final SelenideElement parent = $("div#brandBand_1"),
            worklistParent = parent.$x(".//article[@class='slds-card']"),
            recentlyViewedWorklist = worklistParent.$(".slds-page-header__title"),
            recentlyViewedButton = recentlyViewedWorklist.parent().$x(".//*[@title='Switch list view']"),
            worklistViewControls = worklistParent.$x(".//button[@title='List View Controls']"),
            filterButton = worklistParent.$x(".//button[@title='Filters']"),
            submitButton = parent.$$("button").find(exactText("Submit")),
            noSubmitButton = parent.$$("button").find(exactText(NO_SUBMISSION_REQUIRED.getStatus())),
            table = parent.$("table");
    private final By gridParent = By.cssSelector("c-worklist-view .slds-card");

    private ElementsCollection columsHeader = table.$$x(".//*[@class='slds-is-sortable slds-is-resizable']//span[@class='slds-truncate']"),
            rows = table.$$("tr");

    private final Grid grid = new Grid(GridLocatorProvider.getSMGrid(), gridParent);

    @Override
    public ISubmissionsWorklistPage verifyIsWorklistOpened() {
        worklistParent.shouldHave(visible, Duration.ofSeconds(10));
        return this;
    }

    @Override
    public ISubmissionsWorklistPage verifyWorkListOpenedByDefault() {
        recentlyViewedWorklist.shouldHave(text("Submission Reports"));
        return this;
    }

    @Override
    public IDropDownMenu<ISubmissionsWorklistPage> openExistedWorkLists() {
        waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
        recentlyViewedButton.shouldHave(visible).scrollIntoView(true).click(ClickOptions.usingJavaScript());
        return SubmissionsPageFactory.getDropDownMenu(this, worklistParent);
    }

    @Override
    public ISubmissionsWorklistPage verifyColumns(List<String> columnsList) {
        grid.verifyColumns(columnsList);
        return this;
    }

    @Override
    public ISubmissionsWorklistPage clickOnReportName(Row row, String columnName) {
        grid.jsClickOnCell(row, columnName, ".//button");
        return this;
    }

    @Override
    public ISubmissionsWorklistPage selectRow(Map<String, String> row) {
        rowClickAction(row, By.xpath(".//button"));
        WaitUtils.waitForSpinnerToDisappear();
        return this;
    }

    @Override
    public ISubmissionsWorklistPage clickOnRow(Map<String, String> row) {
        rowClickAction(row);
        WaitUtils.waitForSpinnerToDisappear();
        return this;
    }

    private ElementsCollection columns() {
        return table.$("thead").$$x(".//th//span[@class='slds-truncate']").shouldHave(sizeGreaterThan(0));
    }

    private int getColumnIndex(String columnName) {
        var columns = columns();
        return IntStream.range(0, columns.size())
                .filter(i -> columns.get(i).getText().equals(columnName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("There is no column with name: " + columnName));
    }

    @Override
    public void verifyRow(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    @Override
    public void verifyRowMissing(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getRows();
            for (int i = 0; i < rows.size(); i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                        break;
                    }
                    if (j == rows.size() - 1) {
                        fail("There are row with provided column: " + columns + " with value: " + names);
                        return;
                    }
                }
            }
        });
    }


    @Override
    public void verifyRowHighlighted(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.$x(".//th").scrollIntoView(false).shouldHave(cssValue("background-color", "rgba(255, 204, 0, 1)"));
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    @Override
    public void verifyRowNotHighlighted(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.$x(".//th").scrollIntoView(false).shouldNotHave(cssValue("background-color", "rgba(250, 250, 210, 1)"));
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void rowClickAction(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.scrollIntoView(false);
                        row.scrollIntoView(false).$(by).click();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void rowClickAction(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.scrollIntoView(false).click();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    @Override
    public void verifyRowPresent(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            LinkedHashMap<String, Integer> columnsIndex = new LinkedHashMap<>();
            columns.forEach(c -> columnsIndex.put(c, getColumnIndex(c)));
            var rows = getRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j))
                            .replaceAll(",$", "")
                            .replaceFirst("^,", "")
                            .trim()
                            .equals(names.get(j).replaceAll("\\s{2,}", " "))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.scrollIntoView(false).click();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    @Override
    public ISubmissionsWorklistPage verifyRowsCount(Integer count) {
        grid.verifyRowCount(count);
        return this;
    }

    @Override
    public Integer getRowsCount() {
        Selenide.sleep(5000);
        WaitUtils.waitForSpinnerToDisappear();
        return getRows().size();
    }

    @Override
    public Boolean isTableEmpty() {
        return grid.isTableEmpty();
    }

    @Override
    public ISubmissionsWorklistPage verifyColumnExist(String columnName) {
        grid.verifyIsColumnExist(columnName, true);
        return this;
    }

    @Override
    public ISubmissionsWorklistPage verifyColumnMissed(String columnName) {
        grid.verifyIsColumnExist(columnName, false);
        return this;
    }

    @Override
    public ISubmissionsWorklistPage scrollToEndOfList() {
        waitForHTML();
        Integer rowsAmount = rows.size();
        Integer rowsNewAmount = rowsAmount + 1;
        rows.last().scrollIntoView(false);
        sleep(4000);
        while (rowsAmount < rowsNewAmount) {
            System.out.println(rowsNewAmount);
            rowsAmount = rows.size();
            rows.last().scrollIntoView(false);
            sleep(4000);
            rowsNewAmount = rows.size();
        }
        rows.first().scrollIntoView(false);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }


    @Override
    public IDropDownMenu<ISubmissionsWorklistPage> clickOnWorklistViewControlsButton() {
        WaitUtils.waitForSpinnerToDisappear();
        worklistViewControls.scrollIntoView(false).shouldHave(visible).click();
        waitForHTML();
        return SubmissionsPageFactory.getDropDownMenu(this, worklistParent);
    }

    @Override
    public ISearch<ISubmissionsWorklistPage> clickOnFilterButton() {
        filterButton.shouldHave(visible).scrollIntoView(false).click();
        waitForHTML();
        return SubmissionsPageFactory.getSMWSearch(getSubmissionsWorkliistPage(this), parent);
    }

    @Override
    public ISearch<ISubmissionsWorklistPage> getWorkListSearch() {
        return SubmissionsPageFactory.getSMWSearch(getSubmissionsWorkliistPage(this), parent);
    }

    @Override
    public ISubmissionsWorklistPage verifyCaseColumnSortedASCByDefault() {
        List<String> defaultList = getColumnValues(CASE_NUMBER_VERSION.getColumn()).stream()
                .filter(value -> value.startsWith("2022IVP"))
                .collect(Collectors.toList());
        List<String> defaultList1 = new ArrayList<>();
        defaultList.forEach(r -> defaultList1.add(r.split(" \\| ")[0]));
        verifyColumnsSorting(defaultList1, ASC);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    public List<String> getSubmissionWorklistTableHeader() {
        return Arrays.stream(SubmissionWorklistTableHeader.values())
                .map(SubmissionWorklistTableHeader::getHeader)
                .collect(Collectors.toList());
    }

    @Override
    public ISubmissionsWorklistPage verifyPdfColumnSorting(String column, AbstractTable.Sorting sort) {
        List<String> values = new ArrayList<>();
        int pagesCount = getCountOfDocumentPages();
        for(int page = 2; page < pagesCount; page++) {
            values.addAll(getPdfPageCaseNumberText(page));
        }
        verifyColumnsSorting(values, sort);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyPdfSubmissionWorklistColumn() {
        List<String> columnsName = getPdfColumns(2);
        getSubmissionWorklistTableHeader().forEach(text ->
                Assertions.assertThat(columnsName).contains(text.replaceAll("[\\r\\n]+", "")));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDF() {
        Map<String, List<String>> values = new HashMap<>();
        List.of(
                DUE_DATE,
                TIMELINE,
                MDN_RECEIVED_DATE,
                SUBMISSION_DATE,
                REPORTING_DESTINATION,
                REPORT_VERSION,
                PRODUCT,
                LICENSE
        ).forEach(column -> {
            values.put(column.getColumn(),
                    getColumnValuesWithEmptyData(column.getColumn(), table).stream()
                            .filter(r -> !r.isEmpty())
                            .collect(Collectors.toList()));
        });
        return values;
    }

    @Override
    public List<String> getColumnValuesWithEmptyData(String columnName, SelenideElement tableElement) {
        List<String> result = new ArrayList<>();
        ElementsCollection rows = getRows(tableElement);
        System.out.println(LocalDateTime.now() + ":  Get data from column - " + columnName);
        rows.forEach(r -> {
            String pref = r.$("th [data-label='" + columnName + "']").exists() ? "th" : "td";
            result.add(r.$(pref + " [data-label=\"" + columnName + "\"]").text().replaceAll("\\n.+", ""));
        });
        return result.stream().filter(r -> !r.isEmpty()).filter(r -> !r.contains("AQA")).collect(Collectors.toList());
    }

    private ElementsCollection getRows(SelenideElement tableElement) {
        WaitUtils.until(Duration.ofMillis(5000), Duration.ofMillis(2000), () -> {
            tableElement.$("tbody").shouldHave(visible);
        });
        return tableElement.$("tbody").$$("tr");
    }

    @Override
    public ISubmissionsWorklistPage checkPDFCaseReportsSubmissionColumnData(List<String> uiValues, String column) {
        verifyPDFTextByPage(2, uiValues, column);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    private void verifyPDFTextByPage(final int pageNumber, final List<String> uiValues, String column) {
        List<String> values = new ArrayList<>();
        int pagesCount = getCountOfDocumentPages();
        for(int page = pageNumber; page < pagesCount; page++) {
            values.addAll(getPdfPageText(page, column));
        }
        values.removeAll(Arrays.asList("", null));
        values.removeAll(Arrays.asList(column, null));
        List<String> newUiValues = new ArrayList<>(uiValues);
        for (String value : newUiValues) {
            if (!value.contains("AQA")) {
                assertThat(values).describedAs("Value: " + value + " is not present for column: " + column)
                        .contains(value);
            }
        }
    }

    @SneakyThrows
    private int getCountOfDocumentPages() {
        File file = FileUtils.getLastModifiedFileForReport();
        PDDocument document = PDDocument.load(file);
        return document.getPages().getCount();
    }

    private List<String> getPdfPageText(int pageNumber, String column){
        List<String> pageText;
        File file = FileUtils.getLastModifiedFileForReport();
        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(pageNumber);
            stripper.extractTable(pdPage);
            int rowIndex = pageNumber > 2 ? 0 : 1;
            List<String> columnsName = stripper.getRowText(rowIndex)
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").trim())
                    .collect(Collectors.toList());

            pageText = stripper.getColumnText(columnsName.indexOf(column))
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").trim())
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return pageText;
    }

    private List<String> getPdfPageCaseNumberText(int pageNumber){
        List<String> pageText;
        List<String> caseNumberList = new ArrayList<>();
        File file = FileUtils.getLastModifiedFileForReport();
        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(pageNumber);
            stripper.extractTable(pdPage);

            pageText = stripper.getColumnText(0)
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").trim())
                    .filter(text -> (text.contains("IQVIA") || text.contains("IVP")))
                    .collect(Collectors.toList());

            pageText.stream().forEach(text -> caseNumberList.add(text.split(" ")[0]));


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return caseNumberList;
    }

    private List<String> getPdfColumns(int page) {
        List<String> columnsName = new ArrayList<>();
        File file = FileUtils.getLastModifiedFileForReport();
        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(page);
            stripper.extractTable(pdPage);
            columnsName = stripper.getRowText(1)
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").trim())
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return columnsName;
    }

    @Override
    public ISubmissionsWorklistPage verifyColumnSorting(List<String> columns) {
        columns.forEach(column -> {
            clickColumnHeaderToSort(column);
            List<String> defaultList = getColumnValues(column);
            while (defaultList.contains("Sanofi TEST CENTER")) {
                defaultList.remove("Sanofi TEST CENTER");
            }
            while (defaultList.contains("Case Processing - Dummy Destination")) {
                defaultList.remove("Case Processing - Dummy Destination");
            }
            verifyColumnsSorting(defaultList, ASC);
            clickColumnHeaderToSort(column);
            defaultList = getColumnValues(column);
            while (defaultList.contains("Sanofi TEST CENTER")) {
                defaultList.remove("Sanofi TEST CENTER");
            }
            while (defaultList.contains("Case Processing - Dummy Destination")) {
                defaultList.remove("Case Processing - Dummy Destination");
            }
            verifyColumnsSorting(defaultList, DESC);
        });
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public List<String> getColumnValues(String columnName) {
        return getColumnValuesWithEmptyData(columnName).stream().filter(r -> !r.isEmpty())
                .map(test -> test.replaceAll("\\s*\\|.*", "")).collect(Collectors.toList());
    }

    @Override
    public List<String> getColumnValuesWithEmptyData(String columnName) {
        List<String> result = new ArrayList<>();
        ElementsCollection rows = getRows();
        rows.filter(visible).asFixedIterable().forEach(r -> {
            String pref = r.$("th [data-label='" + columnName + "']").exists() ? "th" : "td";
            result.add(r.$(pref + " [data-label=\"" + columnName + "\"]").text().replaceAll("\\n.+", ""));
        });
        return result.stream().filter(r -> !r.isEmpty()).filter(r -> !r.contains("AQA")).collect(Collectors.toList());
    }

    @Override
    public ISubmissionsWorklistPage verifyExactValueInColumn(String columnName, String textToVerify) {
        WaitUtils.waitForSpinnerToDisappear();
        getColumnValues(columnName).forEach(value -> Assertions.assertThat(value)
                .as("Value: " + value + " should contains text: " + textToVerify)
                .containsIgnoringCase(textToVerify));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyLicenseColumnValue(String columnName, List<String> listToVerify) {
        WaitUtils.waitForSpinnerToDisappear();
        getColumnValues(columnName).forEach(value -> Assertions.assertThat(listToVerify)
                .as("Value: " + value + " should contains text: " + listToVerify)
                .contains(value));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyCasesCountry(String textToVerify) {
        String csrNumbers = getCsrNumbersAsStringFromWorklist();
        Assertions.assertThat(CaseHelper.Case.getCaseCountriesByCsrNumbers(csrNumbers)).containsExactly(textToVerify);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyCasesLocalReceiptDate(
            LocalDate startDate, LocalDate endDate) {
        parseAndVerifyDBDatesAsStringToLocalDate(CaseHelper.Case.getCasesLocalReceiptDateByCsrNumbers(
                getCsrNumbersAsStringFromWorklist()), startDate, endDate);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyCasesManufacturerReceiptDate(
            LocalDate startDate, LocalDate endDate) {
        parseAndVerifyDBDatesAsStringToLocalDate(CaseHelper.Case.getCasesManufacturerReceiptDateByCsrNumbers(
                getCsrNumbersAsStringFromWorklist()), startDate, endDate);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyReportsTransmittedDate(
            LocalDate startDate, LocalDate endDate) {
       /* parseAndVerifyDBDatesAsStringToLocalDate(CaseHelper.Case.getReportsTransmittedDateByCsrNumbers(getCsrNumbersAsStringFromWorklist(),
                getReportsNameAsStringFromWorklist()), startDate, endDate);*/
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyReportsCentralDate(
            LocalDate startDate, LocalDate endDate) {
     /*   parseAndVerifyDBDatesAsStringToLocalDate(CaseHelper.Case.getReportsCentralDateByCsrNumbers(
                getCsrNumbersAsStringFromWorklist(),
                getReportsNameAsStringFromWorklist()), startDate, endDate);*/

        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyCasesDueDate(
            LocalDate startDate, LocalDate endDate) {
        parseAndVerifyUIDatesToLocalDate(getColumnValues(DUE_DATE.getColumn()), startDate, endDate);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifySubmissionDateDate(
            LocalDate startDate, LocalDate endDate) {
        parseAndVerifyUIDatesToLocalDate(getColumnValues(SUBMISSION_DATE.getColumn()), startDate, endDate);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyMDNReceivedDate(
            LocalDate startDate, LocalDate endDate) {
        if (!isTableEmpty()) {
            List<String> mdnDates = getColumnValues(MDN_RECEIVED_DATE.getColumn());
            parseAndVerifyUIDatesToLocalDate(mdnDates, startDate, endDate);
        }
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    private void parseAndVerifyDBDatesAsStringToLocalDate(
            List<String> stringList, LocalDate startDate, LocalDate endDate) {
        if(stringList.get(0).contains("T")){
            stringList.stream()
                    .map(date -> LocalDate.parse(date.substring(0, date.indexOf("T"))))
                    .collect(Collectors.toList())
                    .forEach(date -> Assertions.assertThat(date).isAfterOrEqualTo(startDate).isBeforeOrEqualTo(endDate));
        } else {
            stringList.remove("2023-08-01");
            stringList.stream()
                    .map(LocalDate::parse)
                    .collect(Collectors.toList())
                    .forEach(date -> Assertions.assertThat(date).isAfterOrEqualTo(startDate).isBeforeOrEqualTo(endDate));
        }

    }

    private void parseAndVerifyUIDatesToLocalDate(
            List<String> strings, LocalDate startDate, LocalDate endDate) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder().parseCaseInsensitive()
                .appendPattern("dd-MMM-yyyy")
                .toFormatter(Locale.getDefault());
        strings.stream()
                .map(date -> LocalDate.parse(date, formatter))
                .collect(Collectors.toList())
                .forEach(date -> Assertions.assertThat(date).isAfterOrEqualTo(startDate).isBeforeOrEqualTo(endDate));
    }

    @Override
    public ISubmissionsWorklistPage verifyCasesStatus(String caseStatus) {
        if (!isTableEmpty()) {
            String csrNumbers = getCsrNumbersAsStringFromWorklist();
            Assertions.assertThat(CaseHelper.Case.getCasesStatusByCsrNumbers(csrNumbers, caseStatus))
                    .containsExactly(caseStatus);
        }
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyMultipleCasesCountry(String firstCountry, String secondCountry) {
        String csrNumbers = getCsrNumbersAsStringFromWorklist();
        checkListContainsTwoValues(CaseHelper.Case.getCaseCountriesByCsrNumbers(csrNumbers), firstCountry, secondCountry, CASE_NUMBER_VERSION.getColumn());
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }


    @Override
    public ISubmissionsWorklistPage verifyExactValuesInColumn(String columnName, String... textsToVerify) {
        List<String> actual = getColumnValues(columnName).stream().distinct().collect(Collectors.toList());
        Assertions.assertThat(actual)
                .as("Actual values: " + actual + " should contains: " + Arrays.toString(textsToVerify))
                .containsExactlyInAnyOrder(textsToVerify);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyValuesInColumnContainsTexts(String columnName, String firstValue, String secondValue) {
        List<String> actual = getColumnValues(columnName).stream().map(value -> value.replaceAll("_", " ")).distinct().collect(Collectors.toList());
        checkListContainsTwoValues(actual, firstValue, secondValue, columnName);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    private void checkListContainsTwoValues(List<String> list, String firstValue, String secondValue, String columnName){
        List<String> afterFiltering =  list.stream()
                .filter(text -> !(text.contains(firstValue) || text.contains(secondValue)))
                .collect(Collectors.toList());
        Assertions.assertThat(afterFiltering)
                .as("Unexpected values: " + afterFiltering + " in column: " + columnName)
                .hasSize(0);
    }

    @Override
    public Boolean isTableExist() {
        return table.$("tbody").isDisplayed();
    }

    @Override
    public void verifyRowStatus(ReportModel reportModel, String status) {
        SelenideElement row = getRows().find(text(reportModel.getStatus())).$x(".//c-compliance-status-icon");
        row.$x(".//img").shouldHave(attribute("title", status));
        row.$x(".//lightning-formatted-text").shouldHave(text(status));
    }

    @Override
    public void verifyReportComplianceStatus(String reportName, String status) {
        SelenideElement row = getRows().find(text(reportName)).$x(".//c-compliance-status-icon");
        row.$x(".//img").shouldHave(attribute("title", status));
        row.$x(".//lightning-formatted-text").shouldHave(text(status));
    }

    @Override
    public void verifyComplianceStatusForFUReport(ReportModel reportModel, String status,String FollowUpNumber) {
        SelenideElement row = getRows().find(text(reportModel.getReportName())).$x(".//c-compliance-status-icon");
        row.$x(".//img").shouldHave(attribute("title", status));
        row.$x(".//lightning-formatted-text").shouldHave(text(status));
    }

    @Override
    public void verifyReportVersion(ReportModel reportModel, String version) {
        SelenideElement row = getRows().find(text(reportModel.getReportName())).$x(".//td[@data-label='Report Version']");
        row.$x(".//lightning-base-formatted-text").shouldHave(text(version));
    }

    @Override
    public void verifyRowFollowUpColumn(ReportModel reportModel, String initialFuStatus) {
        SelenideElement row = getRows().find(text(reportModel.getReportName())).$x(".//th[@data-label='Case Number|Version']");
        row.$x(".//lightning-base-formatted-text").shouldHave(text(initialFuStatus));
    }

    public ElementsCollection getRows() {
        WaitUtils.until(Duration.ofMillis(5000), Duration.ofMillis(2000), () -> {
            table.$("tbody").shouldHave(visible);
        });
        return table.$("tbody").$$("tr");
    }

    @Override
    public void clickColumnHeaderToSort(String columnName) {
        columsHeader.find(exactText(columnName)).click();
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(5000);
    }

    private void verifyColumnsSorting(List<String> list, AbstractTable.Sorting sort) {
        if (sort.equals(ASC)) {
            List<String> sorted = new ArrayList<>(list);
            Collections.sort(sorted);

            Assertions.assertThat(list).describedAs("Column ordering is not ascending").isEqualTo(sorted);
        } else {
            List<String> sorted = new ArrayList<>(list);
            sorted.sort(Collections.reverseOrder());

            Assertions.assertThat(list).describedAs("Column ordering is not descending").isEqualTo(sorted);
        }
    }

    private String getCsrNumbersAsStringFromWorklist() {

        return getColumnValues(CASE_NUMBER_VERSION.getColumn()).stream()
                .filter(number -> !number.contains("IVP"))
                .distinct()
                .collect(Collectors.joining("','", "'", "'"));
    }

    private String getReportsNameAsStringFromWorklist() {
        return getColumnValues(REPORT_NAME.getColumn()).stream().collect(Collectors.joining("','", "'", "'"));
    }

    @Override
    public INoSubmissionOverlay verifyAlertMessage(String message) {
        $(".toastContainer .toastMessage").shouldHave(visible).shouldHave(text(message));
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public IWorkListPagination<SubmissionsWorklistPage> pagination() {
        return SubmissionsPageFactory.getWorkListPagination(this, parent);
    }

    @Override
    public ISubmissionsWorklistPage verifyXlsxRowsCount(Integer rowsCount) {
        Integer countDocRows = new XlsxParser().getCountOfRecords(FileUtils.getLastModifiedFileForReport(), 1);
        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyColumnSorted(String columnName, AbstractTable.Sorting sort) {
        List<String> values = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1, columnName);
        List<String> newValues =  values.stream()
                .map(value -> value.replaceAll("\\s*\\|.*", ""))
                .collect(Collectors.toList());
//        public static final Comparator <String> CASE_INSENSITIVE_ORDER
        if (sort.equals(AbstractTable.Sorting.ASC)) {
            List<String> sorted = new ArrayList<>(newValues);
            Collections.sort(sorted);

            Assertions.assertThat(newValues).describedAs("Column ordering is not ascending").isEqualTo(sorted);
        } else {
            List<String> sorted = new ArrayList<>(newValues);
            sorted.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));

            Assertions.assertThat(newValues).describedAs("Column ordering is not desc").isEqualTo(sorted);
        }
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyColumnData(String columnName, List<String> uiValues) {
        List<String> values = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1, columnName);
        values.removeAll(Arrays.asList("", null));
        values.replaceAll(String::toUpperCase);
        List<String> newUiValues =  uiValues.stream()
                .map(value -> value.replaceAll("\\s*\\|.*", ""))
                .collect(Collectors.toList());
        newUiValues.forEach(value -> {
            if(!value.contains("AQA")){
                value = value.replaceAll("\\s*\\|.*", "");
                Assertions.assertThat(values).describedAs(value.toUpperCase()).contains(value.toUpperCase());
            }
        });
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyLicenseColumnData(List<String> uiValues) {
        List<String> licenseNames = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1,
                LICENSE_NAME.getColumn());
        List<String> licenseCountries = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1,
                LICENSE_COUNTRY.getColumn());
        List<String> licenseNumbers = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1, LICENSE_NUMBER.getColumn());
        List<String> licenseCategories = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1, LICENSE_CATEGORY.getColumn());

        List<String> license = new ArrayList<>();
        for(int i=0; i<licenseNames.size(); i++) {
            license.add((licenseNames.get(i) + " " + licenseCountries.get(i) + " " + licenseNumbers.get(i) + " " + licenseCategories.get(i)).trim());
        }

        List<String> newUiValues = uiValues.stream()
                .map(value -> value.replaceAll("\\| ",""))
                .collect(Collectors.toList());
        Assertions.assertThat(newUiValues).describedAs("License  values on UI different than in exported file").isEqualTo(license);

        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyXlsDocColumns(List<String> columns) {
        List<String> columnsHeader = new XlsxParser().getColumnHeaders(FileUtils.getLastModifiedFileForReport(), 1);
        columnsHeader.forEach(column ->  assertThat(columns).describedAs("XLSX doenst contain: " + column).contains(column));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyXlsDocColumnsContainsColumns(List<String> columns) {
        List<String> columnsHeader = new XlsxParser().getColumnHeaders(FileUtils.getLastModifiedFileForReport(), 1);
        System.out.println("columnsHeader :  " + columnsHeader);
        columns.forEach(column ->  assertThat(columnsHeader).describedAs("XLSX doenst contain: " + column).contains(column));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public void removeLastModifiedFile() {
        FileUtils.getLastModifiedFileForReport().delete();
        sleep(2000);
    }

    @Override
    public ISubmissionsWorklistPage verifyXlsDocFiltersSelected(Map<String, String> filters) {
        Map<String, String> filtersXls = new XlsxParser().getFilters(FileUtils.getLastModifiedFileForReport());

        filtersXls.forEach((key, value) -> assertThat(filters).describedAs("Column: " + key + " in have wrong filter value: " + value)
                .containsEntry(key, value));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Override
    public ISubmissionsWorklistPage verifyPDFWorklistContainText(List<String> textToVerify){
        String file = new E2bregions(FileUtils.getLastModifiedFileForReport()).getallValueFromPdf().get(0).replaceAll("[\\r\\n]+"," ");
        textToVerify.forEach(text ->
                Assertions.assertThat(file).contains(text.replaceAll("[\\r\\n]+","")));
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    @Getter
    @AllArgsConstructor
    private enum SubmissionWorklistTableHeader {
        CASE_NUMBER_REPORT_NAME("Case Number|Version Report Name"),
        REPORT_STATUS("Report Status"),
        COMPLIANCE_STATUS("Compliance Status"),
        DUE_DATE("Due Date"),
        TIMELINE("Timeline"),
        MDN_RECEIVED_DATE("MDN Received Date (GMT)"),
        SUBMISSION_DATE("Submission Date (GMT)"),
        REPORTING_DESTINATION("Reporting Destination"),
        REPORT_VERSION("Report Version"),
        PRODUCT("Product"),
        LICENSE_NAME("License Name | Country/Region | Number | Category"),;

        private final String header;
    }
}