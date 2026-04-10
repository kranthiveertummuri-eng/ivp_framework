package domain.web.featuresimpl.whole_test.promethium_sm;

import com.codeborne.selenide.Selenide;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.picklists.ReportStatusPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.report.IReportPage;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.Map;

import static data.constans.UIStrings.REPORT_TYPE;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.pageobjects.components.caseSubmission.CaseGrid.CaseGridColumns.DOCUMENT_TYPE;

public class VerifyUploadButtonDisabled_ELEM153587Impl extends SubmissionsBaseFeature implements Feature {

    private ReportModel reportModel;
    private ICaseGrid caseGrid;
    private SubmissionsSearchParametersDto searchParameters;
    private IReportSubmissionPage page;
    private IReportPage reportPage;

    public VerifyUploadButtonDisabled_ELEM153587Impl(SubmissionsSearchParametersDto searchParameters, ReportModel reportModel) {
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

        SubmissionsPageFactory.getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(searchParameters)
                .switchOnShowAllToggle()
                .clickSearchButton();

        var caseGrid1 = page
                .reportSubmissionTableCases()
                .getCaseGridWithVersion(searchParameters.getCaseNumber(), "0");

        reportPage= caseGrid1
                .openReport(getReportModelNew(reportModel));

       //Update report status to Scheduled and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.SCHEDULED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to In Progress and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.IN_PROGRESS.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Generation Error and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.GENERATION_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Ready For Review and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.READY_FOR_REVIEW.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Ready For Submission and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.READY_FOR_SUBMISSION.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Rejected and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.REJECTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to No Submission Required and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.NO_SUBMIT.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Transmitted and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMITTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Ack Awaited and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.ACK_AWAITED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Nack Received and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.NEGATIVE_ACK.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Submitted and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.SUBMITTED.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Transmission Error and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMISSION_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Transmission IN Progress and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.TRANSMISSION_IN_PROGRESS.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Ack Error and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.ACK_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

        //Update report status to Validation Error and verify Upload/Delete/Edit is disabled on report page when destinatio bu!=user bu
        APIPageFactory.getAPIUpdate().changeReportStatus(reportId,
                ReportStatusPicklist.VALID_ERROR.getName(), AppUser.CASE_PROCESSING_SUPERVISOR);

        Selenide.refresh();
        Selenide.sleep(10000);

        reportPage
                .verifyUploadButtonDisabled()
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyEditButtonDisabled();

        reportPage
                .clickOnActionButton(Map.of(DOCUMENT_TYPE.getColumn(), "Report Output"))
                .verifyDeleteButtonDisabled();

    }
}
