package domain.web.pageobjects.pages.submissions;


import com.codeborne.selenide.Selenide;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import domain.web.pageobjects.pages.submissions.submissionsworklist.ISubmissionsWorklistPage;
import domain.web.pageobjects.pages.submissions.submissiontracking.ISubmissionTrackingPage;
import helpers.EnvironmentHelper;

public class SubmissionsBaseFeature {

    public IReportSchedulerCaseList openReportSchedulerPage() {
        Selenide.open(EnvironmentHelper.ENV.getEnvUrl()+"/lightning/n/"+EnvironmentHelper.ENV.getCSNameSpace()+"__Submissions");
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    public ISubmissionsWorklistPage openSubmissionsWorklistPage() {
        Selenide.open(EnvironmentHelper.ENV.getEnvUrl()+"/lightning/n/"+EnvironmentHelper.ENV.getCSNameSpace()+"__Work_List_Tab_Layout");
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getSubmissionsWorklistPage();
    }

    public IReportSubmissionPage openReportSubmissionPage() {
        Selenide.open(EnvironmentHelper.ENV.getEnvUrl()+"/lightning/n/"+EnvironmentHelper.ENV.getCSNameSpace()+"__Submissions");
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    public ISubmissionTrackingPage openSubmissionTrackingPage() {
        Selenide.open(EnvironmentHelper.ENV.getEnvUrl()+"/lightning/n/"+EnvironmentHelper.ENV.getCSNameSpace()+"__Submissions");
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getSubmissionTracking();
    }
}