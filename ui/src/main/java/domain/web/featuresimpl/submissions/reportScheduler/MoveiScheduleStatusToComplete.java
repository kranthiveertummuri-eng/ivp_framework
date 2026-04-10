package domain.web.featuresimpl.submissions.reportScheduler;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IDraftReportPreviewOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import utils.WaitUtils;

import static data.constans.UIStrings.COMPLETE;
import static data.constans.UIStrings.COMPLETED;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;


public class MoveiScheduleStatusToComplete implements Feature {

    private IReportSchedulerCaseList page;
    private String caseNumber;

    public MoveiScheduleStatusToComplete(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        page = SubmissionsPageFactory.getReportSchedulerCaseList();

        WaitUtils.waitForSpinnerToDisappear();
        var caseGrid1 = page.reportSchedulerTableCases()
                .getCaseGridWithVersion(caseNumber, "0");

       caseGrid1.clickiScheduleButton()
               .verifyScheduleStatusChanged(COMPLETED);
    }
}