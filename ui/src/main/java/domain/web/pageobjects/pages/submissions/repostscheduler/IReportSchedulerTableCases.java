package domain.web.pageobjects.pages.submissions.repostscheduler;

import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.caseSubmission.IPagination;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IApproveOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IRejectionOverlay;

import java.time.LocalDate;
import java.util.List;


public interface IReportSchedulerTableCases<T> {

    IReportSchedulerTableCases<T> expandAll();

    Boolean isExpandAllButtonExists();

    List<String> getReports();

    List<String> getCases();

    IReportSchedulerTableCases<T> collapseAll();

    ICaseGrid expandCollapseCaseId(String caseID);

    IReportSchedulerTableCases<T> waitForRowsLoaded();

    IReportSchedulerTableCases<T> verifyAllRowsExpandCollpased(Boolean state);

    IReportSchedulerTableCases<T> verifyExpandButtonDisplayed();

    IReportSchedulerTableCases<T> verifyCollapseButtonDisplayed();

    IReportSchedulerTableCases<T> generate();

    IReportSchedulerTableCases<T> verifyGenerateDisabled();

    IReportSchedulerTableCases<T> verifyApproveButtonDisabled();

    IReportSchedulerTableCases<T> verifyRejectButtonDisabled();

    IReportSchedulerTableCases<T> verifyNoSubmitButtonDisabled();

    IReportSchedulerTableCases<T> verifySubmitButtonDisabled();

    IReportSchedulerTableCases<T> verifyResubmitButtonDisabled();

    IReportSchedulerTableCases<T> verifyManualSubmitButtonDisabled();

    IReportSchedulerTableCases<T> verifyIsTableEmpty();

    IReportSchedulerTableCases<T> verifyRowsCount(Integer rowsCount);

    IReportSchedulerTableCases<T> verifyRows(String caseID);

    IReportSchedulerTableCases<T> verifyRowCaseNumber(String caseID);

    IReportSchedulerTableCases<T> verifyColumnValues(String columnName, List<String> status);

    IReportSchedulerTableCases<T> verifyColumns();

    IReportSchedulerTableCases<T> verifyCaseCardDate(LocalDate localDate);

    String getAwareDate(String caseId);

    IReportSchedulerTableCases<T> verifyAwareDateFormat(String caseId);

    IReportSchedulerTableCases<T> verifyMrdDateFormat(String caseId);

    IReportSchedulerTableCases<T> verifyCaseVersion(String caseId, String expectedVersionNumber);

    IReportSchedulerTableCases<T> verifyCaseNumber(String caseId);

    LocalDate getMrdDate(String caseId);

    IReportSchedulerTableCases<T> verifyMrdDate(String caseId, String MrdDate);

    IReportSchedulerTableCases<T> verifyCaseCardCountry(List<String> values);

    IReportSchedulerTableCases<T> verifyDateValues(String columnName, LocalDate localDate);

    IPagination<IReportSchedulerTableCases> pagination();

    ICaseGrid expandCollapseCaseIdAndVersion(String caseNumber, String version);

    ICaseGrid getCaseGridWithVersion(String caseID, String version);

    ICaseGrid getCaseGrid(String caseID);

    IReportSchedulerTableCases<T> expand(String caseId);

    boolean isCaseGridExpanded(String caseID);

    boolean isCaseGridExists(String caseID);

    boolean isCaseActive(String caseNumber);

    IReportSchedulerTableCases<T> expandWithPagination(String caseID);

    ICaseGrid<IReportSchedulerTableCases> caseGrid(String caseID);

    ISearch<IReportSchedulerTableCases> search();

    IApproveOverlay clickApprove();

    IRejectionOverlay clickReject();

    IReportSchedulerTableCases<T> clickSettings();
}