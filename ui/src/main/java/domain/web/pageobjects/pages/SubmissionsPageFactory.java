package domain.web.pageobjects.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.*;
import domain.web.pageobjects.components.caseprocessing.CsrNavigationPanel;
import domain.web.pageobjects.components.caseprocessing.ICsrNavigationPanel;
import domain.web.pageobjects.overlays.submissions.ISubmissionsSchedulerOverlay;
import domain.web.pageobjects.overlays.submissions.SubmissionsSchedulerOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.ApproveOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IApproveOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IRejectionOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.RejectionOverlay;
import domain.web.pageobjects.overlays.submissions.reportscheduler.*;
import domain.web.pageobjects.overlays.submissions.reportsubmission.*;
import domain.web.pageobjects.overlays.submissions.reportsubmission.ICSRAttachmentSelectionConfirmationOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IICSRAttachmentSelectionConfirmationOverlay;
import domain.web.pageobjects.overlays.submissions.submissiontracking.IReportAckStatusOverlay;
import domain.web.pageobjects.overlays.submissions.submissiontracking.IReportViewerOverlay;
import domain.web.pageobjects.overlays.submissions.submissiontracking.ReportAckStatusOverlay;
import domain.web.pageobjects.overlays.submissions.submissiontracking.ReportViewerOverlay;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IRegulatoryReportPage;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.RegulatoryReportPage;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.ReportListPage;
import domain.web.pageobjects.pages.salesforce.IToastMessage;
import domain.web.pageobjects.pages.salesforce.ToastMessage;
import domain.web.pageobjects.pages.submissions.ISubmissionsPage;
import domain.web.pageobjects.pages.submissions.SubmissionsPage;
import domain.web.pageobjects.pages.submissions.report.*;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import domain.web.pageobjects.pages.submissions.reportsubmission.ReportSubmissionPage;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerTableCases;
import domain.web.pageobjects.pages.submissions.repostscheduler.ReportSchedulerCaseList;
import domain.web.pageobjects.pages.submissions.repostscheduler.ReportSchedulerTableCases;
import domain.web.pageobjects.pages.submissions.submissionsworklist.ISubmissionsWorklistPage;
import domain.web.pageobjects.pages.submissions.submissionsworklist.SubmissionsWorklistPage;
import domain.web.pageobjects.pages.submissions.submissiontracking.ISubmissionTrackingPage;
import domain.web.pageobjects.pages.submissions.submissiontracking.SubmissionTrackingPage;
import domain.web.pageobjects.pages.submissions.summary.CaseSubmissionSummary;
import domain.web.pageobjects.pages.submissions.summary.ICaseSubmissionSummary;
import org.openqa.selenium.support.PageFactory;

import static domain.web.pageobjects.pages.PageFactory.wrap;


public class SubmissionsPageFactory extends PageFactory {
    public static ISubmissionsPage getSubmissionsPage() {
        return wrap(new SubmissionsPage(), ISubmissionsPage.class);
    }
    public static ISubmissionsSchedulerOverlay getSubmissionsSchedulerOverlay() {
        return wrap(new SubmissionsSchedulerOverlay(), ISubmissionsSchedulerOverlay.class);
    }

    public static IReportSchedulerCaseList getReportSchedulerCaseList(IReportSchedulerCaseList reportSchedulerCaseList) {
        return wrap(reportSchedulerCaseList, IReportSchedulerCaseList.class);
    }

    public static IReportSchedulerCaseList getReportSchedulerCaseList() {
        return wrap(new ReportSchedulerCaseList(), IReportSchedulerCaseList.class);
    }

    public static <T> IReportSchedulerTableCases<T> getReportSchedulerTableCases(T page, SelenideElement parent) {
        return wrap(new ReportSchedulerTableCases<>(page, parent), IReportSchedulerTableCases.class);
    }

    public static <T> IReportSchedulerTableCases<T> getReportSchedulerTableCases(IReportSchedulerTableCases<T> reportSchedulerTableCases) {
        return wrap(reportSchedulerTableCases, IReportSchedulerTableCases.class);
    }

    public static <T> ISearch<T> getSearch(T page, SelenideElement parent) {
        return wrap(new Search<>(page, parent).verifyExpandButtonExist(), ISearch.class);
    }

