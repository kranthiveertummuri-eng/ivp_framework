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

public class VerifyNoSubmissionRequiredDisabled_ELEM152153Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel1, reportModel2, reportModel3, reportModel4;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyNoSubmissionRequiredDisabled_ELEM152153Impl(SubmissionsSearchParametersDto searchParameters, List<ReportModel> reportModelList) {
        this.reportModel1 = reportModelList.get(0);
        this.reportModel2 = reportModelList.get(1);
        this.reportModel3 = reportModelList.get(2);
        this.reportModel4=reportModelList.get(3);
        this.searchParameters=searchParameters;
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

        //Verify No Submit Button for the EU BU report with Ready For Review status is disabled
        caseGrid=page.reportSchedulerTableCases().getCaseGrid(searchParameters.getCaseNumber());
        var caseGrid1 = caseGrid
                .verifyRow(getReportModelNew(reportModel1));
        caseGrid1.selectReport(getReportModelNew(reportModel1));
        page
                .reportSchedulerTableCases()

                .verifyNoSubmitButtonDisabled();

        //Verify No Submit Button for the EU BU report with Scheduled status is disabled
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel2));
        caseGrid1.selectReport(getReportModelNew(reportModel2));
        page
                .reportSchedulerTableCases()
                .verifyNoSubmitButtonDisabled();

        //Verify No Submit Button for the EU BU report with Validation Error status is disabled
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();
        caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel3));
        caseGrid1.selectReport(getReportModelNew(reportModel3));
        page
                .reportSchedulerTableCases()
                .verifyNoSubmitButtonDisabled();

        //Verify No Submit Button for the EU BU report with Generation Error status is disabled
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();
        caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel4));
        caseGrid1.selectReport(getReportModelNew(reportModel4));
        page
                .reportSchedulerTableCases()
                .verifyNoSubmitButtonDisabled();
    }
}
