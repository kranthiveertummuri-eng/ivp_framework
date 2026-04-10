package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.util.List;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifySubmissionDisabled_ELEM153592Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSubmissionPage page;

    public VerifySubmissionDisabled_ELEM153592Impl(SubmissionsSearchParametersDto searchParameters, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.searchParameters=searchParameters;
    }

    @Override
    public void init() {
        openReportSchedulerPage();
        page = SubmissionsPageFactory.getReportSubmissionPage();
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

        //Verify Email Submission , Electronic Submission and Manual Submission buttons are disabled when
        // Report Destination BU != Current User BU
        caseGrid=page.reportSubmissionTableCases().getCaseGrid(searchParameters.getCaseNumber());

        var caseGrid1 = caseGrid
                .verifyRow(getReportModelNew(reportModel));
        caseGrid1.selectReport(getReportModelNew(reportModel));

        page
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true)
                .verifyEmailSubmissionButtonState(true);

    }
}
