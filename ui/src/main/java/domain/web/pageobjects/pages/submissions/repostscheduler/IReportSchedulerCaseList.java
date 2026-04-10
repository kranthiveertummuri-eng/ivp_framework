package domain.web.pageobjects.pages.submissions.repostscheduler;


import domain.web.pageobjects.components.caseSubmission.ISearch;

public interface IReportSchedulerCaseList {

    ISearch<IReportSchedulerCaseList> search();

    IReportSchedulerTableCases<IReportSchedulerCaseList> reportSchedulerTableCases();

    IReportSchedulerCaseList verifyAlertMessage(String message);

    IReportSchedulerCaseList closeModalOverlay();
}