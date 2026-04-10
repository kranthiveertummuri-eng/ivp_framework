package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.reportrepo.approvalrequired.ConsumerApprovalRequiredReportRepo;

import java.util.List;


public class ApprovalRequiredReportHelper {

    public static class ApprovalRequiredReport {

        public static List<String> getApprovalRequiredReportForm() {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportForm();
        }

        public static List<String> getCasesId(String reportForm) {
            return new ConsumerApprovalRequiredReportRepo().getCasesId(reportForm);
        }

        public static List<String> getCasesNumbers() {
            return new ConsumerApprovalRequiredReportRepo().getCasesNumbers();
        }

        public static CaseModel getCaseModelWithApprovalRequiredReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithApprovalRequiredReport();
        }

        public static CaseModel getCaseModelWithApprovalRequiredE2BReport() {
            return new ConsumerCaseRecordRepo().getCaseModelWithApprovalRequiredE2BReport();
        }

        public static CaseModel getScheduledCaseById(String caseId) {
            return new ConsumerCaseRecordRepo().getScheduledCaseById(caseId);
        }

        public static CaseModel getCaseById(String caseId) {
            return new ConsumerCaseRecordRepo().getCaseById(caseId);
        }

        public static CaseModel getCaseByNumber(String caseNumber) {
            return new ConsumerCaseRecordRepo().getCaseByNumber(caseNumber);
        }

        public static ReportModel getReportModelByCaseId(String caseId) {
            return new ConsumerCaseRecordRepo().getReportModelByCaseId(caseId);
        }

        public static ReportModel getReportModelByCaseNumber(String caseNumber) {
            return new ConsumerCaseRecordRepo().getReportModelByCaseNumber(caseNumber);
        }

        public static List<String> getApprovalRequiredReportsNameByDestination(String destination) {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportsNameByDestinationId(destination);
        }

        public static List<String> getApprovalRequiredReportsNameByDestinations(List<String> destination) {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportsNameByDestinationsId(destination);
        }

        public static List<String> getApprovalRequiredReportDestinations() {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportDestinations();
        }

        public static List<String> getApprovalRequiredReportProduct() {
            return new ConsumerApprovalRequiredReportRepo()
                    .getApprovalRequiredReportProduct();
        }

        public static List<String> getApprovalRequiredReportsNameByProduct(String product) {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportsNameByProduct(product);
        }

        public static List<String> getApprovalRequiredReportsNameByProducts(List<String> destination) {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportsNameByProducts(destination);
        }

        public static List<String> getApprovalRequiredReportsNameByReportForms(List<String> reportForm) {
            return new ConsumerApprovalRequiredReportRepo().getReportsNameByReportForms(reportForm);
        }

        public static List<String> getApprovalRequiredReportsNameByReportForm(String reportForm) {
            return new ConsumerApprovalRequiredReportRepo().getReportsNameByReportForm(reportForm);
        }

        public static List<String> getApprovalRequiredReportsNameByStatuses(List<String> reportStatus) {
            return new ConsumerApprovalRequiredReportRepo().getReportsNameByStatuses(reportStatus);
        }

        public static List<String> getApprovalRequiredReportsNameByStatus(String reportStatus) {
            return new ConsumerApprovalRequiredReportRepo().getReportNameByStatus(reportStatus);
        }

        public static List<String> getApprovalRequiredReportStatus() {
            return new ConsumerApprovalRequiredReportRepo().getApprovalRequiredReportStatus();
        }
    }
}