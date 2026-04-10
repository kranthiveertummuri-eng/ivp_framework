package domain.web.featuresimpl.submissions.reportScheduler;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IDraftReportPreviewOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.List;

import static data.enums.casesubmission.Status.SCHEDULER;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;


public class GenerateFinalReportAndVerifyMedWatchDocument implements Feature {

    private final ReportModel reportModel;
    private final List<String> medWatchText;
    private IReportSchedulerCaseList page;
    private String caseNumber;

    public GenerateFinalReportAndVerifyMedWatchDocument(String caseNumber,ReportModel reportModel, List<String> medWatchText) {
        this.caseNumber = caseNumber;
        this.reportModel = reportModel;
        this.medWatchText = medWatchText;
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
        draftOverlay.getReportPageBoxPreviewLayoutFrame().verifyMedWatchReportContainText(medWatchText);
    }
}