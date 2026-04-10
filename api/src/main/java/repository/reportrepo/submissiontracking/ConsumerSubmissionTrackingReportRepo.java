package repository.reportrepo.submissiontracking;

import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.RecordModel;
import repository.caserepo.CaseRepository;
import repository.caserepo.ICaseDataRepo;
import repository.reportrepo.CommonReportRepository;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.ITemplateCommonReportRepo;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static data.enums.casesubmission.reportscheduler.ReportForm.E2B;


public class ConsumerSubmissionTrackingReportRepo implements IDataHelper {

    private final ISubmissionTrackingReportDataRepo repository
            = SubmissionTrackingReportRepository.getSubmissionTrackingReportRepository();
    private final ITemplateCommonReportRepo commonRepository = CommonReportRepository.getReportRepository();
    private final ICaseDataRepo caseRepository = CaseRepository.getCaseTemplateReposirory();

    public ReportModel createSubmissionTrackingReportModel() {

        return buildReportModel(getSubmissionTrackingReport());
    }

    public ReportModel createSubmissionTrackingReportModelWithAckStatus() {
        return buildReportModel(getSubmissionTrackingReportWithAckStatus());
    }

    public ReportModel createSubmissionTrackingReportModelByAckCode(String ackCode) {
        return buildReportModel(getSubmissionTrackingReportByAckCode(ackCode));
    }

    public ReportModel createSubmissionTrackingReportModelByAckCodeAndReportStatus(
            String ackCode,
            String reportStatus) {
        return buildReportModel(getSubmissionTrackingReportByAckCodeAndReportStatus(ackCode, reportStatus));
    }

    public ReportModel createSubmissionTrackingReportModelByAckCodeAndReportStatusWithAckDate(
            String ackCode,
            String reportStatus) {
        return buildReportModel(getSubmissionTrackingReportByAckCodeAndReportStatusWithAckDate(ackCode, reportStatus));
    }

    public ReportModel createSubmissionTrackingReportModelByAckCodeAndReportStatusWithDoc(
            String ackCode,
            String reportStatus) {
        return buildReportModel(getSubmissionTrackingReportByAckCodeAndReportStatusWithDoc(ackCode, reportStatus));
    }

    public ReportModel createSubmissionTrackingReportModelByReportStatusAndForm(
            String reportStatus,
            String reportForm) {
        return buildReportModel(getSubmissionTrackingRecordModelByReportStatusAndReportForm(reportStatus, reportForm));
    }

    public ReportModel createSubmissionTrackingReportModelByReportStatus(String reportStatus) {
        return buildReportModel(getSubmissionTrackingRecordModelByReportStatus(reportStatus));
    }

    public List<String> getSubmissionTrackingReportForm() {
        List<String> refReportFormList =  commonRepository.getRefReportFormRecords().stream().map(RecordModel::getId).collect(Collectors.toList());
        return getReportValues(getSubmissionTrackingReportsModel().stream().filter(r -> refReportFormList.contains(r.getReportFormId())).collect(Collectors.toList()), RecordModel::getReportFormId);
    }

    public RecordModel getSubmissionTrackingReport() {
        List<RecordModel> listSubmissionReports = getSubmissionTrackingReportsModel().stream()
                .sorted(Comparator.comparing(RecordModel::getCaseNumberNew))
                .filter(report -> report.getReportDestinationId() != null)
                .collect(Collectors.toList());
        return getRandomRecordModel(listSubmissionReports);
    }

    public RecordModel getSubmissionTrackingReportWithAckStatus() {
        return getRandomRecordModel(getSubmissionTrackingReportsModelWithAckStatus());
    }

    public RecordModel getSubmissionTrackingReportByAckCode(String ackCode) {
        return getRandomRecordModel(getSubmissionTrackingReportModelByAckCode(ackCode));
    }

    public RecordModel getSubmissionTrackingReportByAckCodeAndReportStatus(String ackCode, String reportStatus) {
        return getRandomRecordModel(getSubmissionTrackingReportModelByAckCodeAndReportStatus(ackCode, reportStatus));
    }

    public RecordModel getSubmissionTrackingReportByAckCodeAndReportStatusWithAckDate(String ackCode, String reportStatus) {
        return getRandomRecordModel(getSubmissionTrackingReportModelByAckCodeAndReportStatusWithAckDate(ackCode, reportStatus));
    }

    public RecordModel getSubmissionTrackingReportByAckCodeAndReportStatusWithDoc(String ackCode, String reportStatus) {
        return getRandomRecordModel(getSubmissionTrackingReportModelByAckCodeAndReportStatusWithDoc(
                ackCode,
                reportStatus));
    }

