package repository.reportrepo.approvalrequired;

import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.RecordModel;
import repository.reportrepo.IDataHelper;

import java.util.List;
import java.util.stream.Collectors;


public class ConsumerApprovalRequiredReportRepo implements IDataHelper {

    private final IApprovalRequiredReportDataRepo repository = ApprovalRequiredReportRepository.getApprovalRequiredReportRepository();

    public ReportModel createApprovalRequiredReportModel() {
        return buildReportModel(getApprovalRequiredReport());
    }

    public ReportModel createApprovalRequiredE2BReportModel() {
        return buildReportModel(getRandomRecordModel(getApprovalRequiredE2BReportsModel()));
    }

    public List<String> getCasesId(String reportForm) {

        return getRandomElementsFromList(getApprovalRequiredReportsModel().stream()
                .filter(r -> getReportFormNameByFormId(r.getReportFormId()).contains(reportForm))
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList()), 2);
    }

    public List<String> getCasesNumbers() {
        return getRandomElementsFromList(getApprovalRequiredReportsModel().stream()
                .map(RecordModel::getCaseNumber)
                .distinct()
                .collect(Collectors.toList()), 2);
    }

    public List<String> getApprovalRequiredReportForm() {
        return getReportValues(getApprovalRequiredReportsModel(), RecordModel::getReportFormId);
    }

    public RecordModel getApprovalRequiredReport() {
        return getRandomRecordModel(getApprovalRequiredReportsModel());
    }

    public List<String> getApprovalRequiredCasesIdByReportsStatuses() {
        return getApprovalRequiredReportsModel().stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getApprovalRequiredReportDestinations() {
        return getReportValues(getApprovalRequiredReportsModel(), RecordModel::getReportDestinationId);
    }

    public List<String> getApprovalRequiredReportProduct() {
        return getReportValues(getApprovalRequiredReportsModel(), RecordModel::getReportProduct);
    }

    public List<String> getReportsNameByReportForm(String reportForm) {
        return getReportsNames(repository.getApprovalRequiredReports(),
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
        return getReportsNames(repository.getApprovalRequiredReports(),
                recordModel -> recordModel.getReportStatusId() != null &&
                        recordModel.getReportStatusId().equals(statusId));
    }

    public List<String> getReportsNameByStatuses(List<String> statusId) {
        return statusId.stream().map(this::getReportNameByStatus).flatMap(List::stream).collect(Collectors.toList());
    }

    public List<String> getApprovalRequiredReportStatus() {
        return getReportValues(getApprovalRequiredReportsModel(), RecordModel::getReportStatusId);
    }

    public List<String> getApprovalRequiredReportsNameByDestinationId(String destinationId) {
        return getReportsNames(repository.getApprovalRequiredReports(),
                recordModel -> recordModel.getReportDestinationId() != null &&
                        recordModel.getReportDestinationId().equals(destinationId));
    }

    public List<String> getApprovalRequiredReportsNameByDestinationsId(List<String> destinationId) {
        return destinationId.stream()
                .map(this::getApprovalRequiredReportsNameByDestinationId)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<String> getApprovalRequiredReportsNameByProduct(String product) {
        return getReportsNames(repository.getApprovalRequiredReports(),
                recordModel -> recordModel.getReportProduct() != null &&
                        recordModel.getReportProduct().equals(product));
    }

    public List<String> getApprovalRequiredReportsNameByProducts(List<String> product) {
        return product.stream()
                .map(this::getApprovalRequiredReportsNameByProduct)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<RecordModel> getReportByCaseId(String caseId) {
        return repository.getReportByCaseId(caseId);
    }

    public ReportModel getReportModelByCaseID(String caseId) {
        List<RecordModel> recordModels = repository.getReportByCaseNumber(caseId);
        return buildReportModel(recordModels.get(0));
    }

    public List<RecordModel> getReportModelByCaseNumber(String caseNumber) {
        return repository.getReportByCaseNumber(caseNumber);
    }

    public List<RecordModel> getApprovalRequiredReportsModel() {
        List<RecordModel> reports = repository.getApprovalRequiredReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null && recordModel.getReportDestinationId() != null)
                .filter(recordModel -> recordModel.getCsrReportCase().getCountryOfIncidence().getCountry().equals("United States"))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getApprovalRequiredE2BReportsModel() {
        List<RecordModel> reports = repository.getApprovalRequiredE2BReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null)
                .collect(Collectors.toList());
    }
}