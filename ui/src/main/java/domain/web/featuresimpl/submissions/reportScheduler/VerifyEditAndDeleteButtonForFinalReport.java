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


public class VerifyEditAndDeleteButtonForFinalReport implements Feature {

    private final ReportModel reportModel;
    private IReportSchedulerCaseList page;
    private String caseNumber;

    public VerifyEditAndDeleteButtonForFinalReport(String caseNumber, ReportModel reportModel) {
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

        //Verify Edit and Delete buttons are enabled when final report is not generated
        caseGrid1
                .clickActionButton(getReportModelNew(reportModel))
                .verifyEditButtonEnabled();

        caseGrid1
                .clickActionButton(getReportModelNew(reportModel))
                .verifyDeleteButtonEnabled();

        //Generate and preview final report
        caseGrid1.finalReport(getReportModelNew(reportModel));

        IDraftReportPreviewOverlay draftOverlay = caseGrid1
                .waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Final Preview")
                .finalPreviewReport(getReportModelNew(reportModel));
        draftOverlay
                .getReportPageBoxPreviewLayoutFrame()
                .verifyIsReportPageBoxPreviewLayoutFrameDisplayed();
        draftOverlay.closeDraftOverlay();

        //Verify Edit and Delete buttons are disabled when final report is generated
        caseGrid1
                .clickActionButton(getReportModelNew(reportModel))
                .verifyEditButtonDisabled();

        caseGrid1
                .clickActionButton(getReportModelNew(reportModel))
                .verifyDeleteButtonDisabled();
    }
}