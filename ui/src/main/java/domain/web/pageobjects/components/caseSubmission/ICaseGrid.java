package domain.web.pageobjects.components.caseSubmission;


import domain.web.pageobjects.overlays.submissions.reportscheduler.*;
import domain.web.pageobjects.overlays.submissions.submissiontracking.IReportAckStatusOverlay;
import domain.web.pageobjects.pages.submissions.report.IReportPage;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


public interface ICaseGrid<T> {

    IReportConfigurationOverlay openReportConfiguration();

    IReportOverlay clickAddNew();

    ICaseGrid<T> clickiScheduleButton();

    IGenerationErrorOverlay clickiScheduleStatus();

    ICaseGrid<T> verifyiScheduleButtonExist(boolean presence);
    ICaseGrid<T> verifyiScheduleButtonTitleText(String expectedText);

    ICaseGrid<T> verifyScheduleStatusChanged(String status);

    ICaseGrid<T> verifyGenerateButtonDisabled();

    ICaseGrid<T> verifyGenerateButtonEnabled();

    ICaseGrid<T> verifyAddNewButtonDisabled();

    ICaseGrid<T> verifyAddNewButtonEnabled();

    ICaseGrid<T> verifyHelpIconExists();

    ICaseGrid<T> selectReport(Map<String, String> r);

    IDraftReportPreviewOverlay draftReport(Map<String, String> r);

    ICaseGrid<T>  verifyDraftButtonIsPresentForReport(Map<String, String> r);

    ICaseGrid<T>  verifyDraftButtonIsPresentAndDisabled(Map<String, String> r);

    ICaseGrid<T>  verifyFinalButtonIsPresentAndDisabled(Map<String, String> r);

    ICaseGrid<T>  verifyRegenerateButtonIsPresentAndDisabled(Map<String, String> r);

    IDraftReportPreviewOverlay draftPreviewReport(Map<String, String> r);

    IDraftReportPreviewOverlay finalReport(Map<String, String> r);

    String getReportName(Map<String, String> r);

    IDraftReportPreviewOverlay finalPreviewReport(Map<String, String> r);

    ICaseGrid<T> verifyFinalPreviewButtonPresent(Map<String, String> r);

    ICaseGrid<T> verifyFinalPreviewReportIsGenerated(Map<String, String> r);

    ICaseGrid<T> regenerateReport(Map<String, String> r);

    ICaseGrid<T> waitForStatusChangedTo(Map<String, String> r, String status);

    ICaseGrid<T> waitForStatusChanged(Map<String, String> r, String status);

    ICaseGrid<T> verifyReportStatusChanged(Map<String, String> r, String status);

    ICaseGrid<T> waitForButtonChanged(Map<String, String> r, String buttonName);

    ICaseGrid<T> verifyDraftButtonExist();

    ICaseGrid<T> waitForFinalReportAndOpen(Map<String, String> r);

    ICaseGrid<T> deleteReport(Map<String, String> r);

    IDropDownMenu<ICaseGrid> clickActionButton(Map<String, String> r);

    IDropDownMenu<ICaseGrid> clickActionButtonInRow(Map<String, String> r);

    IDropDownMenu<ICaseGrid> clickDocumentActionButton(Map<String, String> r);

    ICaseGrid<T> verifyReportNameUnderlined(Map<String, String> r);

    ICaseGrid<T> verifyReportNameUnderlinedCP(Map<String, String> r);

    IReportPage openReport(Map<String, String> r);

    IReportPage openReportCP(Map<String, String> r);

    IValidationErrorOverlay openValidationModalOverlay(Map<String, String> r);

    IGenerationErrorOverlay openGenerationErrorModalOverlay(Map<String, String> r);

    ITransmissionErrorOverlay openTransmissionErrorOverlay(Map<String, String> r);

    IReportAckStatusOverlay openReportAckStatusOverlay(Map<String, String> r);

    IReportPreviewOverlay openReportStatusOverlay(Map<String, String> r);

    ICaseGrid<T> verifyIsReportStatusIconConditionClickable(Map<String, String> r, Boolean isConditionClickable);

    ICaseGrid<T> verifyReportSequenceStatus(String sequence);

    IReportPreviewOverlay openReportPreviewOverlay(Map<String, String> r);

    ICaseGrid<T> verifySelectedReports(Boolean state);

    ICaseGrid<T> selectDeselectAll();

    ICaseGrid<T> verifyRowsCount(int rowsCount);

    void verifyRowHighlighted(Map<String, String> r);

    ICaseGrid<T> verifyRow(Map<String, String> r);

    ICaseGrid<T> verifyRowMissing(Map<String, String> r);

    ICaseGrid<T> verifyColumnNames();
    ICaseGrid<T> verifySMReportSchedulerTabColumnNames();

    ICaseGrid<T> verifyDocsForInclusionIsEmpty(List<String> docsList);

    ICaseGrid<T> verifySMApprovalRequiredTabColumnNames();
    ICaseGrid<T> verifyReadyForSubmissionTabColumnNames();
    ICaseGrid<T> verifySMSubmissionWorklistTabColumnNames();

    ICaseGrid<T> verifyColumnValues(String columnName, List<String> status);

    ICaseGrid<T> verifyRowButtonStatus(List<String> values);

    ICaseGrid<T> verifyDate(String columnName, LocalDate startDate);

    ICaseGrid<T> verifyDateRange(String columnName, LocalDate startDate, LocalDate endtDate);

    ICaseGrid<T> verifyNoReportsForSubmissionMessage();
}
