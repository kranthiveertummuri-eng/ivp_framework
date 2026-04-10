package domain.web.pageobjects.pages.submissions.submissiontracking;


import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerTableCases;

public interface ISubmissionTrackingPage {

    ISearch<ISubmissionTrackingPage> search();

    IReportSchedulerTableCases<ISubmissionTrackingPage> submissionTrackingTableCases();
}