    public static <T> ISearch<T> getSearch(ISearch<T> search) {
        return wrap(search, ISearch.class);
    }

    public static <T> IDropDownMenu<T> getDropDownMenu(T page, SelenideElement parent) {
        return wrap(new DropDownMenu<>(parent, page), IDropDownMenu.class);
    }

    public static ISubmissionsWorklistPage getSubmissionsWorklistPage() {
        return wrap(new SubmissionsWorklistPage(), ISubmissionsWorklistPage.class);
    }

    public static <T> ISearch<T> getSMWSearch(T page, SelenideElement parent) {
        return wrap(new Search<>(page, parent), ISearch.class);
    }

    public static ISubmissionsWorklistPage getSubmissionsWorkliistPage(ISubmissionsWorklistPage submissionsWorkliistPage) {
        return wrap(submissionsWorkliistPage, ISubmissionsWorklistPage.class);
    }

    public static <T> IWorkListPagination<T> getWorkListPagination(T page, SelenideElement parent) {
        return wrap(new WorkListPagination<>(page, parent), IWorkListPagination.class);
    }

    public static INoSubmissionOverlay getNoSubmissionOverlay() {
        return wrap(new NoSubmissionOverlay(), INoSubmissionOverlay.class);
    }

    public static <T> ICaseGrid<T> getCaseGrid(T page, SelenideElement parent) {
        return wrap(new CaseGrid<>(page, parent), ICaseGrid.class);
    }

    public static <T> ICaseGrid<T> getCaseGrid(ICaseGrid<T> caseGrid) {
        return wrap(caseGrid, ICaseGrid.class);
    }

