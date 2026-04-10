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

public class VerifyReportGenerationFromReportDetails_ELEM151127Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyReportGenerationFromReportDetails_ELEM151127Impl(SubmissionsSearchParametersDto searchParameters, ReportModel reportModel) {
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
                .fillSearchFields(searchParameters)
                .clickSearchButton();

        //Click and Open a report hyperlink
        //Click on the multifunction button
        //Click on Generate. Verify report status changes to In progress
        var reportPage = page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .openReport(getReportModelNew(reportModel));

        reportPage
                .clickGenerateInSettingGearButton()
                .verifyReportStatusWithWaits("In Progress");

        //Open SM and Search for the case
        UnifiedPageFactory.getNavigationMenu()
                .openSubmissionsItem();
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(searchParameters)
                .clickSearchButton();

        //Verify Report is generated
        page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .waitForButtonChanged(getReportModelNew(reportModel),"Final Preview")
                .verifyFinalPreviewButtonPresent(getReportModelNew(reportModel));


    }
}
