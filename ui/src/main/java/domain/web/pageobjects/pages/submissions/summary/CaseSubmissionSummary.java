package domain.web.pageobjects.pages.submissions.summary;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.google.common.collect.Comparators;
import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.FileUtils;
import utils.WaitUtils;
import utils.pdf.parsing.e2b.E2bregions;
import utils.pdf.reader.PdfTableStripper;
import utils.xlsx.XlsxParser;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getToastMessageComponent;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.waitForHTML;

public class CaseSubmissionSummary implements ICaseSubmissionSummary {
    private static String PDF_TEXT = "";
    public final static String TAB_TITLE = "Case Submission Summary";
    private final SelenideElement parent = $(
            EnvironmentHelper.ENV.getCSNameSpace().toLowerCase() + "-case-submission-summary-tab-layout");
    private final SelenideElement caseSummarySearchContainer = parent.$x(".//c-case-submission-summary-search-form");
    private final SelenideElement caseInput = caseSummarySearchContainer.$x(".//input");
    private final SelenideElement searchButton = caseSummarySearchContainer.$$x(".//button").find(Condition.exactOwnText("Search"));
    private final SelenideElement settingButton = caseSummarySearchContainer.$x(".//button[@title='List View Controls']");

    private final SelenideElement caseVersionSummaryContainer = parent.$x(".//c-case-version-summary");
    private final SelenideElement caseVersionSummaryEmptyField = caseVersionSummaryContainer.$x(".//div[contains(@class, 'slds-p-horizontal_small')]//div");
    private final SelenideElement expandCaseVersionSummaryButton = caseVersionSummaryContainer.$x(
            ".//button[@title='Open/Close Accordion']");
    private final ElementsCollection caseVersionSection = caseVersionSummaryContainer.$$x(".//c-case-section-view");
    private final SelenideElement table = caseVersionSummaryContainer.$x(".//table");
    private final SelenideElement caseVersionSubmissionSummaryContainer = parent.$x(
            ".//c-case-version-submission-summary");
    private final SelenideElement caseVersionSubmissionSummaryExpand = caseVersionSubmissionSummaryContainer.$x(
            ".//button[@title='Open/Close Accordion']");
    private final SelenideElement caseVersionSubmissionSummaryEmptyField = caseVersionSubmissionSummaryContainer
            .$x(".//div[contains(@class, 'slds-p-horizontal_small')]//div");
    private final SelenideElement caseVersionSubmissionTable = caseVersionSubmissionSummaryContainer.$x(".//table");
    private final SelenideElement caseVersionSummarySection = caseVersionSubmissionSummaryContainer.$x(
            ".//c-case-version-section-view");
    private final ElementsCollection caseVersionSummarySectionCollection = caseVersionSubmissionSummaryContainer.$$x(
            ".//c-case-version-section-view");

    private final By gridParent = By.cssSelector("c-accordion-card c-extended-data-table");

    @Getter
    private final Grid grid = new Grid(GridLocatorProvider.getSMGrid(), gridParent);

    private final SelenideElement showAllReportToggle = caseSummarySearchContainer.$x(".//label[text()='Show all reports for the case']/..//div//input[contains(@id,'toggle')]");

