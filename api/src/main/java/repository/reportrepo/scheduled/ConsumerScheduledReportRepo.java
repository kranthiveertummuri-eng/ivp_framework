package repository.reportrepo.scheduled;

import com.github.javafaker.Faker;
import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.RecordModel;
import io.qameta.allure.Step;
import repository.caserepo.CaseRepository;
import repository.caserepo.ICaseDataRepo;
import repository.reportrepo.CommonReportRepository;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.ITemplateCommonReportRepo;
import repository.reportrepo.readyforsubmission.ISubmissionReportDataRepo;
import repository.reportrepo.readyforsubmission.SubmissionReportRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static data.enums.casesubmission.Status.GENERATION_ERROR;
import static java.util.Objects.isNull;
import static org.assertj.core.api.Assertions.fail;


public class ConsumerScheduledReportRepo implements IDataHelper {

    private final IReportScheduledDataRepo repository = ScheduledReportRepository.getReportTemplateRepository();
    private final ITemplateCommonReportRepo commonRepository = CommonReportRepository.getReportRepository();
    private final ICaseDataRepo caseRepository = CaseRepository.getCaseTemplateReposirory();
    private final ISubmissionReportDataRepo submissionReportDataRepo = SubmissionReportRepository.getSubmissionReportRepository();

    private final Faker faker = new Faker();

    @Step("Create scheduled report model")
    public ReportModel createScheduledReportModel() {
        return buildReportModel(getScheduledReport());
    }

    @Step("Create scheduled report model")
    public ReportModel createRandomScheduledReportModel() {
        return buildReportModel(getRandomScheduledReport());
    }

    @Step("Create scheduled report model without destination")
    public ReportModel createScheduledReportModelWithoutDestination(String destination) {
        return buildReportModel(getScheduledReportWithoutDestination(destination));
    }

    @Step("Create scheduled case model without destination: {destination}")
    public ReportModel createScheduledCaseModelWithoutDestination(String destination) {
        return buildReportModel(getScheduledCaseWithoutDestination(destination));
    }

    @Step("Create not suspect scheduler report model")
    public ReportModel createNotSuspectScheduledReportModel() {
        return buildReportModel(getScheduledNonSuspectReport());
    }

    @Step("Get scheduled report model by status: {status}")
    public ReportModel getScheduledReportModelByStatus(String status) {
        return buildReportModel(getScheduledReportModelWithStatus(status));
    }

    @Step("Get Data Entry report model by status: {status}")
    public ReportModel getDataEntryReportModelByStatus(String status, String outputType) {
        return buildReportModel(getDataEntryReportModelWithStatus(status, outputType));
    }

    @Step("Build ReportModel scheduled report model with 'Generation Error' status")
    public ReportModel createScheduledReportModelWithGenerationErrorStatus() {
        return buildReportModel(getScheduledReportModelWithGenerationErrorStatus());
    }

    @Step("Build report with category report model: {reportCategory}")
    public ReportModel createReportWithCategoryReportModel(String reportCategory) {
        return buildReportModel(getReportWithCategory(reportCategory));
    }

    @Step("Build report with category report model: {reportForm}")
    public ReportModel createReportsByReportForm(String reportForm) {
        return buildReportModel(getRandomRecordModel(getReportsByReportForm(reportForm)));
    }

    public ReportModel createReportModel(RecordModel recordModel) {
        return buildReportModel(recordModel);
    }

    @Step("Get random scheduled report")
    public RecordModel getScheduledReport() {
        List<RecordModel> records = getScheduledRecordsModel();
        return records.get(records.size() - 1);
    }

    @Step("Get random scheduled report")
    public RecordModel getRandomScheduledReport() {
        List<RecordModel> records = getScheduledRecordsModel();
        return getRandomRecordModel(records);
    }

    @Step("Get random scheduled report")
    public RecordModel getScheduledReportWithoutDestination(String destination) {
        List<RecordModel> records = getScheduledRecordsModelWithoutDestination(destination);
        return getRandomRecordModel(records);
    }

    @Step("Get random case model without destination: {destination}")
    public RecordModel getScheduledCaseWithoutDestination(String destination) {
        return getRandomRecordModel(getScheduledRecordsModelWithoutDestination(destination));
    }

