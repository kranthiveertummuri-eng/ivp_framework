package domain.web.helpers.caseSubmission;

import data.models.caseSubmission.CaseModel;
import data.models.sfobjects.RecordModel;
import data.models.sfobjects.ReportDocumentModel;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.reportrepo.scheduled.ConsumerScheduledReportRepo;
import repository.reportrepo.submissiontracking.ConsumerSubmissionTrackingReportRepo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class SubmissionTrackingReportHelper {

    public static class SubmissionTrackingReport {

        public static List<String> getSubmissionTrackingReportForm() {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportForm();
        }

        public static List<String> getSubmissionTrackingReportsNameByDestination(String destination) {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportsNameByDestinationId(
                    destination);
        }

        public static List<String> getSubmissionTrackingDestinationById(List<String> destination) {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportsNameByDestinationsId(
                    destination);
        }

        public static List<String> getSubmissionTrackingReportDestinations() {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportDestinations();
        }

        public static List<String> getSubmissionTrackingReportProduct() {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportProduct();
        }

        public static List<String> getSubmissionTrackingReportsNameByProduct(String product) {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportsNameByProduct(product);
        }

        public static List<String> getSubmissionTrackingReportsNameByProducts(List<String> destination) {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportsNameByProducts(destination);
        }

        public static List<String> getSubmissionTrackingReportsNameByReportForms(List<String> reportForm) {
            return new ConsumerSubmissionTrackingReportRepo().getReportsNameByReportForms(reportForm);
        }

        public static List<String> getSubmissionTrackingReportsNameByReportForm(String reportForm) {
            return new ConsumerSubmissionTrackingReportRepo().getReportsNameByReportForm(reportForm);
        }

        public static List<String> getSubmissionTrackingReportsNameByStatuses(List<String> reportStatus) {
            return new ConsumerSubmissionTrackingReportRepo().getReportsNameByStatuses(reportStatus);
        }

        public static List<String> getSubmissionTrackingReportsNameByStatus(String reportStatus) {
            return new ConsumerSubmissionTrackingReportRepo().getReportNameByStatus(reportStatus);
        }

        public static List<String> getSubmissionTrackingReportStatus() {
            return new ConsumerSubmissionTrackingReportRepo().getSubmissionTrackingReportStatus();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionReportWithDocument() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionReportWithDocument();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionReportWithDocumentType() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionReportWithDocumentType();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionAllDetailsReportModel() {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionAllDetailsReportModel();
        }

        public static CaseModel getCaseModelWithReadyForSubmissionReportByDocumentType(String documentType) {
            return new ConsumerCaseRecordRepo().getCaseModelWithReadyForSubmissionReportByDocumentType(documentType);
        }

        public static ReportDocumentModel getDocumentByRecordIdAndType(String reportId, String documentType) {
            RecordModel recordModel = new ConsumerScheduledReportRepo().getDocumentByRecordIdAndType(reportId, documentType).get(0);
            String addDate = LocalDate.parse(recordModel.getDocumentDateAdded(), DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ")).format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")).toUpperCase();
            return  ReportDocumentModel.builder()
                    .fileName(recordModel.getDocumentFileName())
                    .documentType(recordModel.getReportDocumentType())
                    .dateAdded(addDate)
                    .build();
        }
    }
}