    @Override
    public ICaseSubmissionSummary expandCaseVersionSummary() {
        expandCaseVersionSummaryButton.should(Condition.interactable).click();
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary expandCaseVersionSubmissionSummary() {
        caseVersionSubmissionSummaryExpand.should(Condition.interactable).click();
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary expandCaseVersionSummaryCase(String caseNumber) {
        caseVersionSection.find(Condition.text(caseNumber)).$x(".//button").click();
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseDisplayedInCaseVersionSummary(String caseNumber) {
        caseVersionSection.find(Condition.text(caseNumber)).shouldBe(exist);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary expandCaseVersionSubmissionSummaryCase(String caseNumber) {
        caseVersionSummarySectionCollection.find(Condition.text(caseNumber)).$x(".//button").click();
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseDisplayedInCaseVersionSubmissionSummary(String caseNumber) {
        caseVersionSummarySectionCollection.find(Condition.text(caseNumber)).shouldBe(exist);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseSortingInCaseVersionSubmissionSummary() {
       List<String> cases = caseVersionSummarySection.$$x(".//slot//h1").texts();
       Assertions.assertThat(isSorted(cases)).as("Cases in Case Version Submission section not sorted").isEqualTo(true);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyToastMessage(String caseNumber){
        getToastMessageComponent().verifyToastMessage("No result found: " + caseNumber);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifySearchParametersSectionDisplayed() {
        caseSummarySearchContainer.shouldBe(visible);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSummaryEmptyMessage() {
        caseVersionSummaryEmptyField.shouldBe(visible);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSubmissionSummaryEmptyMessage() {
        caseVersionSubmissionSummaryEmptyField.shouldBe(visible);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSummarySectionDisplayed() {
        caseVersionSummaryContainer.shouldBe(visible);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSubmissionSummarySectionDisplayed() {
        caseVersionSubmissionSummaryContainer.shouldBe(visible);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyOnlyCaseNumberInputDisplayed() {
        caseSummarySearchContainer.$$x(".//lightning-input").shouldHave(CollectionCondition.size(1));
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public int getCaseVersionSummaryRowsCount() {
        return getRows(table).size();
    }

    @Override
    public int getCaseVersionSubmissionSummaryRowsCount() {
        return getRows(caseVersionSubmissionTable).size();
    }

 /*   @Override
    public void verifyRowPresent(Row row) {
      grid.verifyRowPresent(row);
    }

    @Override
    public void verifyRowMissed(Row row) {
      grid.verifyRowMissing(row);
    }
*/
    @Override
    public ICaseSubmissionSummary setCaseNumber(String caseNumber) {
        caseInput.clear();
        caseInput.shouldBe(interactable).sendKeys(caseNumber);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary clickSearchButton() {
        searchButton.shouldBe(interactable).click();
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public IDropDownMenu<CaseSubmissionSummary> clickOnSettingButton() {
        WaitUtils.waitForSpinnerToDisappear();
        settingButton.scrollIntoView(false).shouldHave(visible).click();
        waitForHTML();
        return SubmissionsPageFactory.getDropDownMenu(this, parent);
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSummaryTableHeader() {
        Arrays.stream(CaseVersionSummaryTableHeader.values())
                .map(CaseVersionSummaryTableHeader::getHeader)
                .forEach(header -> grid.verifyIsColumnExist(header, true));
        return SubmissionsPageFactory.getSummaryPage();
    }

    private List<String> getCaseVersionSummaryTableHeader() {
        return Arrays.stream(CaseVersionSummaryTableHeader.values())
                .map(CaseVersionSummaryTableHeader::getHeader)
                .collect(Collectors.toList());
    }

    public List<String> getCaseVersionSubmissionSummaryTableHeader() {
        return Stream.of(CaseVersionSubmissionSummaryTableHeader.DUE_DATE,
                CaseVersionSubmissionSummaryTableHeader.TIMELINE,
                CaseVersionSubmissionSummaryTableHeader.SUBMISSION_DATE,
                CaseVersionSubmissionSummaryTableHeader.REPORTING_DESTINATION,
                CaseVersionSubmissionSummaryTableHeader.PRODUCT,
                CaseVersionSubmissionSummaryTableHeader.LICENSE_NAME,
                CaseVersionSubmissionSummaryTableHeader.LATE_SUBMISSIONS)
                .map(CaseVersionSubmissionSummaryTableHeader::getHeader)
                .collect(Collectors.toList());
    }

    @Override
    public ICaseSubmissionSummary verifyXlsVersionColumns() {
        List<String> uiColumns =  Arrays.stream(CaseVersionSummaryTableHeaderXLSX.values()).map(
                CaseVersionSummaryTableHeaderXLSX::getHeader).collect(Collectors.toList());
        List<String> columnsHeader = new XlsxParser().getColumnHeaders(FileUtils.getLastModifiedFileForReport(), 1);
        columnsHeader.forEach(column ->  assertThat(uiColumns).describedAs("XLSX do not contain column: " + column).contains(column));
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyXlsReportsColumns() {
       List<String> uiColumns =  Arrays.stream(CaseVersionSubmissionSummaryTableHeaderXLSX.values()).map(
               CaseVersionSubmissionSummaryTableHeaderXLSX::getHeader).collect(Collectors.toList());
        List<String> columnsHeader = new XlsxParser().getColumnHeaders(FileUtils.getLastModifiedFileForReport(), 2);
        columnsHeader.forEach(column ->  assertThat(uiColumns).describedAs("XLSX do not contain column: " + column).contains(column));
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionColumnData(String columnName, List<String> uiValues) {
        List<String> values = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 1, columnName);
        values.removeAll(Arrays.asList("", null));
        List<String> newUiValues = uiValues.stream()
                .map(value -> value.replaceAll("\\s*\\|.*", ""))
                .filter(value -> !value.contains("False"))
                .collect(Collectors.toList());
        newUiValues.forEach(value -> {
            if (!value.contains("AQA")) {
                Assertions.assertThat(values).describedAs(value).contains(value.replaceAll("\\s*\\|.*", ""));
            }
        });
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCaseVersionSubmissionColumnData(String columnName, List<String> uiValues) {
        System.out.println("COLUMN_________: " + columnName);
        if(!columnName.equals(CaseVersionSubmissionSummaryTableHeader.LICENSE_NAME.getHeader())){
            List<String> values = new XlsxParser().getColumnValues(FileUtils.getLastModifiedFileForReport(), 2, columnName);
            values.removeAll(Arrays.asList("", null));
            List<String> newUiValues = uiValues.stream()
                    .map(value -> value.replaceAll("\\s*\\|.*", ""))
                    .collect(Collectors.toList());
            if(!newUiValues.isEmpty() && !values.isEmpty()){
                newUiValues.forEach(value -> {
                    if (!value.contains("AQA")) {
                        Assertions.assertThat(values).describedAs(value).contains(value.replaceAll("\\s*\\|.*", ""));
                    }
                });
            }
        }


        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyXlsxRowsCount(Integer rowsCount) {
        Integer countDocRows = new XlsxParser().getCountOfRecords(FileUtils.getLastModifiedFileForReport(), 1);
        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyXlsxSubmissionRowsCount(Integer rowsCount) {
        Integer countDocRows = new XlsxParser().getCountOfRecords(FileUtils.getLastModifiedFileForReport(), 2);
        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public List<String> getColumnValues(String columnName) {
        return getColumnValuesWithEmptyData(columnName, table).stream().filter(r -> !r.isEmpty())
                .map(test -> test.replaceAll("\\s*\\|.*", "")).collect(Collectors.toList());
    }

    @Override
    public ICaseSubmissionSummary verifyPDFCaseVersionSubmissionColumnData(List<String> uiValues, String column) {
        verifyPDFTextByPage(1, uiValues, column);
        return SubmissionsPageFactory.getSummaryPage();
    }

    private void verifyPDFTextByPage(final int pageNumber, final List<String> uiValues, String column) {
            List<String> values = getPdfPageText(pageNumber, column);
            values.removeAll(Arrays.asList("", null));
        List<String> newUiValues = uiValues.stream()
                .map(value -> value)
                .collect(Collectors.toList());
        for (String value : newUiValues) {
            if (!value.contains("AQA")) {
                assertThat(values).describedAs("Value: " + value + " is not present for column: " + column)
                        .contains(value.replaceAll("True", "true").replaceAll(" ", ""));
                // PDF_TEXT = PDF_TEXT.replaceFirst(value, "");
            }
        }
    }

    @Override
    public ICaseSubmissionSummary checkPDFCaseReportsSubmissionColumnData(List<String> uiValues,String column) {
        verifyPDFTextByPage(2, uiValues, column);
        return SubmissionsPageFactory.getSummaryPage();
    }
    @Override
    public ICaseSubmissionSummary checkPDFCaseReportsSubmissionColumnDataWithPage(
            List<String> uiValues,
            String column,
            int page) {
        verifyPDFTextByPage(page, uiValues, column);
        return SubmissionsPageFactory.getSummaryPage();
    }

    private List<String> getPdfPageText(int pageNumber, String column){
        List<String> pageText;
        File file = FileUtils.getLastModifiedFileForReport();

        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(pageNumber);
            stripper.extractTable(pdPage);

            List<String> columnsName = stripper.getRowText(1)
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").trim())
                    .collect(Collectors.toList());
            if(pageNumber == 2) {
//                columnsName.set(9, "License Name | Country/Region | Number | Category");
            }

            Assertions.assertThat(columnsName).as(columnsName + " Doest not contain column: " + column).contains(column);

            pageText = stripper.getColumnText(columnsName.indexOf(column))
                    .stream()
                    .map(text -> text.replaceAll("[\\r\\n]+", " ").replaceAll("false", "False").trim())
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return pageText;
    }


    private List<String> getPdfPageText(int pageNumber){
        List<String> pageText = new ArrayList<>();
        File file = FileUtils.getLastModifiedFileForReport();
        try {
            getPdfColumns(2);
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(pageNumber);
            stripper.extractTable(pdPage);

            for (int j = 2; j < stripper.getColumns(); j++) {
                for (int i = 1; i < stripper.getRows(); i++) {
                    pageText.add(stripper.getText(i, j).replaceAll("[\\r\\n]+", ""));
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return pageText;
    }

    @Override
    public ICaseSubmissionSummary verifyPDFWorklistContainText(List<String> textToVerify) {
        if(PDF_TEXT.isEmpty()){
            PDF_TEXT =  new E2bregions(FileUtils.getLastModifiedFileForReport()).getallValueFromPdf()
                    .get(0)
                    .replaceAll("[\\r\\n]+", " ")
                    .replaceAll("true", "True");
        }
        for (String text : textToVerify) {
            assertThat(PDF_TEXT).contains(text.replaceAll("[\\r\\n]+", ""));
            PDF_TEXT = PDF_TEXT.replace(text, "");
        }
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyPDFReportsCaseSubmissionSummaryRowsCount(Integer rowsCount){
        Integer countDocRows = getRowsCountByPageIndex(2);
        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyPDFReportsCaseSubmissionSummaryRowsCountWithPageNumber(Integer rowsCount, int pageNumber){
        Integer countDocRows = getRowsCountByPageIndex(pageNumber);
        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyPDFVersionCaseSubmissionSummaryRowsCount(Integer rowsCount){
        Integer countDocRows = getRowsCountByPageIndex(1);

        assertThat(countDocRows).describedAs("Count of rows in exported file not equal to expected value").isEqualTo(rowsCount);
        return SubmissionsPageFactory.getSummaryPage();
    }

    public int getRowsCountByPageIndex(int page) {
        File file = FileUtils.getLastModifiedFileForReport();
        int rowsCount;
        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(page);
            stripper.extractTable(pdPage);
            if(page == 3) {
                rowsCount = stripper.getRows() - 5;
            } else {
                rowsCount = stripper.getRows() - 3;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return rowsCount;
    }

    @Override
    public ICaseSubmissionSummary verifyPdfCaseVersionColumn() {
        String file = getPdfColumns(1);
        getCaseVersionSummaryTableHeader().forEach(text -> Assertions.assertThat(file).contains(text.replaceAll("[\\r\\n]+", "")));
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyPdfCaseVersionSubmissionColumn() {
        String file = getPdfColumns(2);
        getCaseVersionSubmissionSummaryTableHeader().forEach(text -> Assertions.assertThat(file).contains(text.replaceAll("[\\r\\n]+", "")));
        return SubmissionsPageFactory.getSummaryPage();
    }

    private String getPdfColumns(int page) {
        StringBuilder columns = new StringBuilder();
        File file = FileUtils.getLastModifiedFileForReport();
        try {
            PDDocument document = PDDocument.load(file);
            PdfTableStripper stripper = new PdfTableStripper();

            PDPage pdPage = document.getPage(page);
            stripper.extractTable(pdPage);
            for (int c = 0; c < stripper.getColumns(); ++c) {
                    columns.append(stripper.getText(1, c).replaceAll("\n", " ").replaceAll("\r", " "));
                }
            document.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return columns.toString().replace("MDN Received", "MDN Received Date (GMT)")
                .replaceFirst("Submission", "Submission Date (GMT)")
                .replace("Late", "Late Submission Justification")
                .replace("Reporting", "Reporting Destination")
                .replace("License Name |", "License Name | Country/Region | Number | Category");
    }

    @Override
    public Map<String, List<String>> getColumnsValues() {
        Map<String, List<String>> values = new HashMap<>();
        Arrays.stream(CaseVersionSummaryTableHeader.values()).forEach(column -> {
            values.put(column.getHeader(),getColumnValuesWithEmptyData(column.getHeader(), table).stream()
                    .map(test -> test.replaceAll("\\s*\\|.*", "").replaceAll("False", ""))
                    .filter(r -> !r.isEmpty())
                    .map(test -> test.replaceAll("\\s*\\|.*", ""))
                    .collect(Collectors.toList()) ) ;
        });
        return values;
    }

    @Override
    public Map<String, List<String>> getColumnsValuesForPDF() {
        Map<String, List<String>> values = new HashMap<>();
        List.of(CaseVersionSummaryTableHeader.MRD,
                CaseVersionSummaryTableHeader.CRD,
                CaseVersionSummaryTableHeader.LRD,
                CaseVersionSummaryTableHeader.IS_SIGNIFICANT).forEach(column -> {
            values.put(column.getHeader(),
                    getColumnValuesWithEmptyData(column.getHeader(), table).stream()
                            .filter(r -> !r.isEmpty())
                            .map(test -> test.replaceAll("\\s*\\|.*", ""))
                            .collect(Collectors.toList()));
        });
        return values;
    }

    @Override
    public Map<String, List<String>> getCaseVersionSubmissionColumnsValues() {
        Map<String, List<String>> values = new HashMap<>();
        Arrays.stream(CaseVersionSubmissionSummaryTableHeader.values()).forEach(column -> {
            values.put(column.getHeader(),
                    getColumnValuesWithEmptyData(column.getHeader(), caseVersionSubmissionTable).stream()
                            .filter(r -> !r.isEmpty())
                            .collect(Collectors.toList()));
        });
        return values;
    }

    @Override
    public Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDF() {
        Map<String, List<String>> values = new HashMap<>();
        List.of(CaseVersionSubmissionSummaryTableHeader.DUE_DATE,
                CaseVersionSubmissionSummaryTableHeader.MDN_RECEIVED_DATE,
                CaseVersionSubmissionSummaryTableHeader.SUBMISSION_DATE,
                CaseVersionSubmissionSummaryTableHeader.REPORT_VERSION,
                CaseVersionSubmissionSummaryTableHeader.REPORT_VERSION,
                CaseVersionSubmissionSummaryTableHeader.PRODUCT,
                //CaseVersionSubmissionSummaryTableHeader.LICENSE_NAME,
                CaseVersionSubmissionSummaryTableHeader.LATE_SUBMISSIONS).forEach(column -> {
            values.put(column.getHeader(),
                    getColumnValuesWithEmptyData(column.getHeader(), caseVersionSubmissionTable).stream()
                            .filter(r -> !r.isEmpty())
                            .collect(Collectors.toList()));
        });
        return values;
    }

    @Override
    public Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDFColumns() {
        Map<String, List<String>> values = new HashMap<>();
        List.of(CaseVersionSubmissionSummaryTableHeader.DUE_DATE,
                CaseVersionSubmissionSummaryTableHeader.TIMELINE,
                CaseVersionSubmissionSummaryTableHeader.MDN_RECEIVED_DATE,
                CaseVersionSubmissionSummaryTableHeader.SUBMISSION_DATE,
                CaseVersionSubmissionSummaryTableHeader.REPORTING_DESTINATION,
                CaseVersionSubmissionSummaryTableHeader.PRODUCT,
                CaseVersionSubmissionSummaryTableHeader.LICENSE_NAME,
                CaseVersionSubmissionSummaryTableHeader.LATE_SUBMISSIONS).forEach(column -> {
            values.put(column.getHeader(),
                    getColumnValuesWithEmptyData(column.getHeader(), caseVersionSubmissionTable).stream()
                            .filter(r -> !r.isEmpty())
                            .collect(Collectors.toList()));
        });
        return values;
    }

    public static boolean isSorted(List<String> listOfStrings) {
        return Comparators.isInOrder(listOfStrings, Comparator.<String> naturalOrder());
    }

    @Override
    public List<String> getColumnValuesWithEmptyData(String columnName, SelenideElement tableElement) {
        List<String> result = new ArrayList<>();
        ElementsCollection rows = getRows(tableElement);
        rows.forEach(r -> {
            String pref = r.$("th [data-label='" + columnName + "']").exists() ? "th" : "td";
            result.add(r.$(pref + " [data-label=\"" + columnName + "\"]").text().replaceAll("\\n.+", ""));
        });
        return result.stream().filter(r -> !r.isEmpty()).filter(r -> !r.contains("AQA")).collect(Collectors.toList());
    }

    @Override
    public ICaseSubmissionSummary verifyManufacturingReceiptDate(String expectedDate) {
        Assert.assertTrue(getColumnsValues().get("Manufacturer Receipt Date").get(0).equalsIgnoreCase(expectedDate));
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Override
    public ICaseSubmissionSummary verifyCentralReceiptDate(String centralReceiptDate) {
        Assert.assertTrue(getColumnsValues().get("Central Receipt Date").get(0).equalsIgnoreCase(centralReceiptDate));
        return SubmissionsPageFactory.getSummaryPage();
    }


    private ElementsCollection getRows(SelenideElement tableElement) {
        WaitUtils.until(Duration.ofMillis(5000), Duration.ofMillis(2000), () -> {
            tableElement.$("tbody").shouldHave(visible);
        });
        return tableElement.$("tbody").$$("tr");
    }

    public ICaseSubmissionSummary verifyShowAllReportsToggleNotExist(){
        showAllReportToggle.shouldNotBe(exist);
        return SubmissionsPageFactory.getSummaryPage();
    }

    @Getter
    @AllArgsConstructor
    public enum CaseVersionSummaryTableHeader {
        INITIAL_FOLLOWUP("Initial / Follow Up"),
        CASE_STATUS("Case Status"),
        MRD("Manufacturer Receipt Date"),
        LRD("Local Receipt Date"),
        CRD("Central Receipt Date"),
        IS_SIGNIFICANT("Significant for ISCR Reporting");
        private final String header;
    }

    @Getter
    @AllArgsConstructor
    public enum CaseVersionSummaryTableHeaderXLSX {
        CASE_NUMBER("Case Number"),
        INITIAL_FOLLOWUP("Initial / Follow Up"),
        CASE_STATUS("Case Status"),
        MRD("Manufacturer Receipt Date"),
        LRD("Local Receipt Date"),
        CRD("Central Receipt Date"),
        IS_SIGNIFICANT("Significant for ISCR Reporting");
        private final String header;
    }

    @Getter
    @AllArgsConstructor
    private enum CaseVersionSubmissionSummaryTableHeader {
        REPORT_NAME("Report Name"),
        COMPLIANCE_STATUS("Compliance Status"),
        DUE_DATE("Due Date"),
        TIMELINE("Timeline"),
        MDN_RECEIVED_DATE("MDN Received Date (GMT)"),
        SUBMISSION_DATE("Submission Date (GMT)"),
        REPORTING_DESTINATION("Reporting Destination"),
        REPORT_VERSION("Report Version"),
        PRODUCT("Product"),
        LICENSE_NAME("License Name | Country/Region | Number | Category"),
        LATE_SUBMISSIONS("Late Submission Justification"),
        SUBMISSION_DATE_UPDATE_JUSTIFICATION("Submission Date Update Justification");
        private final String header;
    }

    @Getter
    @AllArgsConstructor
    private enum CaseVersionSubmissionSummaryTableHeaderXLSX {
        CASE_NUMBER("Case Number"),
        VERSION("Version"),
        REPORT_NAME("Report Name"),
        REPORT_STATUS("Report Status"),
        COMPLIANCE_STATUS("Compliance Status"),
        DUE_DATE("Due Date"),
        TIMELINE("Timeline"),
        SERIOUSNESS("Seriousness"),
        MDN_RECEIVED_DATE("MDN Received Date (GMT)"),
        SUBMISSION_DATE("Submission Date (GMT)"),
        REPORTING_DESTINATION("Reporting Destination"),
        REPORT_VERSION("Report Version"),
        REPORT_FORM("Report Form"),
        PRODUCT("Product"),
        LICENSE_NAME("License Name"),
        LICENSE_COUNTRY("License Country/Region"),
        LICENSE_NUMBER("License Number"),
        LICENSE_CATEGORY("License Category"),
        LATE_SUBMISSIONS("Late Submission Justification"),
        SUBMISSION_DATE_UPDATE_JUSTIFICATION("Submission Date Update Justification");

        private final String header;
    }
}