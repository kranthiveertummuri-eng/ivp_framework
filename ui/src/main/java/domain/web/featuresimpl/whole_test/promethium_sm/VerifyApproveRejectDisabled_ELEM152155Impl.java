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

public class VerifyApproveRejectDisabled_ELEM152155Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyApproveRejectDisabled_ELEM152155Impl(SubmissionsSearchParametersDto searchParameters, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.searchParameters = searchParameters;
    }

    @Override
    public void init() {
        openReportSchedulerPage();
        page = SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public void execute() {
        //Open SM and Search for the case
        UnifiedPageFactory.getNavigationMenu()
                .openSubmissionsItem();
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        //Verify Approve and Reject buttons are disabled for different BU cases
        caseGrid = page.reportSchedulerTableCases().getCaseGrid(searchParameters.getCaseNumber());
        caseGrid
                .verifyRow(getReportModelNew(reportModel))
                .selectReport(getReportModelNew(reportModel));
        page
                .reportSchedulerTableCases()
                .verifyApproveButtonDisabled()
                .clickSettings()
                .verifyRejectButtonDisabled();
    }
}
