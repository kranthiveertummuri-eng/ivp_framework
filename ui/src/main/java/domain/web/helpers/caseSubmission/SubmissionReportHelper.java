package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.reportrepo.readyforsubmission.ConsumerSubmissionReportRepo;

import java.util.List;


public class SubmissionReportHelper {

    public static class SubmissionReport {

        public static List<String> getSubmissionReportForm() {
            return new ConsumerSubmissionReportRepo().getSubmissionReportForm();
        }

        public static List<String> getCasesId() {
            return new ConsumerSubmissionReportRepo().getReadyForSubmissionCasesId();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionReport();
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReport();
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportWithAckStatus() {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportWithAckStatus();
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportByAckCode(String ackCode) {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByAckCode(ackCode);
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatus(
                String ackCode,
                String reportStatus) {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatus(
                    ackCode,
                    reportStatus);
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithAckDate(
                String ackCode,
                String reportStatus) {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithAckDate(
                    ackCode,
                    reportStatus);
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithDoc(
                String ackCode,
                String reportStatus) {

            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithDoc(
                    ackCode,
                    reportStatus);
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportBydReportStatusAndForm(
                String reportStatus, String reportForm) {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByReportStatusAndForm(reportStatus,
                    reportForm);
        }

        public static CaseModel getCaseModelWithSubmissionTrackingReportByReportStatus(String reportStatus) {
            return new ConsumerCaseRecordRepo().getCaseModelWithSubmissionTrackingReportByReportStatus(reportStatus);
        }

        public static CaseModel getCaseById(String caseId) {
            return new ConsumerCaseRecordRepo().getSubmissionCaseById(caseId);
        }

        public static CaseModel getCaseByCsrNumber(String csrNumber) {
            return new ConsumerCaseRecordRepo().getSubmissionCaseByCsrNumber(csrNumber);
        }
        public static CaseModel getReportByCaseCsrNumberForAnyTab(String csrNumber) {
            return new ConsumerCaseRecordRepo().getReportByCaseCsrNumberForAnyTab(csrNumber);
        }

        public static ReportModel getReportByCsrNumber(String csrNumber){
            return new ConsumerCaseRecordRepo().getReportByCsrNumber(csrNumber);
        }
        public static ReportModel getReportModelForInitialCaseByCsrNumber(String csrNumber){
            return new ConsumerCaseRecordRepo().getReportModelForInitialCaseByCsrNumber(csrNumber);
        }

        public static ReportModel getReportModelForFollowUpCaseByCsrNumber(String csrNumber, String caseVersionNumber){
            return new ConsumerCaseRecordRepo().getReportModelForFollowUpCaseByCsrNumber(csrNumber, caseVersionNumber);
        }
        public static List<String> getSubmissionReportsNameByDestination(String destination) {
            return new ConsumerSubmissionReportRepo().getSubmissionReportsNameByDestinationId(destination);
        }

        public static List<String> getSubmissionDestinationById(List<String> destination) {
            return new ConsumerSubmissionReportRepo().getSubmissionReportsNameByDestinationsId(destination);
        }

        public static List<String> getSubmissionReportDestinations() {
            return new ConsumerSubmissionReportRepo().getSubmissionReportDestinations();
        }

        public static List<String> getSubmissionReportProduct() {
            return new ConsumerSubmissionReportRepo().getReadyForSubmissionReportProduct();
        }

        public static List<String> getSubmissionReportsNameByProduct(String product) {
            return new ConsumerSubmissionReportRepo().getSubmissionReportsNameByProduct(product);
        }

        public static List<String> getSubmissionReportsNameByProducts(List<String> destination) {
            return new ConsumerSubmissionReportRepo().getSubmissionReportsNameByProducts(destination);
        }

        public static List<String> getSubmissionReportsNameByReportForms(List<String> reportForm) {
            return new ConsumerSubmissionReportRepo().getReportsNameByReportForms(reportForm);
        }

        public static List<String> getSubmissionReportsNameByReportForm(String reportForm) {
            return new ConsumerSubmissionReportRepo().getReportsNameByReportForm(reportForm);
        }

        public static List<String> getSubmissionReportsNameByStatus(String reportStatus) {
            return new ConsumerSubmissionReportRepo().getReportNameByStatus(reportStatus);
        }

        public static List<ReportModel> getReportsByCaseId(String caseId) {
            return new ConsumerSubmissionReportRepo().getReportsByCaseId(caseId);
        }

        public static List<String> getReadyForSubmissionE2BReportsNew() {
            return new ConsumerCaseRecordRepo().getReadyForSubmissionCaseModels();
        }

        public static List<String> getSubmissionReportStatus() {
            return new ConsumerSubmissionReportRepo().getSubmissionReportStatus();
        }
    }
}