    public RecordModel getSubmissionTrackingRecordModelByReportStatusAndReportForm( String reportStatus, String reportForm) {
        return getRandomRecordModel(getSubmissionTrackingReportModelByReportStatusAndReportForm(reportStatus, reportForm));
    }

    public ReportModel getSubmissionTrackingReportByDocumentType(String documentType) {
        return buildReportModel(getRandomRecordModel(getSubmissionTrackingByDocumentType(documentType)));
    }

    public ReportModel getSubmissionTrackingReportCaseNumber(String caseNumber) {
        return buildReportModel(getRandomRecordModel(getSubmissionTrackingReportByCaseNumber(caseNumber)));
    }

    public RecordModel getSubmissionTrackingRecordModelByReportStatus(String reportStatus) {
     List<RecordModel> submissionTrackingReports = getSubmissionTrackingReportModelByReportStatus(reportStatus)
                .stream()
                .sorted(Comparator.comparing(RecordModel::getCaseNumberNew))
                .filter(report -> report.getReportDestinationId() != null)

                .collect(Collectors.toList());
        return getRandomRecordModel(submissionTrackingReports);
        //return submissionTrackingReports.get(submissionTrackingReports.size()-1);
    }

    public List<String> getSubmissionTrackingCasesIdByReportsStatuses() {
        return getSubmissionTrackingReportsModel().stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getSubmissionTrackingReportDestinations() {
        return getReportValues(getSubmissionTrackingReportsModel(), RecordModel::getReportDestinationId);
    }

    public List<String> getSubmissionTrackingReportProduct() {
        List<String> refProductsList = commonRepository.getRefProductsRecords().stream().map(RecordModel::getProductName).distinct().collect(Collectors.toList());
        return getRandomElementsFromList(refProductsList, 2);
    }

    public List<String> getReportsNameByReportForm(String reportForm) {
        return getReportsNames(
                repository.getSubmissionTrackingReports(),
                recordModel -> recordModel.getReportFormId() != null &&
                        recordModel.getReportFormId().equals(reportForm));
    }

    public List<String> getReportsNameByReportForms(List<String> reportForm) {
        return reportForm.stream()
                .map(this::getReportsNameByReportForm)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<String> getReportNameByStatus(String statusId) {
        return getReportsNames(
                repository.getSubmissionTrackingReports(),
                recordModel -> recordModel.getReportStatusId() != null &&
                        recordModel.getReportStatusId().equals(statusId));
    }

    public List<String> getReportsNameByStatuses(List<String> statusId) {
        return statusId.stream().map(this::getReportNameByStatus).flatMap(List::stream).collect(Collectors.toList());
    }

    public List<String> getSubmissionTrackingReportStatus() {
        return getReportValues(getSubmissionTrackingReportsModel(), RecordModel::getReportStatusId);
    }

    public List<String> getSubmissionTrackingReportsNameByDestinationId(String destinationId) {
        return getReportsNames(
                repository.getSubmissionTrackingReports(),
                recordModel -> recordModel.getReportDestinationId() != null &&
                        recordModel.getReportDestinationId().equals(destinationId));
    }

    public List<String> getSubmissionTrackingReportsNameByDestinationsId(List<String> destinationId) {
        return destinationId.stream()
                .map(this::getSubmissionTrackingReportsNameByDestinationId)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<String> getSubmissionTrackingReportsNameByProduct(String product) {
        return getReportsNames(
                repository.getSubmissionTrackingReports(),
                recordModel -> recordModel.getReportProduct() != null &&
                        recordModel.getReportProduct().equals(product));
    }

    public List<String> getSubmissionTrackingReportsNameByProducts(List<String> product) {
        return product.stream()
                .map(this::getSubmissionTrackingReportsNameByProduct)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public String getReportDestinationByDestinationId(String destinationId) {
        return commonRepository.getReportDestinationById(destinationId);
    }

    public String getReportFormNameByFormId(String reportFormId) {
        return commonRepository.getReportFormNameById(reportFormId);
    }

    public String getReportStatusNameByStatusId(String reportStatusId) {
        return commonRepository.getReportStatusNameById(reportStatusId);
    }

    private List<RecordModel> getSubmissionTrackingReportsModel() {
        return repository.getSubmissionTrackingReports();
    }

    private List<RecordModel> getSubmissionTrackingReportsModelWithAckStatus() {
        List<RecordModel> reports = repository.getSubmissionTrackingReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getAckStatusId() != null)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByAckCode(String ackCode) {
        List<RecordModel> reports = getSubmissionTrackingReportsModelWithAckStatus();
        String ackId = repository.getAckIdByAckCode(ackCode);
        return reports.stream()
                .filter(recordModel -> recordModel.getAckStatusId().equals(ackId))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByReportStatus(String reportStatus) {
        List<RecordModel> reports = repository.getSubmissionTrackingReports();
        String reportStatusId = repository.getReportStatusIdByStatusName(reportStatus);

        return reports.stream()
                .filter(recordModel -> recordModel.getCsrReportCase().getCaseNumber().contains("IQVIA"))
                .filter(recordModel -> recordModel.getReportStatusId().equals(reportStatusId))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByReportStatusAndReportForm(String reportStatus, String reportForm) {
        List<RecordModel> reports = getSubmissionTrackingReportModelByReportStatus(reportStatus);
        List<String> reportFormIdList = getReportFormIdByReportFormName(reportForm);
        return reports.stream()
                .filter(recordModel -> reportFormIdList.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByAckCodeAndReportStatus(String ackCode, String reportStatus) {
        List<RecordModel> reports = getSubmissionTrackingReportModelByReportStatus(reportStatus);
        String ackId = repository.getAckIdByAckCode(ackCode);
        return reports.stream()
                .filter(recordModel -> recordModel.getAckStatusId() != null &&
                        recordModel.getAckStatusId().equals(ackId))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByAckCodeAndReportStatusWithAckDate(String ackCode, String reportStatus) {
        List<RecordModel> reports = getSubmissionTrackingReportModelByReportStatus(reportStatus);
        List<String> reportFormIdList = getReportFormIdByReportFormName(E2B.getReportForm());
        String ackId = repository.getAckIdByAckCode(ackCode);
        return reports.stream()
                .filter(recordModel -> recordModel.getAckStatusId() != null &&
                        recordModel.getAckStatusId().equals(ackId) && recordModel.getAcknowledgmentDate() != null && reportFormIdList.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportModelByAckCodeAndReportStatusWithDoc(
            String ackCode,
            String reportStatus) {
        List<RecordModel> reports = getSubmissionTrackingReportModelByAckCodeAndReportStatus(ackCode, reportStatus);
        List<String> reportFormIdList = getReportFormIdByReportFormName(E2B.getReportForm());
        List<String> reportsWithDoc = repository.getReportWithAckDocument()
                .stream()
                .map(RecordModel::getCsrReportId)
                .collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> reportsWithDoc.contains(recordModel.getId()) &&
                        reportFormIdList.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    public RecordModel getSubmissionTrackingRecordByReportFormAndTimeModelList(String reportForm, String dateType, String hour) {
        List<RecordModel> reports = repository.getSubmissionTrackingReportsWithReportFormAndTime(reportForm, dateType, hour);
        if (reports.isEmpty()) {
            throw new IllegalStateException("There are no records with 'Report Form' - " + reportForm);
        }
        return getRandomRecordModel(reports);
    }

    public RecordModel getReportWithDocumentDateAttachedModelList(String reportForm, String dateType, String hour) {
        List<RecordModel> reports = repository.getRecordsWithDocumentDateAttached(reportForm, dateType, hour);
        if (reports.isEmpty()) {
            throw new IllegalStateException("There are no records with 'Report Form' - " + reportForm);
        }
        return getRandomRecordModel(reports);
    }

    private List<String> getReportFormIdByReportFormName(String reportFormName) {
        return repository.getReportFormIdByName(reportFormName)
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingByDocumentType(String documentType) {
        List<RecordModel> reports = repository.getSubmissionTrackingReports();
        List<String> reportsWithDocType = commonRepository.getReportByDocumentType(documentType)
                .stream()
                .map(RecordModel::getCsrReportId)
                .collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> reportsWithDocType.contains(recordModel.getId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getSubmissionTrackingReportByCaseNumber(String caseNumber) {
        List<RecordModel> reports = repository.getSubmissionTrackingReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getCsrReportCase().getCaseNumber().contains(caseNumber))
                .collect(Collectors.toList());
    }

    public ReportModel getSubmissionTrackingReportByCaseNumberForEUUser(String caseNumber) {
        List<RecordModel> reports = repository.getSubmissionTrackingReportsForEUUser();
        return buildReportModel(getRandomRecordModel(reports.stream()
                .filter(recordModel -> recordModel.getCsrReportCase().getCaseNumber().contains(caseNumber))
                .collect(Collectors.toList())));
    }


}
