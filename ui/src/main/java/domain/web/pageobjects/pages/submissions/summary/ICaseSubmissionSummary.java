package domain.web.pageobjects.pages.submissions.summary;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;
import domain.web.pageobjects.components.grid.Row;

import java.util.List;
import java.util.Map;

public interface ICaseSubmissionSummary {

    ICaseSubmissionSummary expandCaseVersionSummary();

    ICaseSubmissionSummary expandCaseVersionSubmissionSummary();

    ICaseSubmissionSummary expandCaseVersionSummaryCase(String caseNumber);

    ICaseSubmissionSummary verifyCaseDisplayedInCaseVersionSummary(String caseNumber);

    ICaseSubmissionSummary expandCaseVersionSubmissionSummaryCase(String caseNumber);

    ICaseSubmissionSummary verifyCaseDisplayedInCaseVersionSubmissionSummary(String caseNumber);

    ICaseSubmissionSummary verifyCaseSortingInCaseVersionSubmissionSummary();

    ICaseSubmissionSummary verifyToastMessage(String caseNumber);

    ICaseSubmissionSummary verifySearchParametersSectionDisplayed();

    ICaseSubmissionSummary verifyCaseVersionSummaryEmptyMessage();

    ICaseSubmissionSummary verifyCaseVersionSubmissionSummaryEmptyMessage();

    ICaseSubmissionSummary verifyCaseVersionSummarySectionDisplayed();

    ICaseSubmissionSummary verifyCaseVersionSubmissionSummarySectionDisplayed();

    ICaseSubmissionSummary verifyOnlyCaseNumberInputDisplayed();

    int getCaseVersionSummaryRowsCount();

    int getCaseVersionSubmissionSummaryRowsCount();

/*    void verifyRowPresent(Row row);

    void verifyRowMissed(Row row);*/

    ICaseSubmissionSummary setCaseNumber(String caseNumber);

    ICaseSubmissionSummary clickSearchButton();

    IDropDownMenu<CaseSubmissionSummary> clickOnSettingButton();

    ICaseSubmissionSummary verifyCaseVersionSummaryTableHeader();

    ICaseSubmissionSummary verifyXlsVersionColumns();

    ICaseSubmissionSummary verifyXlsReportsColumns();

    ICaseSubmissionSummary verifyCaseVersionColumnData(String columnName, List<String> uiValues);

    ICaseSubmissionSummary verifyCaseVersionSubmissionColumnData(String columnName, List<String> uiValues);

    ICaseSubmissionSummary verifyXlsxRowsCount(Integer rowsCount);

    ICaseSubmissionSummary verifyXlsxSubmissionRowsCount(Integer rowsCount);

    List<String> getColumnValues(String columnName);

    ICaseSubmissionSummary verifyPDFCaseVersionSubmissionColumnData(List<String> uiValues, String column);

    ICaseSubmissionSummary checkPDFCaseReportsSubmissionColumnData(List<String> uiValues, String column);

    ICaseSubmissionSummary checkPDFCaseReportsSubmissionColumnDataWithPage(
            List<String> uiValues,
            String column,
            int page);

    ICaseSubmissionSummary verifyPDFWorklistContainText(List<String> textToVerify);

    ICaseSubmissionSummary verifyPDFReportsCaseSubmissionSummaryRowsCount(Integer rowsCount);

    ICaseSubmissionSummary verifyPDFReportsCaseSubmissionSummaryRowsCountWithPageNumber(
            Integer rowsCount,
            int pageNumber);

    ICaseSubmissionSummary verifyPDFVersionCaseSubmissionSummaryRowsCount(Integer rowsCount);

    ICaseSubmissionSummary verifyPdfCaseVersionColumn();

    ICaseSubmissionSummary verifyPdfCaseVersionSubmissionColumn();

    Map<String, List<String>> getColumnsValues();

    Map<String, List<String>> getColumnsValuesForPDF();

    Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDF();

    Map<String, List<String>> getCaseVersionSubmissionColumnsValues();

    Map<String, List<String>> getCaseVersionSubmissionColumnsValuesForPDFColumns();

    List<String> getColumnValuesWithEmptyData(String columnName, SelenideElement tableElement);

    ICaseSubmissionSummary verifyManufacturingReceiptDate(String expectedDate);

    ICaseSubmissionSummary verifyCentralReceiptDate(String centralReceiptDate);

    ICaseSubmissionSummary verifyShowAllReportsToggleNotExist();
}