    @Step("Get random scheduled report")
    public ReportModel getScheduledReportByCaseVersionAndMRDWithoutDestination(String destination, String version, String hour) {
        List<RecordModel> records = getScheduledRecordsModelByCaseVersionAndMRDWithoutDestination(destination, version, hour);
        return buildReportModel(records.get(records.size() - 1));
    }

    @Step("Get scheduled non suspect report")
    public RecordModel getScheduledNonSuspectReport() {
        return getRandomRecordModel(getScheduledNotSuspectReportsModel());
    }

    @Step("Get scheduled report with status: {status}")
    public RecordModel getScheduledReportModelWithStatus(String status) {
        return getRandomRecordModel(getScheduledReportsModelByStatus(status));
    }

    @Step("Get Data Entry report with status: {status}")
    public RecordModel getDataEntryReportModelWithStatus(String status, String outputType) {
        return getRandomRecordModel(getDataEntryReportsModelByStatus(status, outputType));
    }

    @Step("Get scheduled report with 'GenerationError' status")
    public RecordModel getScheduledReportModelWithGenerationErrorStatus() {
        return getRandomRecordModel(getScheduledReportsModelGenerationErrorStatus());
    }

    @Step("Get report with category: {reportCategory}")
    public RecordModel getReportWithCategory(String reportCategory) {
        List<RecordModel> reports = getScheduledRecordsModel();
        List<RecordModel> reportsWithCategory =  reports.stream()
                .filter(r -> r.getVersionType() != null && r.getVersionType().getVersionType().contains(reportCategory))
                .collect(Collectors.toList());
        if(reportsWithCategory.isEmpty()) {
            fail("There are no reports with '" + reportCategory + "' category");
        }
        return reportsWithCategory.get(faker.number().numberBetween(0, reportsWithCategory.size() - 1));
    }

    @Step("Get reports  by report form: {reportForm}")
    public List<RecordModel> getReportsByReportForm(String reportForm) {
        List<RecordModel> records = repository.getSchedulerReports();
        List<String> reportFormsId = submissionReportDataRepo.getReportFormIdByReportFormName(reportForm).stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());
        return records.stream().filter(recordModel ->
                        recordModel.getReportFormId() != null && reportFormsId.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    @Step("Get Draft report by caseId: {caseId}")
    public List<ReportModel> getDraftReportsByCaseId(String caseId) {
        return buildReportModels(repository.getReportByCaseId(caseId)).stream()
                .filter(r -> r.getOutputType().equals("DRAFT") && !r.getStatus().equals(GENERATION_ERROR.getStatus()))
                .collect(Collectors.toList());
    }

    @Step("Get report by CaseID: {caseId}")
    public List<RecordModel> getReportByCaseId(String caseId) {
        return repository.getReportByCaseId(caseId);
    }

    @Step("Get reports by caseId: {caseId}")
    public List<ReportModel> getReportsByCaseId(String caseId) {
        return buildReportModels(repository.getReportByCaseId(caseId));
    }

    @Step("Get reports by caseId: {caseId}")
    public List<ReportModel> getReportsByCaseIdForDataEntryCase(String caseId) {
        return buildReportModels(repository.getDataEntryReportsByCaseNumber(caseId));
    }

    @Step("Get scheduled report form")
    public List<String> getScheduledReportForm() {
        return commonRepository.getRefReportFormRecords().stream().map(RecordModel::getId).collect(Collectors.toList());
    }

    public ReportModel getScheduledCSRReportModel() {
        return buildReportModel(getScheduledCSRCases());
    }

    public RecordModel getScheduledCSRCases() {
        List<RecordModel> scheduledReports = repository.getReports();
        List<String> csrCasesIds = caseRepository.getCSRCases().stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());

        return  getRandomRecordModel(scheduledReports.stream().filter(r -> csrCasesIds.contains(r.getCaseId())).collect(Collectors.toList()));
    }

    @Step("Get scheduled report status")
    public List<String> getScheduledReportStatus() {
        return getReportValues(getScheduledRecordsModel(), RecordModel::getReportStatusId);
    }

    @Step("Get scheduler report product")
    public List<String> getScheduledReportProduct() {
        List<String> refProductsList = commonRepository.getRefProductsRecords()
                .stream().map(RecordModel::getProductName)
                .distinct().collect(Collectors.toList());
        return getRandomElementsFromList(refProductsList, 2);
    }

    @Step("Get scheduled report destinations")
    public List<String> getScheduledReportDestinations() {
        return getReportValues(getScheduledRecordsModel(), RecordModel::getReportDestinationId);
    }

