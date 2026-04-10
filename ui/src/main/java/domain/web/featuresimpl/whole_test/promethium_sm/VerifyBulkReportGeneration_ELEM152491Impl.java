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

import static data.enums.casesubmission.Status.*;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifyBulkReportGeneration_ELEM152491Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel1, reportModel2, reportModel3;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyBulkReportGeneration_ELEM152491Impl(SubmissionsSearchParametersDto searchParameters, List<ReportModel> reportModelList) {
        this.reportModel1 = reportModelList.get(0);
        this.reportModel2 = reportModelList.get(1);
        this.reportModel3 = reportModelList.get(2);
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
                .fillSearchFields(searchParameters)
                .clickSearchButton();

        //Select all reports and click on Generate from the multifunction dropdown.
        //Verify Final preview is generated only for US BU reports
        var caseGrid1 = page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .verifyRow(getReportModelNew(reportModel1, SCHEDULER))
                .selectReport(getReportModelNew(reportModel1))
                .selectReport(getReportModelNew(reportModel2))
                .selectReport(getReportModelNew(reportModel3));

        page
                .reportSchedulerTableCases()
                .generate();

        caseGrid1.verifyFinalPreviewReportIsGenerated(getReportModelNew(reportModel1));
        caseGrid1.verifyFinalPreviewReportIsGenerated(getReportModelNew(reportModel2));
        caseGrid1.verifyFinalPreviewReportIsGenerated(getReportModelNew(reportModel3));
    }
}
