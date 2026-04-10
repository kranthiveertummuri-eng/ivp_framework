package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.approvalrequired.ConsumerApprovalRequiredReportRepo;
import repository.reportrepo.scheduled.ConsumerScheduledReportRepo;

import java.util.List;

public class CaseHelper implements IDataHelper {

    public static class Case {

        public static CaseModel getCaseWithClosedState(){
            return new ConsumerCaseRecordRepo().getCaseModelWithClosedCaseState();
        }

        public static CaseModel getCaseWithArchivedState(){
            return new ConsumerCaseRecordRepo().getCaseModelWithArchivedState();
        }

        public static CaseModel getCaseWithScheduledReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReport();
        }

        public static CaseModel getCaseScheduledReportWithoutDestination(String destination) {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReportWithoutDestination(destination);
        }

        public static CaseModel getCaseModelWithoutDestination(String destination) {
            return new ConsumerCaseRecordRepo().getCaseModelWithoutDestination(destination);
        }

        public static CaseModel getCaseModelWithScheduledReportByCaseVersionAndMRDWithoutDestination(String destination, String version, String hour) {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReportByCaseVersionAndMRDWithoutDestination(destination, version, hour);
        }

        public static CaseModel getSuspectRecordsForDataEntryCases() {
            return new ConsumerCaseRecordRepo().getSuspectRecordsForDataEntryCases();
        }

        public static CaseModel getCaseWithReportDueDate() {
            return new ConsumerCaseRecordRepo().getCaseWithReportDueDate();
        }

        public static CaseModel getCaseWithReportDueSoon() {
            return new ConsumerCaseRecordRepo().getCaseWithReportDueSoon();
        }

        public static CaseModel getCaseWithReportOverdue() {
            return new ConsumerCaseRecordRepo().getCaseWithReportOverdue();
        }

        public static CaseModel getCaseWithReportEarly() {
            return new ConsumerCaseRecordRepo().getCaseWithReportEarly();
        }

        public static CaseModel getCaseWithReportOnTime() {
            return new ConsumerCaseRecordRepo().getCaseWithReportOnTime();
        }

        public static CaseModel getCaseWithReportLate() {
            return new ConsumerCaseRecordRepo().getCaseWithReportLate();
        }

        public static CaseModel getCaseWithReportSubmissionDateEqualsToDueDate() {
            return new ConsumerCaseRecordRepo().getCaseWithReportSubmissionDateEqualsToDueDate();
        }

        public static CaseModel getCaseWithReportSubmissionDateEqualsToDueDateWithNegativeACK() {
            return new ConsumerCaseRecordRepo().getCaseWithReportSubmissionDateEqualsToDueDateWithNegativeACK();
        }

        public static CaseModel getCaseWithReportSubmissionDateIsAfterDueDate() {
            return new ConsumerCaseRecordRepo().getCaseWithReportSubmissionDateIsAfterDueDate();
        }

        public static CaseModel getCaseWithReportSubmissionDateIsAfterDueDateWithNegativeACK() {
            return new ConsumerCaseRecordRepo().getCaseWithReportSubmissionDateIsAfterDueDateWithNegativeACK();
        }

        public static CaseModel getCaseWithReportNoSubmissionRequired() {
            return new ConsumerCaseRecordRepo().getCaseWithReportNoSubmissionRequired();
        }

        public static CaseModel getSuspectRecordsForSubmissionCases() {
            return new ConsumerCaseRecordRepo().getSuspectRecordsForSubmissionCases();
        }


        public static CaseModel getFullLoadedCase() {
            return new ConsumerCaseRecordRepo().getFullLoadCaseForCopy();
        }

        public static CaseModel getFullLoadedCaseForE2B() {
            return new ConsumerCaseRecordRepo().getFullLoadCaseForE2BCopy();
        }

        public static CaseModel getCaseForCiomsAndMedwatchReportGeneration() {
            return new ConsumerCaseRecordRepo().getCaseForCiomsAndMedwatchReportGeneration();
        }

