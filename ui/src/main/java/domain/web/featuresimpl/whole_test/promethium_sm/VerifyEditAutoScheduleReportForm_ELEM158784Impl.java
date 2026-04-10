package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.submissions.reportScheduler.MoveiScheduleStatusToComplete;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.Destination.FDA;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifyEditAutoScheduleReportForm_ELEM158784Impl extends SubmissionsBaseFeature implements Feature {

    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSchedulerCaseList page;

    public VerifyEditAutoScheduleReportForm_ELEM158784Impl(SubmissionsSearchParametersDto searchParameters) {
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

        //Edit report and verify row
        page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .verifyRow(getReportModelNew(getReportModel_FDA()))
                .clickActionButtonInRow(getReportModelNew(getReportModel_FDA()))
                .edit();

        SubmissionsPageFactory.getWrappedReportOverlay()
                .fillReportDetails(getReportModel_FDAMedwatch())
                .save();

        SubmissionsPageFactory.getReportUpdateJustificationOverlay()
                .setUpdateJustificationReason("Test Update")
                .save();

        page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .verifyRow(getReportModelNew(getReportModel_FDAMedwatch()))
                .verifyRowMissing(getReportModelNew(getReportModel_FDA()));

        //Trigger iSchedule Again and verify FDA report is added again
        new MoveiScheduleStatusToComplete(searchParameters.getCaseNumber()).execute();

        //Open SM and Search for the case
        UnifiedPageFactory.getNavigationMenu()
                .openSubmissionsItem();
        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(searchParameters)
                .clickSearchButton();

        page
                .reportSchedulerTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0")
                .verifyRow(getReportModelNew(getReportModel_FDA()))
                .verifyRow(getReportModelNew(getReportModel_FDAMedwatch()));

    }

    public ReportModel getReportModel_FDA() {
        return new ReportModelBuilder()
                .destination(FDA.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .build();
    }

    public ReportModel getReportModel_FDAMedwatch() {
        return new ReportModelBuilder()
                .destination(FDA.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

}
