package domain.web.featuresimpl.submissions.reportScheduler;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import static com.codeborne.selenide.Selenide.sleep;
import static data.enums.casesubmission.Status.IN_PROGRESS;
import static data.enums.casesubmission.Status.SCHEDULER;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.FDA_MEDWATCH_DRUG;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class GenerateFinalReportAndVerifyRestrictionMessage implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private IReportSchedulerCaseList page;

    public GenerateFinalReportAndVerifyRestrictionMessage(String caseNumber, ReportModel reportModel) {
        this.caseNumber = caseNumber;
        this.reportModel = reportModel;
    }

    @Override
    public void init() {
        page = SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public void execute() {
        var caseGrid1 = page.reportSchedulerTableCases()
                .getCaseGridWithVersion(caseNumber, "0")
                .verifyRow(getReportModelNew(reportModel, SCHEDULER));

        caseGrid1 = page.reportSchedulerTableCases()
                .getCaseGridWithVersion(caseNumber, "0");
        var overlay =  caseGrid1.waitForFinalReportAndOpen(getReportModelNew(reportModel))
                .finalReport(getReportModelNew(reportModel));

        sleep(3000);

        if(!(reportModel.getReportForm().equals(CIOMS_I.getReportForm()) ||
                reportModel.getReportForm().equals(FDA_MEDWATCH_DRUG.getReportForm()))) {
            caseGrid1.verifyRow(getReportModelNew(reportModel, IN_PROGRESS));
        }

        overlay = caseGrid1.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Final Preview")
                .finalPreviewReport(getReportModelNew(reportModel));

        overlay.getReportPageBoxPreviewLayoutFrame()
                .verifyUserIsRestrictedToPreviewReport();

        overlay.closeDraftOverlay();


    }
}
