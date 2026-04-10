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

public class VerifyGenerateFinalEnabled_ELEM152071Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel1, reportModel2, reportModel3;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyGenerateFinalEnabled_ELEM152071Impl(SubmissionsSearchParametersDto searchParameters, List<ReportModel> reportModelList) {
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

        //Generate FINAL Report for 1st report and verify status is changed to In Progress
        var caseGrid1 = page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .verifyRow(getReportModelNew(reportModel1, SCHEDULER));

        caseGrid1.finalReport(getReportModelNew(reportModel1));
        caseGrid1.verifyFinalPreviewButtonPresent(getReportModelNew(reportModel1));

        //Regenerate report with validation error status and verify final report is generated
        caseGrid1
                .verifyRow(getReportModelNew(reportModel2, SCHEDULER))
                .selectReport(getReportModelNew(reportModel2));
        page
                .reportSchedulerTableCases()
                .generate();

        caseGrid1.verifyFinalPreviewButtonPresent(getReportModelNew(reportModel2));

        //Regenerate report with generation error status and verify status is changed to In Progress
        caseGrid1
                .waitForStatusChanged(getReportModelNew(reportModel3), GENERATION_ERROR.getStatus())
                .openGenerationErrorModalOverlay(getReportModelNew(reportModel3))
                .regenerateReport();
        caseGrid1.verifyFinalPreviewButtonPresent(getReportModelNew(reportModel3));
    }
}
