package domain.web.featuresimpl.submissions.reportScheduler;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IDraftReportPreviewOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import utils.WaitUtils;

import java.util.List;

import static data.enums.casesubmission.Status.SCHEDULER;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;


public class GenerateFinalReportAndMoveToNextStage implements Feature {

    private final ReportModel reportModel;
    private IReportSchedulerCaseList page;
    private String caseNumber;

    public GenerateFinalReportAndMoveToNextStage(String caseNumber, ReportModel reportModel) {
        this.caseNumber = caseNumber;
        this.reportModel = reportModel;
    }

    @Override
    public void init() {
        page = SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public void execute() {
        WaitUtils.waitForSpinnerToDisappear();
        var caseGrid1 = page.reportSchedulerTableCases()
                .getCaseGridWithVersion(caseNumber, "0")
                .verifyRow(getReportModelNew(reportModel, SCHEDULER));
        caseGrid1.finalReport(getReportModelNew(reportModel));

        IDraftReportPreviewOverlay draftOverlay = caseGrid1.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Final Preview")
                .finalPreviewReport(getReportModelNew(reportModel));
        draftOverlay.getReportPageBoxPreviewLayoutFrame()
                .verifyIsReportPageBoxPreviewLayoutFrameDisplayed();

        draftOverlay.closeDraftOverlay();
    }
}