package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.ReportStatus;
import data.picklists.ReportStatusPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.util.List;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifyReportSubmitDisabled_ELEM153820Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSubmissionPage page;

    public VerifyReportSubmitDisabled_ELEM153820Impl(SubmissionsSearchParametersDto searchParameters, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.searchParameters = searchParameters;
    }

    @Override
    public void init() {
        openReportSchedulerPage();
        page = SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public void execute() {
        String reportId = APIPageFactory
                .getCSRReportQuery()
                .getReportIdByCaseNumber(searchParameters.getCaseNumber(), reportModel.getDestination(),
                        reportModel.getReportForm(), AppUser.CASE_PROCESSING_SUPERVISOR);

       //Update report status to Generation error and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.GENERATION_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        var caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Ready For Review and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.READY_FOR_REVIEW.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Rejected and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.REJECTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to No Submission Required and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.NO_SUBMIT.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Transmitted and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMITTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Ack Awaited and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.ACK_AWAITED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to NACK Recieved and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.NEGATIVE_ACK.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Submitted and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.SUBMITTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Transmission Error and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMISSION_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Transmission In Progress and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMISSION_IN_PROGRESS.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Ack Error and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.ACK_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Scheduled and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.SCHEDULED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to In Progress and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.IN_PROGRESS.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

        //Update report status to Validation Error and verify Submit options are disabled
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.VALID_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        openReportSchedulerPage();

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        caseGrid1
                .selectReport(getReportModelNew(reportModel));
        page
                .verifyEmailSubmissionButtonState(true)
                .verifyElectronicSubmitButtonState(true)
                .verifyManualSubmissionButtonState(true);

    }
}