        public static CaseModel getCaseWithNonSuspectScheduledReport() {
            return new ConsumerCaseRecordRepo().getNotSuspectCaseModelWithScheduledReport();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionReport();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModel() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionNonE2BRecordModel();
        }

        public static CaseModel getCaseByCaseID(String caseID){
            return new ConsumerCaseRecordRepo().getCaseByCaseId(caseID);
        }

        public static String getCaseIdByCsrNumber(String csrNumber){
            return new ConsumerCaseRecordRepo().getCaseIdByCsrNumber(csrNumber);
        }

        public static CaseModel getCaseModelWithReadyForSubmissionE2BRecordWithFinalDocModel() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionE2BRecordWithFinalDocModel();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName();
        }

        public static List<CaseModel> getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName(int reportCounts) {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName(reportCounts);
        }

        public static List<String> getDocsForInclusionInFinalReports(String caseId) {
            return new ConsumerCaseRecordRepo().getDocsForInclusionInFinalReports(caseId);
        }

        public static List<String> getReportDocs(String caseId) {
            return new ConsumerCaseRecordRepo().getReportDocs(caseId);
        }

        public static List<String> getLicenseNamesByCode(String licenseCode) {
            return new ConsumerCaseRecordRepo().getLicenseNamesByCode(licenseCode);
        }

        public static List<CaseModel> getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(int reportCounts) {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(reportCounts);
        }

        public static CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList();
        }

        public static CaseModel getCaseModelWithSubmissionReportModelByReportForm(String reportForm) {
            return new ConsumerCaseRecordRepo().getSubmissionReportModelByReportForm(reportForm);
        }

        public static CaseModel getSubmissionTrackingReportModelByDocumentType(String reportForm) {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingReportModelByDocumentType(reportForm);
        }

        public static ReportModel getSubmissionTrackingReportModelByCaseNumber(String caseNumber) {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingReportModelByCaseNumber(caseNumber);
        }

        public static ReportModel getSubmissionTrackingReportModelByCaseNumberForEUUser(String caseNumber) {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingReportModelByCaseNumberForEUUser(caseNumber);
        }

        public static ReportModel getInitialCaseModelByCaseNumber(String caseNumber) {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingReportModelByCaseNumber(caseNumber);
        }

        public static CaseModel getReadyForSubmissionE2BRecordWithTestReportFormNameDueDateBeforeToday(String reportForm) {
            return new ConsumerCaseRecordRepo().getReadyForSubmissionE2BRecordWithTestReportFormNameDueDateBeforeToday(reportForm);
        }

        public static CaseModel getReadyForSubmissionE2BRecordWithTestReportFormNameModelList(String reportForm) {
            return new ConsumerCaseRecordRepo().getReadyForSubmissionE2BRecordWithTestReportFormNameModelList(reportForm);
        }

        public static CaseModel getSubmissionTrackingRecordByReportFormAndTime(String reportForm, String dateType, String hour) {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingCaseByReportFormAndTime(reportForm, dateType, hour);
        }

        public static CaseModel getCaseModelWithReportWithDocumentDateAttachedModelList(String reportForm, String dateType, String hour) {
            return new ConsumerCaseRecordRepo().getCaseWithReportWithDocumentDateAttachedModelList(reportForm, dateType, hour);
        }

        public static List<String> getCaseModelWithCountries(List<String> caseCountry) {
            return new ConsumerCaseRecordRepo().getCasesWithCountries(caseCountry);
        }

        public static List<String> getCaseCountriesForReadyForSubmissionReport() {
            return new ConsumerCaseRecordRepo().getCaseCountriesForReadyForSubmissionReport();
        }

        public static List<String> getCaseCountriesByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getCaseCountriesByCsrNumbers(csrNumbers);
        }

        public static List<String> getCasesStatusByCsrNumbers(String csrNumbers, String status) {
            return new ConsumerCaseRecordRepo().getCasesStatusByCsrNumbers(csrNumbers, status);
        }

        public static List<String> getCasesLocalReceiptDateByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getCasesLocalReceiptDateByCsrNumbers(csrNumbers);
        }

        public static List<String> getCasesManufacturerReceiptDateByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getCasesManufacturerReceiptDateByCsrNumbers(csrNumbers);
        }

        public static List<String> getReportsTransmittedDateByCsrNumbers(String csrNumber, String reportName) {
            return new ConsumerCaseRecordRepo().getReportsTransmittedDateByCsrNumbers(csrNumber, reportName);
        }

        public static List<String> getReportsCentralDateByCsrNumbers(String csrNumber, String reportName) {
            return new ConsumerCaseRecordRepo().getReportsCentralDateByCsrNumbers(csrNumber, reportName);
        }

        public static List<String> getMrdByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getMrdByCsrNumbers(csrNumbers);
        }

        public static List<String> getCrdByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getCrdByCsrNumbers(csrNumbers);
        }

        public static List<String> getReportDueDateByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getReportDueDateByCsrNumbers(csrNumbers);
        }

        public static List<String> getReportNameByCsrNumbers(String csrNumbers) {
            return new ConsumerCaseRecordRepo().getReportNameByCsrNumbers(csrNumbers);
        }

        public static List<String> getCaseModelWithCountry(String caseCountry) {
            return new ConsumerCaseRecordRepo().getCasesWithCountry(caseCountry);
        }

        public static List<String> getApprovalRequiredCasesWithCountry(String caseCountry) {
            return new ConsumerCaseRecordRepo().getApprovalRequiredCasesWithCountry(caseCountry);
        }

        public static List<String> getApprovalRequiredCasesWithCountry(List<String> caseCountry) {
            return new ConsumerCaseRecordRepo().getApprovalRequiredCasesWithCountries(caseCountry);
        }

        public static List<String> getReadyForSubmissionCasesWithCountry(String caseCountry) {
            return new ConsumerCaseRecordRepo().getReadyForSubmissionCasesWithCountry(caseCountry);
        }

        public static List<String> getReadyForSubmissionCasesWithCountries(List<String> caseCountry) {
            return new ConsumerCaseRecordRepo().getReadyForSubmissionCasesWithCountries(caseCountry);
        }

        public static String getDestinationById(String destinationId) {
            return new ConsumerScheduledReportRepo().getReportDestinationByDestinationId(destinationId);
        }

        public static String getDocumentTypeByRecordId(String reportId) {
            return new ConsumerScheduledReportRepo().getDocumentTypeByRecordId(reportId);
        }

        public static String getReportFormNameById(String reportFormId) {
            return new ConsumerScheduledReportRepo().getReportFormNameByFormId(reportFormId);
        }

        public static String getReportStatusNameById(String reportStatusId) {
            return new ConsumerScheduledReportRepo().getReportStatusNameByStatusId(reportStatusId);
        }

        public static List<String> getCaseCountries() {
            return new ConsumerCaseRecordRepo().getCaseCountries();
        }

        public static String getFollowUpCaseNumber() {
            return new ConsumerCaseRecordRepo().getFollowUpCaseNumber();
        }

        public static List<String> getReadyForSubmissionCaseCountries() {
            return new ConsumerCaseRecordRepo().getSubmissionCaseCountries();
        }

        public static List<String> getSubmissionTrackingCaseCountries() {
            return new ConsumerCaseRecordRepo().getSubmissionTrackingCaseCountries();
        }

        public static List<String> getApprovedRequiredCaseCountries() {
            return new ConsumerCaseRecordRepo().getApprovalRequiredCaseCountries();
        }

        public static ReportModel getApprovalReportByCaseNumber(String caseNumber) {
            return new ConsumerApprovalRequiredReportRepo().getReportModelByCaseID(caseNumber);
        }
    }
}