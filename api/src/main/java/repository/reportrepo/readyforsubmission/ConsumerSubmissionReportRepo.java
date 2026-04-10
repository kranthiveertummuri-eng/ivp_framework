package repository.reportrepo.readyforsubmission;

import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.CsrCase;
import data.models.sfobjects.RecordModel;
import repository.caserepo.CaseRepository;
import repository.caserepo.ICaseDataRepo;
import repository.reportrepo.CommonReportRepository;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.ITemplateCommonReportRepo;
import repository.reportrepo.scheduled.IReportScheduledDataRepo;
import repository.reportrepo.scheduled.ScheduledReportRepository;
import repository.reportrepo.submissiontracking.ISubmissionTrackingReportDataRepo;
import repository.reportrepo.submissiontracking.SubmissionTrackingReportRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static data.enums.casesubmission.reportscheduler.DocumentType.FINAL;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B;


public class ConsumerSubmissionReportRepo implements IDataHelper {

    private final ISubmissionReportDataRepo repository = SubmissionReportRepository.getSubmissionReportRepository();
    private final IReportScheduledDataRepo scheduledRepo = ScheduledReportRepository.getReportTemplateRepository();
    private final ISubmissionTrackingReportDataRepo repositorySubmissionTracking
            = SubmissionTrackingReportRepository.getSubmissionTrackingReportRepository();
    private final ITemplateCommonReportRepo commonRepository = CommonReportRepository.getReportRepository();
    private final ICaseDataRepo caseRepository = CaseRepository.getCaseTemplateReposirory();

    public ReportModel createReadyForSubmissionReportModel() {
        return buildReportModel(getReadyForSubmissionReport());
    }

    public RecordModel getSubmissionReportModelByReportForm(String reportForm) {
        return getRandomRecordModel(getSubmissionRecordModelByReportForm(reportForm));
    }

