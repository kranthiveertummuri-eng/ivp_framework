package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.util.List;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifyApproveRejectEnabled_ELEM152154Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private IReportSchedulerCaseList page;
    private String caseNumber;

    public VerifyApproveRejectEnabled_ELEM152154Impl(String caseNumber, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
        page=SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public void execute() {
        caseGrid=SubmissionsPageFactory.getReportSubmissionPage().reportSubmissionTableCases().getCaseGrid(caseNumber);

        caseGrid
                .verifyRow(getReportModelNew(reportModel))
                .selectReport(getReportModelNew(reportModel));
        page
                .reportSchedulerTableCases()
                .clickApprove()
                .verifyCommentSectionVisible()
                .cancel();

        page
                .reportSchedulerTableCases()
                .clickReject()
                .verifyCommentSectionIsVisible()
                .cancel();
    }
}
