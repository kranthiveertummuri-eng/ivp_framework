package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.reportrepo.scheduled.ConsumerScheduledReportRepo;

import java.util.List;


public class ScheduledReportHelper {

    public static class ScheduledReport {

        public static CaseModel getCaseModelWithScheduledReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReport();
        }

        public static CaseModel getRandomCaseModelWithScheduledReport() {
            return new ConsumerCaseRecordRepo().getRandomCaseModelWithScheduledReport();
        }

        public static CaseModel getCaseModelWithScheduledReportByStatus(String status) {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReportByStatus(status);
        }

        public static CaseModel getCaseModelWithDataEntryReportByStatus(String status, String outputType) {
            return new ConsumerCaseRecordRepo().getCaseModelWithDataEntryReportByStatus(status, outputType);
        }

        public static CaseModel getCsrCaseModelWithScheduledReport() {
            return new ConsumerCaseRecordRepo().getCsrCaseModelWithScheduledReport();
        }

        public static CaseModel getCaseModelWithScheduledReportWithGenerationErrorStatus() {
            return new ConsumerCaseRecordRepo().getCaseModelWithScheduledReportWithGenerationErrorStatus();
        }

        public static CaseModel getReportWithCategoryReportModel(String reportCategory) {
            return new ConsumerCaseRecordRepo().createReportWithCategoryReportModel(reportCategory);
        }

        public static CaseModel getCaseReportsByReportForm(String reportForm) {
            return new ConsumerCaseRecordRepo().createReportsByReportForm(reportForm);
        }

        public static List<String> getScheduledReportsNameByDestination(String destination) {
            return new ConsumerScheduledReportRepo().getScheduledReportsNameByDestinationId(destination);
        }

        public static List<String> getScheduledReportsNameByDestinations(List<String> destination) {
            return new ConsumerScheduledReportRepo().getScheduledReportsNameByDestinationsId(destination);
        }

        public static List<ReportModel> getScheduledDraftReportsByCaseId(String caseId) {
            return new ConsumerScheduledReportRepo().getDraftReportsByCaseId(caseId);
        }

        public static List<ReportModel> getScheduledReportsByCaseId(String caseId) {
            return new ConsumerScheduledReportRepo().getReportsByCaseId(caseId);
        }

        public static List<ReportModel> getScheduledReportsForDataEntryCase(String caseId) {
            return new ConsumerScheduledReportRepo().getReportsByCaseIdForDataEntryCase(caseId);
        }

        public static List<String> getScheduledReportDestinations() {
            return new ConsumerScheduledReportRepo().getScheduledReportDestinations();
        }

        public static String getDestinationById(String destinationId) {
            return new ConsumerScheduledReportRepo().getReportDestinationByDestinationId(destinationId);
        }

        public static List<String> getScheduledReportProduct() {
            return new ConsumerScheduledReportRepo().getScheduledReportProduct();
        }

        public static List<String> getScheduledReportsNameByProduct(String product) {
            return new ConsumerScheduledReportRepo().getScheduledReportsNameByProduct(product);
        }

        public static List<String> getScheduledReportsNameByProducts(List<String> destination) {
            return new ConsumerScheduledReportRepo().getScheduledReportsNameByProducts(destination);
        }

        public static List<String> getScheduledReportForm() {
            return new ConsumerScheduledReportRepo().getScheduledReportForm();
        }

        public static String getReportFormNameById(String reportFormId) {
            return new ConsumerScheduledReportRepo().getReportFormNameByReportFormId(reportFormId);
        }

        public static String getReportStatusNameById(String reportStatusId) {
            return new ConsumerScheduledReportRepo().getReportStatusNameByStatusId(reportStatusId);
        }

        public static List<String> getScheduledReportsNameByReportForms(List<String> reportForm) {
            return new ConsumerScheduledReportRepo().getScheduledReportsNameByReportForms(reportForm);
        }

        public static List<String> getScheduledReportsNameByReportForm(String reportForm) {
            return new ConsumerScheduledReportRepo().getReportsNameByReportForm(reportForm);
        }

        public static List<String> getScheduledReportsNameByStatuses(List<String> reportStatus) {
            return new ConsumerScheduledReportRepo().getReportsNameByStatuses(reportStatus);
        }

        public static List<String> getScheduledReportsNameByStatus(String reportStatus) {
            return new ConsumerScheduledReportRepo().getReportNameByStatus(reportStatus);
        }

        public static List<String> getScheduledReportStatus() {
            return new ConsumerScheduledReportRepo().getScheduledReportStatus();
        }
    }
}