    public List<String> getReadyForSubmissionE2BReportsNew() {
        List<String> cases = getReadyForSubmissionE2BReports().stream()
                .sorted(Comparator.comparing(o -> o.getCsrReportCase().getCaseNumber()))
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());
        return cases.subList(cases.size() - 2, cases.size());
    }

    public RecordModel getReadyForSubmissionE2BRecordWithTestReportFormNameDueDateBeforeToday(String reportForm) {
        List<RecordModel> cases = getSubmissionRecordModelByReportFormWithDueDateLessThanToday(reportForm);
        return cases.get(cases.size()-1);
    }

    public RecordModel getReadyForSubmissionE2BRecordWithTestReportFormNameModelList(String reportForm) {
        List<RecordModel> cases = getSubmissionRecordModelByReportForm(reportForm);
        return cases.get(cases.size()-1);
    }

    public ReportModel createReportModel(RecordModel recordModel) {
        return buildReportModel(recordModel);
    }

    public List<String> getReadyForSubmissionCasesId() {
        List<String> cases = getReadyForSubmissionReportsModel().stream()
                .map(RecordModel::getCaseId)
                .sorted()
                .distinct()
                .collect(Collectors.toList());
       return cases.subList(cases.size() - 2, cases.size());
    }

    public List<String> getMrdForCaseNumber(String caseNumber){
        return commonRepository.getCasesDateByCsrNumber(caseNumber)
                .stream()
                .map(RecordModel::getManufacturerReceiptDate)
                .collect(Collectors.toList());
    }

    public List<String> getSubmissionReportForm() {
        return getRandomElementsFromList(commonRepository.getRefReportFormRecords()
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList()), 2);
    }

    public RecordModel getReadyForSubmissionReport() {
        return getRandomRecordModel(getReadyForSubmissionReportsModel());
    }

    public RecordModel getReadyForSubmissionNonE2BRecordModel() {
        return getRandomRecordModel(getReadyForSubmissionNonE2BRecordModelList());
    }

    public RecordModel getReadyForSubmissionE2BRecordWithFinalDocModel() {
        return getRandomRecordModel(getReadyForSubmissionE2BRecordWithFinalDocModelList());
    }

    public List<RecordModel> getReadyForSubmissionNonE2BRecordModelWithTestReportFormName(int reportCount) {
        List<RecordModel> list = getReadyForSubmissionNonE2BRecordWithTestReportFormNameModelList();
        return list.subList(list.size() -reportCount, list.size());
    }

    public RecordModel getReadyForSubmissionNonE2BRecordModelWithTestReportFormName() {
        return getRandomRecordModel(getReadyForSubmissionNonE2BRecordWithTestReportFormNameModelList());
    }

    public List<RecordModel> getReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(int count) {
        List<RecordModel> list = getReadyForSubmissionNonE2BRecordWithoutAckStatusList();
        return list.subList(list.size() - count, list.size());
    }

    public RecordModel getReadyForSubmissionNonE2BRecordModelWithoutAckStatusList() {
        return getRandomRecordModel(getReadyForSubmissionNonE2BRecordWithoutAckStatusList());
    }

    public List<String> getSubmissionReportDestinations() {
        return getReportValues(getReadyForSubmissionReportsModel(), RecordModel::getReportDestinationId);
    }

    public List<String> getSubmissionReportProduct() {
        return getReportValues(getReadyForSubmissionReportsModel(), RecordModel::getReportProduct);
    }

    public List<String> getReportsNameByReportForm(String reportForm) {
        return getReportsNames(
                repository.getReadyForSubmissionReports(),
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
                repository.getReadyForSubmissionReports(),
                recordModel -> recordModel.getReportStatusId() != null &&
                        recordModel.getReportStatusId().equals(statusId));
    }

    public ReportModel createReadyForSubmissionNonE2BRecordModel() {
        return buildReportModel(getReadyForSubmissionNonE2BRecordModel());
    }

    public ReportModel createReadyForSubmissionE2BRecordWithFinalDocModel() {
        return buildReportModel(getReadyForSubmissionE2BRecordWithFinalDocModel());
    }

    public ReportModel createReadyForSubmissionNonE2BRecordModelWithTestReportFormName() {
        return buildReportModel(getReadyForSubmissionNonE2BRecordModelWithTestReportFormName());
    }

    public List<ReportModel> createReadyForSubmissionNonE2BRecordModelWithTestReportFormName(int reportsCount) {
        List<RecordModel> list = getReadyForSubmissionNonE2BRecordModelWithTestReportFormName(reportsCount);
        List<ReportModel> recordModels = new ArrayList<>();
        list.forEach(record -> recordModels.add(buildReportModel(record)));
        return recordModels;
    }

    public List<ReportModel> createReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(int reportsCount) {
        List<RecordModel> list = getReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(reportsCount);
        List<ReportModel> recordModels = new ArrayList<>();
        list.forEach(record -> recordModels.add(buildReportModel(record)));
        return recordModels;
    }

    public ReportModel createReadyForSubmissionNonE2BRecordModelWithoutAckStatusList() {
        return buildReportModel(getReadyForSubmissionNonE2BRecordModelWithoutAckStatusList());
    }

    public List<ReportModel> getReportsByCaseId(String caseId){
        List<ReportModel> listReports = new ArrayList<>();
        repository.getReportByCaseId(caseId).forEach(record -> listReports.add(buildReportModel(record)));
        return listReports;
    }

    public List<String> getSubmissionReportStatus() {
        return getReportValues(getReadyForSubmissionReportsModel(), RecordModel::getReportStatusId);
    }

    public List<String> getSubmissionReportsNameByDestinationId(String destinationId) {
        return getReportsNames(
                repository.getReadyForSubmissionReports(),
                recordModel -> recordModel.getReportDestinationId() != null &&
                        recordModel.getReportDestinationId().equals(destinationId));
    }

    public List<String> getSubmissionReportsNameByDestinationsId(List<String> destinationId) {
        return destinationId.stream()
                .map(this::getSubmissionReportsNameByDestinationId)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<String> getSubmissionReportsNameByProduct(String product) {
        return getReportsNames(
                repository.getReadyForSubmissionReports(),
                recordModel -> recordModel.getReportProduct() != null &&
                        recordModel.getReportProduct().equals(product));
    }

    public List<String> getSubmissionReportsNameByProducts(List<String> product) {
        return product.stream()
                .map(this::getSubmissionReportsNameByProduct)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<String> getReadyForSubmissionReportProduct() {
        List<String> refProductsList = commonRepository.getRefProductsRecords().stream().map(RecordModel::getProductName).distinct().collect(Collectors.toList());
        return getRandomElementsFromList(refProductsList, 2);
    }

    private List<RecordModel> getSubmissionRecordModelByReportFormWithDueDateLessThanToday(String reportForm) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reports = getAllReadyForSubmissionReportsModel();
        List<String> reportFormIdList = getReportFormIdByName(reportForm);
        List<RecordModel> recordsList = reports.stream()
                .filter(recordModel ->  recordModel.getReportDateDue() != null)
                .filter(recordModel ->  LocalDate.parse(recordModel.getReportDateDue(), formatter).isBefore(LocalDate.now()))
                .filter(recordModel -> reportFormIdList.contains(recordModel.getReportFormId())
                        && recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
        if (recordsList.isEmpty()) {
            throw new IllegalStateException("There ara no records with 'Report Form' - " + reportForm);
        }
        return recordsList;
    }

    private List<RecordModel> getSubmissionRecordModelByReportForm(String reportForm) {
        List<RecordModel> reports = getAllReadyForSubmissionReportsModel();
        List<String> reportFormIdList = getReportFormIdByName(reportForm);
        List<RecordModel> recordsList = reports.stream()
                .filter(recordModel -> reportFormIdList.contains(recordModel.getReportFormId())
                        && recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
        if (recordsList.isEmpty()) {
            throw new IllegalStateException("There ara no records with 'Report Form' - " + reportForm);
        }
        return recordsList;
    }

    public List<String> getReadyForSubmissionCaseCountries() {
        List<String> casesId = repository.getReadyForSubmissionReports().stream()
                .map(RecordModel::getCsrReportCase)
                .map(CsrCase::getCountryOfIncidenceId)
                .distinct()
                .collect(Collectors.toList());

        return commonRepository.getCountriesById(casesId)
                .stream()
                .map(RecordModel::getCountryOfIncidenceEN)
                .collect(Collectors.toList());
    }

    public List<String> getCasesCountryByCsrNumber(String csrNumber) {
        return commonRepository.getCasesCountryByCsrNumber(csrNumber)
                .stream()
                .map(record -> record.getCountryOfIncidenceObj().getCountry())
                .filter(country -> !country.equals("Nepal"))
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getCasesStatusByCsrNumber(String csrNumber, String status) {
        return commonRepository.getCasesStatusByCsrNumber(csrNumber, status)
                .stream()
                .map(record -> record.getWorkflowStatus().getWorkflowStatus())
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getCasesLocalReceiptDateByCsrNumber(String csrNumber) {
        return new ArrayList<>(commonRepository.getLocalReceiptDateByCsrNumber(csrNumber)
                .stream()
                .collect(Collectors.toMap(x -> x.getCsrProductCase().getCaseNumber(),
                        RecordModel::getLocalReceiptDate,
                        (r1, r2) -> r2))
                .values());
    }

    public List<String> getCasesManufacturerDateByCsrNumber(String csrNumber) {
        return commonRepository.getCasesDateByCsrNumber(csrNumber)
                .stream()
                .map(RecordModel::getManufacturerReceiptDate)
                .filter(manufacturerReceiptDate -> LocalDate.parse(manufacturerReceiptDate).isAfter(LocalDate.now().minusDays(5)))
                .collect(Collectors.toList());
    }
    public List<String> getCrdForCaseNumber(String caseNumber){
        return commonRepository.getCentralReceiptDateByCsrNumber(caseNumber)
                .stream()
                .map(RecordModel::getCentralReceiptDate)
                .collect(Collectors.toList());
    }

    public List<String> getReportDueDateForCaseNumber(String caseNumber){
        return commonRepository.getReportDueDateByCsrNumber(caseNumber)
                .stream()
                .map(RecordModel::getReportDateDue)
                .collect(Collectors.toList());
    }

    public List<String> getReportNamesForCaseNumber(String caseNumber){
        return commonRepository.getReportNameByCsrNumber(caseNumber)
                .stream()
                .map(RecordModel::getReportName)
                .collect(Collectors.toList());
    }

    public List<String> getReportTransmittedDateByCsrNumber(String csrNumber, String reportName) {
        List<String> csr = List.of(csrNumber.replaceAll("'", "").split(","));
        List<String> reprts = List.of(reportName.replaceAll("'", "").split(","));
        Map<String, String> map = IntStream.range(0, csr.size())
                .boxed()
                .collect(Collectors.toMap(csr::get, reprts::get));
        return commonRepository.getReportsTransmittedDateByCSRNumber(csrNumber, reportName)
                .stream()
                .filter(recordModel -> recordModel.getCsrReportCase() != null)
                .filter(recordModel -> map.get(recordModel.getCsrReportCase().getCaseNumber()) != null)
                .filter(recordModel -> map.get(recordModel.getCsrReportCase().getCaseNumber())
                        .equals(recordModel.getReportName()))
                .filter(record -> Objects.equals(record.getReportStatus().getStatus(), "ACK Awaited") ||
                        Objects.equals(record.getReportStatus().getStatus(), "Transmission Error") ||
                        Objects.equals(record.getReportStatus().getStatus(), "Transmission in Progress") ||
                        Objects.equals(record.getReportStatus().getStatus(), "Submitted") ||
                        Objects.equals(record.getReportStatus().getStatus(), "NACK Received") ||
                        Objects.equals(record.getReportStatus().getStatus(), "Transmitted"))
                .map(RecordModel::getReportDateTransmitted)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public List<String> getReportCentralDateByCsrNumber(String csrNumber, String reportName) {
        List<String> csr = List.of(csrNumber.replaceAll("'", "").split(","));
        List<String> reprts = List.of(reportName.replaceAll("'", "").split(","));
        Map<String, String> map = IntStream.range(0, csr.size())
                .boxed()
                .collect(Collectors.toMap(csr::get, reprts::get));
        return commonRepository.getReportsTransmittedDateByCSRNumber(csrNumber, reportName)
                .stream()
                .filter(recordModel -> recordModel.getCsrReportCase() != null)
                .filter(recordModel -> map.get(recordModel.getCsrReportCase().getCaseNumber()) != null)
                .filter(recordModel -> map.get(recordModel.getCsrReportCase().getCaseNumber())
                        .equals(recordModel.getReportName()))
                .map(RecordModel::getCentralReceiptDate)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public List<RecordModel> getReportByCaseId(String caseId) {
        return repository.getReportByCaseId(caseId);
    }

    public List<RecordModel> getReportByCaseCsrNumber(String csrNumber) {
        return repository.getReportByCaseCsrNumber(csrNumber);
    }

    public List<RecordModel> getReportForInitialCaseByCaseCsrNumber(String csrNumber) {
        return repository.getReportForInitialCaseByCaseCsrNumber(csrNumber);
    }

    public List<RecordModel> getReportForFollowUpCaseByCaseCsrNumber(String csrNumber,String caseVersionNumber) {
        return repository.getReportForFollowUpCaseByCaseCsrNumber(csrNumber,caseVersionNumber);
    }

    public List<RecordModel> getReportByCaseCsrNumberForAnyTab(String csrNumber) {
        return repository.getReportByCaseCsrNumberForAnyTab(csrNumber);
    }
    public ReportModel createReadyForSubmissionReportWithDocument() {
        return buildReportModel(getReadyForSubmissionReportWithDocument());
    }

    public ReportModel createReadyForSubmissionReportWithDocumentType() {
        return buildReportModel(getReadyForSubmissionReportWithDocumentType());
    }

    public ReportModel createReadyForSubmissionReportByDocumentType(String documentType) {
        return buildReportModel(getReadyForSubmissionReportByDocumentType(documentType));
    }

    public RecordModel getReadyForSubmissionReportWithDocumentType() {
        return getRandomRecordModel(getAllReadyForSubmissionReportsModel());
    }

    public RecordModel getReadyForSubmissionReportByDocumentType(String documentType) {
        return getRandomRecordModel(getReadyForSubmissionByDocumentTypeModelList(documentType));
    }

    public RecordModel getReadyForSubmissionReportWithDocument() {
        return getRandomRecordModel(getReadyForSubmissionWithDocumentRecordModelList());
    }

    public ReportModel getReadyForSubmissionAllDetailsReportModel() {
        return buildReportModel(getRandomRecordModel(repository.getReadyForSubmissionAllDetailsReports()));
    }

    public List<RecordModel> getReadyForSubmissionReportsModel() {
        List<RecordModel> reports = repository.getReadyForSubmissionReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null && recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
    }

    public List<RecordModel> getAllReports() {
        List<RecordModel> reports = commonRepository.getAllReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null)
                .collect(Collectors.toList());
    }

    public List<RecordModel> getAllReadyForSubmissionReportsModel() {
        List<RecordModel> reports = repository.getAllReadyForSubmissionReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null)
                .collect(Collectors.toList());
    }

    public List<RecordModel> getReadyForSubmissionE2BReports() {
        List<RecordModel> reports = repository.getReadyForSubmissionE2BReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getReadyForSubmissionNonE2BRecordWithTestReportFormNameModelList() {
        return getReadyForSubmissionNonE2BRecordModelList();
    }

    private List<RecordModel> getReadyForSubmissionNonE2BRecordWithoutAckStatusList() {
        return getReadyForSubmissionReportsModel().stream()
                .filter(recordModel -> recordModel.getReportName().contains("MedWatch") || recordModel.getReportName().contains("CIOMS"))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getReadyForSubmissionNonE2BRecordModelList() {
        List<RecordModel> reports = getAllReadyForSubmissionReportsModel();
        List<String> reportFormIdList = repositorySubmissionTracking.getReportFormIdByName(E2B.getReportForm())
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());

        return reports.stream()
                .filter(recordModel -> !reportFormIdList.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getReadyForSubmissionE2BRecordWithFinalDocModelList() {
        List<RecordModel> reports = repository.getReports();
        List<String> reportsWithDocument = commonRepository.getReportWithDocument().stream().filter(r -> r.getOutputType().equals(FINAL.getDocumentType()))
                .map(RecordModel::getCsrReportId)
                .collect(Collectors.toList());
        List<String> reportFormIdList = repositorySubmissionTracking.getReportFormIdByName(E2B.getReportForm())
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());

        return reports.stream()
                .filter(recordModel -> reportFormIdList.contains(recordModel.getReportFormId()) )
//                        && reportsWithDocument.contains(recordModel.getId()))
                .collect(Collectors.toList());
    }

    private List<String> getReportFormIdByName(String reportFormName) {
        return repository.getReportFormIdByReportFormName(reportFormName)
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getReadyForSubmissionWithDocumentRecordModelList() {
        List<RecordModel> reports = getReadyForSubmissionReportsModel();
        List<String> reportsWithDoc = commonRepository.getReportWithDocument()
                .stream()
                .map(RecordModel::getCsrReportId)
                .collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> reportsWithDoc.contains(recordModel.getId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getReadyForSubmissionByDocumentTypeModelList(String documentType) {
        List<RecordModel> reports;
            reports = getAllReports();
        List<String> reportsWithDocType = commonRepository.getReportByDocumentType(documentType)
                .stream()
                .filter(report -> report.getCsrReport().getReportDestination() != null)
                .map(RecordModel::getCsrReportId)
                .collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> reportsWithDocType.contains(recordModel.getId()))
                .collect(Collectors.toList());
    }
}