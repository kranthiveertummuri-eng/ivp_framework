package domain.web.pageobjects.pages.submissions.submissiontracking;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerTableCases;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Selenide.$;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getReportSchedulerTableCases;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getSubmissionTracking;


public class SubmissionTrackingPage implements ISubmissionTrackingPage {

    public final static String TAB_TITLE = "Submission Tracking";

    private final SelenideElement parent = $(
            "section." + EnvironmentHelper.ENV.getCSNameSpace() + "SubmissionsTabLayout");

    @Override
    public ISearch<ISubmissionTrackingPage> search() {
        return SubmissionsPageFactory.getSearch(getSubmissionTracking(), parent);
    }

    @Override
    public IReportSchedulerTableCases<ISubmissionTrackingPage> submissionTrackingTableCases() {
        return getReportSchedulerTableCases(getSubmissionTracking(), parent);
    }
}
