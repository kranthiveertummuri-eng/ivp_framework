package domain.web.pageobjects.overlays.submissions.reportscheduler;


import data.models.caseSubmission.ReportModel;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

public interface IReportOverlay {

    IReportOverlay setReportingDestination(String reportingDestinationToSelect);
    IReportOverlay setReportForm(String reportFormToSelect);
    IReportOverlay setProduct(String productToSelect);
    IReportOverlay selectProductByIndex(int index);
    IReportOverlay setLicenseName(String licenseNameToSelect);
    IReportOverlay selectLicenseByIndex(int index);
    IReportOverlay setReportTimeline(String reportTimelineToSelect);
    IReportOverlay setReportType(String reportTypeToSelect);
    IReportOverlay selectApprovalRequired(boolean approvalRequiredState);
    IReportOverlay selectProtectConfidentiality(boolean protectConfidentialityState);
    IReportSchedulerCaseList save();
    IReportSchedulerCaseList cancel();
    IReportOverlay fillReportDetails(ReportModel reportModel);
    IReportOverlay verifyFieldValuesInReportModal(ReportModel reportModel);
    IReportOverlay verifyMrdDate(String expectedMrdDate);
    IReportOverlay verifyCsrNumber(String expectedCsrNumber);
    IReportOverlay verifyVersionNumber(String expectedVersionNumber);
    IReportOverlay verifyProtectConfidentiality(Boolean expectedState);
    IReportOverlay verifyApprovalRequired(Boolean expectedState);
    IReportOverlay verifyProtectConfidentialityEnabled(Boolean expectedEnableState);
    IReportOverlay verifySaveButtonState(Boolean expectedButtonState);
    String getMrd();
    IReportOverlay verifyWarningAlert(String expectedAlert);
    IReportOverlay verifyWarningAlert();
    IReportOverlay verifyWarningAlertNotExists();
    IReportOverlay verifySaveButtonExists();
    IReportOverlay verifyCancelButtonExists();
    IReportOverlay verifyProtectBlindedInformationEnabled(Boolean expectedEnableState);
    IReportOverlay verifyProtectBlindedInformation(Boolean expectedState);

}