    public static <T> IPagination<T> getPagination(IPagination<T> pagination) {
        return wrap(pagination, IPagination.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IWorkListPagination<T> getPagination(IWorkListPagination<T> pagination) {
        return wrap(pagination, IWorkListPagination.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IPagination<T> getPagination(T page, SelenideElement parent) {
        return wrap(new Pagination<>(page, parent), IPagination.class);
    }

    public static IReportSubmissionPage getReportSubmissionPage(IReportSubmissionPage reportSubmissionPage) {
        return wrap(reportSubmissionPage, IReportSubmissionPage.class);
    }

    public static IReportSubmissionPage getReportSubmissionPage() {
        return wrap(new ReportSubmissionPage(), IReportSubmissionPage.class);
    }

    public static IManualSubmissionOverlay getManualSubmissionOverlay() {
        return wrap(new ManualSubmissionOverlay(), IManualSubmissionOverlay.class);
    }

    public static ISubmitJustificationOverlay getSubmitJustificationOverlay() {
        return wrap(new SubmitJustificationOverlay(), ISubmitJustificationOverlay.class);
    }

    public static IICSRAttachmentSelectionConfirmationOverlay getICSRAttachmentSelectionConfirmationOverlay() {
        return wrap(new ICSRAttachmentSelectionConfirmationOverlay(), IICSRAttachmentSelectionConfirmationOverlay.class);
    }

    public static <T> ISearchOverlay<T> getSearchOverlay(T page, SelenideElement parent, String title) {
        return wrap(new SearchOverlay<>(page, parent, title), ISearchOverlay.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ISearchOverlay<T> getSearchOverlay(ISearchOverlay<T> searchOverlay) {
        return wrap(searchOverlay, ISearchOverlay.class);
    }

    public static <T> IDatePicker<T> getDatePicker(T page) {
        return wrap(new DatePicker<>(page), IDatePicker.class);
    }

    public static IDateTypeOverlay getDateTypeOverlay() {
        return wrap(new DateTypeOverlay(), IDateTypeOverlay.class);
    }
    public static IReportConfigurationOverlay getReportConfigurationOverlay() {
        return wrap(new ReportConfigurationOverlay(), IReportConfigurationOverlay.class);
    }

    public static IReportOverlay getWrappedReportOverlay() {
        return wrap(new ReportOverlay(), IReportOverlay.class);
    }

    public static IGenerationErrorOverlay getNewGenerationErrorOverlay() {
        return wrap(new GenerationErrorOverlay(), IGenerationErrorOverlay.class);
    }

    public static ITransmissionErrorOverlay getTransmissionErrorOverlay() {
        return wrap(new TransmissionErrorOverlay(), ITransmissionErrorOverlay.class);
    }

    public static IDraftReportPreviewOverlay getDraftReportPreviewOverlay() {
        return wrap(new DraftReportPreviewOverlay(), IDraftReportPreviewOverlay.class);
    }

    public static IReportPage getReportPage() {
        return wrap(new ReportPage(), IReportPage.class);
    }

    public static IValidationErrorOverlay getValidationErrorOverlay() {
        return wrap(new ValidationErrorOverlay(), IValidationErrorOverlay.class);
    }

    public static IReportAckStatusOverlay getReportAckStatusOverlay() {
        return wrap(new ReportAckStatusOverlay(), IReportAckStatusOverlay.class);
    }

    public static IReportPreviewOverlay getReportPreviewOverlay() {
        return wrap(new ReportPreviewOverlay(), IReportPreviewOverlay.class);
    }

    public static IEmailSubmissionOverlay getEmailSubmissionOverlay() {
        return wrap(new EmailSubmissionOverlay(), IEmailSubmissionOverlay.class);
    }

    public static ICSRAttachmentSelectionOverlay getICSRAttachmentSelectionOverlay() {
        return wrap(new CSRAttachmentSelectionOverlay(), ICSRAttachmentSelectionOverlay.class);
    }

    public static IAddJustificationOverlay getAddJustificationOverlay() {
        return wrap(new AddJustificationOverlay(), IAddJustificationOverlay.class);
    }

    public static IReportUpdateJustificationOverlay getReportUpdateJustificationOverlay() {
        return wrap(new ReportUpdateJustificationOverlay(), IReportUpdateJustificationOverlay.class);
    }

    public static IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame() {
        return wrap(new ReportPageBoxPreviewLayoutFrame(), IReportPageBoxPreviewLayoutFrame.class);
    }

    public static IReportLayoutPage getReportLayoutPage() {
        return wrap(new ReportLayoutPage(), IReportLayoutPage.class);
    }

    public static IReportLayoutFrame getReportLayoutFrame() {
        return wrap(new ReportLayoutFrame(), IReportLayoutFrame.class);
    }

    public static ISubmissionTrackingPage getSubmissionTracking() {
        return wrap(new SubmissionTrackingPage(), ISubmissionTrackingPage.class);
    }

    public static ICaseSubmissionSummary getSummaryPage() {
        return wrap(new CaseSubmissionSummary(), ICaseSubmissionSummary.class);
    }

    public static IToastMessage getToastMessageComponent() {
        return wrap(new ToastMessage(), IToastMessage.class);
    }

    public static <T> INewPicklist<T> getPicklist(INewPicklist<T> newPicklist) {
        return wrap(newPicklist, INewPicklist.class);
    }

    public static <T> INewPicklist<T> getPicklist(T page, SelenideElement parent) {
        return wrap(new NewPicklist<>(parent, page), INewPicklist.class);
    }

    public static <T> INewPicklist<T> getPicklist(T page, SelenideElement parent, String picklistName) {
        return wrap(new NewPicklist<>(parent, page, picklistName), INewPicklist.class);
    }

    public static <T> IReportViewerOverlay<T> getRepotViewerOverlay(T page) {
        return wrap(new ReportViewerOverlay<>(page), IReportViewerOverlay.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IReportViewerOverlay<T> getRepotViewerOverlay(IReportViewerOverlay<T> reportViewerOverlay) {
        return wrap(reportViewerOverlay, IReportViewerOverlay.class);
    }

    public static <T> IReportListPage<T> getReportListPage() {
        return wrap(new ReportListPage(), IReportListPage.class);
    }

    public static IRegulatoryReportPage expeditedReportsTab() {
        return wrap(new RegulatoryReportPage(), IRegulatoryReportPage.class);
    }

    public static ICsrNavigationPanel getNavigationPanel(){
        return wrap(new CsrNavigationPanel(), ICsrNavigationPanel.class);
    }

    public static IApproveOverlay getApproveOverlay(){
        return wrap(new ApproveOverlay(), IApproveOverlay.class);
    }

    public static IRejectionOverlay getRejectionOverlay(){
        return wrap(new RejectionOverlay(), IRejectionOverlay.class);
    }

}