    @Step("Get scheduled reports name by product: {product}")
    public List<String> getScheduledReportsNameByProduct(String product) {
        return getReportsNames(repository.getSchedulerReports(),
                recordModel -> recordModel.getReportProduct() != null &&
                        recordModel.getReportProduct().equals(product));
    }

    @Step("Get scheduled reports name by products: {products}")
    public List<String> getScheduledReportsNameByProducts(List<String> products) {
        return products.stream()
                .map(this::getScheduledReportsNameByProduct)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    @Step("Get reports name by report form: {reportForm}")
    public List<String> getReportsNameByReportForm(String reportForm) {
        return getReportsNames(repository.getSchedulerReports(),
                recordModel -> recordModel.getReportProduct() != null &&
                        recordModel.getReportProduct().equals(reportForm));
    }

    @Step("Get scheduled reports name by reportForms: {reportForm}")
    public List<String> getScheduledReportsNameByReportForms(List<String> reportForm) {
        return reportForm.stream()
                .map(this::getReportsNameByReportForm)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    @Step("Get report name by status: {statusId}")
    public List<String> getReportNameByStatus(String statusId) {
        return getReportsNames(repository.getSchedulerReports(),
                recordModel -> recordModel.getReportStatusId() != null &&
                        recordModel.getReportStatusId().equals(statusId));
    }

    @Step("Get reports name by statusIds: {statusId}")
    public List<String> getReportsNameByStatuses(List<String> statusId) {
        return statusId.stream().map(this::getReportNameByStatus).flatMap(List::stream).collect(Collectors.toList());
    }

    @Step("Get scheduled reports name by destination: {destination}")
    public List<String> getScheduledReportsNameByDestinationId(String destination) {
        return getReportsNames(repository.getSchedulerReports(),
                recordModel -> recordModel.getReportDestinationId() != null &&
                        recordModel.getReportDestinationId().equals(destination));
    }

    @Step("Get scheduled reports name by destinationIds: {destination}")
    public List<String> getScheduledReportsNameByDestinationsId(List<String> destination) {
        return destination.stream()
                .map(this::getScheduledReportsNameByDestinationId)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    @Step("Get report form name by reportformID: {reportFormId}")
    public String getReportFormNameByReportFormId(String reportFormId) {
        return commonRepository.getReportFormNameById(reportFormId);
    }

    private List<RecordModel> getScheduledRecordsWithRefReportFormModel() {
        List<RecordModel> reports = repository.getSchedulerReports();
        List<String> suspectCasesId = getCasesListWithSuspectedProduct();
        List<String> refReportFormList =  commonRepository.getRefReportFormRecords().stream().map(RecordModel::getId).collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null &&
                        recordModel.getReportDestinationId() != null && !suspectCasesId.contains(recordModel.getCaseId()) && refReportFormList.contains(recordModel.getReportFormId()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getScheduledRecordsModel() {
        List<RecordModel> reports = repository.getSchedulerReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null
                        && recordModel.getCsrReportCase().getCaseSeriousness() != null)
                .filter(reportVersion -> reportVersion.getReportVersion() != null)
                .filter(recordModel -> recordModel.getCsrReportCase().getCaseNumber().contains("IQVIA"))
                .filter(reportVersion -> reportVersion.getReportLicenseCode() != null)
                .filter(country -> country.getCsrReportCase().getCountryOfIncidence().getCountry().contains("United States"))
                .sorted(Comparator.comparing(o -> o.getCsrReportCase().getCaseNumber()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getScheduledRecordsModelWithoutDestination(String destination) {
        List<RecordModel> reportsWithDestination = repository.getReportsWithDestination(destination);
        List<String> casesWithDestination = reportsWithDestination.stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());
        List<RecordModel> reports = repository.getReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null
                        && !casesWithDestination.contains(recordModel.getCaseId()) && recordModel.getReportDestinationId() != null)
                .filter(o -> o.getCsrReportCase().getCaseNumber().contains("IQVIA"))
                .sorted(Comparator.comparing(o -> o.getCsrReportCase().getCaseNumber()))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getScheduledRecordsModelByCaseVersionAndMRDWithoutDestination(String destination, String version, String hour) {
        List<RecordModel> reports = repository.getSchedulerReportsByCaseMrdAndVersion(version, hour);
        return reports.stream().filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null
               && recordModel.getReportDestinationId() != null)
                .sorted(Comparator.comparing(o -> o.getCsrReportCase().getCaseNumber()))
                .collect(Collectors.toList());
    }

    public List<String> getDocsForInclusionInFinalReports(String caseId) {
        List<RecordModel> list = repository.getDocsForInclusionInFinalReport(caseId);
        List<String> docsForInclusion = new ArrayList<>();
        list.forEach(record -> {
            if(!isNull(record.getDocsForInclusion())) {
                docsForInclusion.add(record.getDocsForInclusion());
            }
        });
        return docsForInclusion;
    }

    public List<String> getDocsForReports(String caseId) {
        return repository.getDocsForReport(caseId).stream().map(RecordModel::getFileName).collect(Collectors.toList());
    }

    public List<String> getLicenseNamesByCode(String licenseCode) {
        List<String> licensesName = new ArrayList<>();
        List<RecordModel> records = repository.getLicenseNamesByCode(licenseCode);
        records.stream().forEach(record ->
                licensesName.add(record.getLicenseNameCode().getLicenseName()));
        return licensesName;
    }

    private List<RecordModel> getScheduledReportsModelByStatus(String status) {
        List<RecordModel> reports = repository.getSchedulerReportsByStatus(status);
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null
                        && recordModel.getCaseId() != null
                        && recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getDataEntryReportsModelByStatus(String status, String outputType) {
        List<RecordModel> reports = repository.getDataEntryReportsByStatus(status);

        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null &&
                        recordModel.getCaseId() != null && recordModel.getOutputType().equals(outputType))
                .collect(Collectors.toList());
    }

    private List<RecordModel> getScheduledReportsModelGenerationErrorStatus() {
        List<RecordModel> reports = repository.getSchedulerReportsByStatus(GENERATION_ERROR.getStatus());
        List<String> reportsId = repository.getReportsWithGenerationErrorStatus().stream().map(RecordModel::getCsrReportId).collect(Collectors.toList());
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && !caseRepository.getCasesWithId(recordModel.getCaseId()).get(0).getCaseNumber().startsWith("IVP000") &&
                        recordModel.getCaseId() != null && reportsId.contains(recordModel.getId())/*&& recordModel.getReportDestinationId() != null*/)
                .collect(Collectors.toList());
    }

    private List<RecordModel> getScheduledNotSuspectReportsModel() {
        List<RecordModel> reports = repository.getSchedulerReports();
        List<String> suspectCasesId = getCasesListWithSuspectedProduct();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null &&
                        recordModel.getReportDestinationId() != null &&
                        suspectCasesId.contains(recordModel.getCaseId()))
                .collect(Collectors.toList());
    }

    public List<RecordModel> getAllReportsModel() {
        List<RecordModel> reports = commonRepository.getAllReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null &&
                        recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
    }


    public List<RecordModel> getAllPatientsModel() {
        return commonRepository.getAllPatients();
    }

    public List<RecordModel> getScheduledReportsModel() {
        List<RecordModel> reports = repository.getSchedulerReports();
        return reports.stream()
                .filter(recordModel -> recordModel.getReportName() != null && recordModel.getCaseId() != null &&
                        recordModel.getReportDestinationId() != null)
                .collect(Collectors.toList());
    }

    public List<String> getCasesListWithSuspectedProduct() {
        List<String> cases = new ArrayList<>();
        getNotSuspectCasesModelList().forEach(r -> {
            if (!isCaseIncludeSuspectProduct(r)) {
                cases.add(r);
            }
        });
        return cases;
    }

    private List<String> getNotSuspectCasesModelList() {
        return commonRepository.getNotSuspectRecords()
                .stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());
    }

    private Boolean isCaseIncludeSuspectProduct(String caseId) {
        List<RecordModel> recordModels = commonRepository.getCaseProductsRecordsByCaseId(caseId);
        List<RecordModel> list = recordModels.stream()
                .filter(p -> p.getDrugType() != null && p.getDrugType().equals("S"))
                .collect(Collectors.toList());
        return !list.isEmpty();
    }

    private List<ReportModel> buildReportModels(List<RecordModel> recordModels) {
        List<ReportModel> reportModels = new ArrayList<>();
        recordModels.forEach(r -> reportModels.add(buildReportModel(r)));
        return reportModels;
    }
}
