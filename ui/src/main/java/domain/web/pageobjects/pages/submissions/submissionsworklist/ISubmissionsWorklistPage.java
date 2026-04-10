package domain.web.pageobjects.pages.submissions.submissionsworklist;

import com.codeborne.selenide.SelenideElement;
import data.models.caseSubmission.ReportModel;
import domain.web.pageobjects.components.AbstractTable;
import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.components.caseSubmission.IWorkListPagination;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ISubmissionsWorklistPage {

    ISubmissionsWorklistPage verifyIsWorklistOpened();

    ISubmissionsWorklistPage verifyWorkListOpenedByDefault();

    IDropDownMenu<ISubmissionsWorklistPage> openExistedWorkLists();

    ISubmissionsWorklistPage verifyColumns(List<String> columnsList);

    ISubmissionsWorklistPage clickOnReportName(Row row, String columnName);

    ISubmissionsWorklistPage selectRow(Map<String, String> row);

    ISubmissionsWorklistPage clickOnRow(Map<String, String> row);

    void verifyRow(Map<String, String> r);

    void verifyRowMissing(Map<String, String> r);
    void verifyRowHighlighted(Map<String, String> r);

    void verifyRowNotHighlighted(Map<String, String> r);

    void verifyRowPresent(Map<String, String> r);

    ISubmissionsWorklistPage verifyRowsCount(Integer count);

    Integer getRowsCount();

    Boolean isTableEmpty();

    ISubmissionsWorklistPage verifyColumnExist(String columnName);

    ISubmissionsWorklistPage verifyColumnMissed(String columnName);

    ISubmissionsWorklistPage scrollToEndOfList();

    IDropDownMenu<ISubmissionsWorklistPage> clickOnWorklistViewControlsButton();

    ISearch<ISubmissionsWorklistPage> clickOnFilterButton();

    ISearch<ISubmissionsWorklistPage> getWorkListSearch();

    ISubmissionsWorklistPage verifyCaseColumnSortedASCByDefault();

    ISubmissionsWorklistPage checkPDFCaseReportsSubmissionColumnData(List<String> uiValues, String column);

    ISubmissionsWorklistPage verifyColumnSorting(List<String> columns);

    List<String> getColumnValues(String columnName);

    ISubmissionsWorklistPage verifyPdfColumnSorting(String column, AbstractTable.Sorting sort);

    ISubmissionsWorklistPage verifyPdfSubmissionWorklistColumn();

    Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDF();

    List<String> getColumnValuesWithEmptyData(String columnName, SelenideElement tableElement);

    List<String> getColumnValuesWithEmptyData(String columnName);

    ISubmissionsWorklistPage verifyExactValueInColumn(String columnName, String textToVerify);

    ISubmissionsWorklistPage verifyLicenseColumnValue(String columnName, List<String> textToVerify);

    ISubmissionsWorklistPage verifyCasesCountry(String textToVerify);

    ISubmissionsWorklistPage verifyCasesLocalReceiptDate(
            LocalDate startDate, LocalDate endDate);

    ISubmissionsWorklistPage verifyCasesManufacturerReceiptDate(LocalDate startDate, LocalDate endDate);

    ISubmissionsWorklistPage verifyReportsTransmittedDate(
            LocalDate startDate,
            LocalDate endDate);

    ISubmissionsWorklistPage verifyReportsCentralDate(
            LocalDate startDate,
            LocalDate endDate);

    ISubmissionsWorklistPage verifyCasesDueDate(LocalDate startDate, LocalDate endDate);

    ISubmissionsWorklistPage verifySubmissionDateDate(
            LocalDate startDate, LocalDate endDate);

    ISubmissionsWorklistPage verifyMDNReceivedDate(
            LocalDate startDate, LocalDate endDate);

    ISubmissionsWorklistPage verifyCasesStatus(String caseStatus);

    ISubmissionsWorklistPage verifyMultipleCasesCountry(String firstCountry, String secondCountry);

    ISubmissionsWorklistPage verifyExactValuesInColumn(String columnName, String... textsToVerify);

    ISubmissionsWorklistPage verifyValuesInColumnContainsTexts(String columnName, String firstValue, String secondValue);

    Boolean isTableExist();

    void verifyRowFollowUpColumn(ReportModel reportModel, String initialFuStatus);

    void clickColumnHeaderToSort(String columnName);

    void verifyRowStatus(ReportModel reportModel, String status);

    void verifyReportComplianceStatus(String reportName, String status);

    void verifyComplianceStatusForFUReport(ReportModel reportModel, String status, String FollowUpNumber);

    void verifyReportVersion(ReportModel reportModel, String version);

    INoSubmissionOverlay verifyAlertMessage(String message);

    IWorkListPagination<SubmissionsWorklistPage> pagination();

    ISubmissionsWorklistPage verifyXlsxRowsCount(Integer rowsCount);

    ISubmissionsWorklistPage verifyColumnSorted(String columnName, AbstractTable.Sorting sort);

    ISubmissionsWorklistPage verifyColumnData(String columnName, List<String> uiValues);

    ISubmissionsWorklistPage verifyLicenseColumnData(List<String> uiValues);

    ISubmissionsWorklistPage verifyXlsDocColumns(List<String> columns);

    ISubmissionsWorklistPage verifyXlsDocColumnsContainsColumns(List<String> columns);

    void removeLastModifiedFile();

    ISubmissionsWorklistPage verifyXlsDocFiltersSelected(Map<String, String> filters);

    ISubmissionsWorklistPage verifyPDFWorklistContainText(List<String> textToVerify);
}
