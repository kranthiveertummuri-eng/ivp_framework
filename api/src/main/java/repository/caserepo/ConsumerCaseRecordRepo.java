package repository.caserepo;

import com.github.javafaker.Faker;
import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.CaseModelBuilder;
import data.models.caseSubmission.builders.VersionModelBuilder;
import data.models.sfobjects.CountryOfIncidence;
import data.models.sfobjects.RecordModel;
import io.qameta.allure.Step;
import repository.reportrepo.CommonReportRepository;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.ITemplateCommonReportRepo;
import repository.reportrepo.approvalrequired.ConsumerApprovalRequiredReportRepo;
import repository.reportrepo.readyforsubmission.ConsumerSubmissionReportRepo;
import repository.reportrepo.regulatoryreports.ConsumerRegulatoryReportRepo;
import repository.reportrepo.scheduled.ConsumerScheduledReportRepo;
import repository.reportrepo.submissiontracking.ConsumerSubmissionTrackingReportRepo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class ConsumerCaseRecordRepo implements IDataHelper {

    private final ICaseDataRepo caseRepository = CaseRepository.getCaseTemplateReposirory();
    private final ConsumerScheduledReportRepo scheduledRepository = new ConsumerScheduledReportRepo();
    private final ConsumerSubmissionReportRepo readyForSubmissionReportRepository = new ConsumerSubmissionReportRepo();
    private final ConsumerSubmissionTrackingReportRepo submissionTrackingReportRepository = new ConsumerSubmissionTrackingReportRepo();
    private final ConsumerApprovalRequiredReportRepo approvalRequiredReportRepo  = new ConsumerApprovalRequiredReportRepo();
    private final ConsumerRegulatoryReportRepo regulatoryReportRepo  = new ConsumerRegulatoryReportRepo();
    private final ITemplateCommonReportRepo commonRepository = CommonReportRepository.getReportRepository();

    private final Faker faker = new Faker();

    @Step("Get scheduled cases")
    public List<RecordModel> getScheduledCases() {
        List<RecordModel> cases = caseRepository.getScheduledCases();
        return cases.stream()
                .filter(c -> c.getCountryOfIncidenceObj().getCountry() != null && c.getCaseNumber() != null)
                .collect(Collectors.toList());
    }

    public String getFollowUpCaseNumber() {
        List<String> list = new ArrayList<>();
        caseRepository.getScheduledCases().stream()
                .filter(c -> c.getCaseNumber().startsWith("IVP")).forEach(c -> list.add(c.getCaseNumber()));
        return list.stream()
                .filter(i -> Collections.frequency(list, i) > 2)
                .collect(Collectors.toSet())
                .stream()
                .findFirst()
                .get();
    }

    public List<CaseModel> getSubmissionTrackingCases() {
        return getCases(submissionTrackingReportRepository.getSubmissionTrackingCasesIdByReportsStatuses());
    }

    public List<String> getCaseCountries() {
        List<CountryOfIncidence> recordModels = getScheduledCases().stream()
                .map(RecordModel::getCountryOfIncidenceObj)
                .collect(Collectors.toList());
        return getCasesValues1(recordModels, CountryOfIncidence::getCountry);
    }

    private <T> List<String> getCasesValues1(List<T> models, Function<T, String> record) {
        return getRandomElementsFromList(models.stream().map(record).distinct().collect(Collectors.toList()), 2);
    }

    public List<CaseModel> getApprovalRequiredCases() {
        return getCases(approvalRequiredReportRepo.getApprovalRequiredCasesIdByReportsStatuses());
    }

    public List<RecordModel> getSubmissionCases() {
        List<RecordModel> cases = caseRepository.getReadyForSubmissionCases();
        return cases.stream()
                .filter(c -> c.getCaseCountry() != null && c.getCaseNumber() != null)
                .collect(Collectors.toList());
    }

    public List<CaseModel> getReadyForSubmissionCases() {
        return getCases(readyForSubmissionReportRepository.getReadyForSubmissionCasesId());
    }

    public List<CaseModel> getCases(List<String> cases) {
        List<CaseModel> caseModels = new ArrayList<>();
        cases.stream()
                .map(caseRepository::getCasesWithId)
                .flatMap(List::stream)
                .collect(Collectors.toList())
                .stream()
                .filter(c -> c.getCaseCountry() != null)
                .forEach(record -> caseModels.add(createCaseModel(record)));
        return caseModels;
    }

    public List<String> getSubmissionCaseCountries() {
        return getCasesValues(getSubmissionCases(), RecordModel::getCaseCountry);
    }

    public List<String> getReadyForSubmissionCaseModels() {
        return readyForSubmissionReportRepository.getReadyForSubmissionE2BReportsNew();
    }

    public List<String> getSubmissionTrackingCaseCountries() {
        return getCasesValues(getSubmissionTrackingCases(), CaseModel::getCaseCountry);
    }

    public CaseModel getCsrCaseModelWithScheduledReport() {
        return createCaseModel(scheduledRepository.getScheduledCSRReportModel());
    }

    public List<String> getApprovalRequiredCaseCountries() {
        return getCasesValues(getApprovalRequiredCases(), CaseModel::getCaseCountry);
    }

    public List<String> getCasesWithCountry(String caseCountry) {
        List<String> cases = new ArrayList<>();
        getSubmissionTrackingCases().stream()
                .filter(r -> r.getCaseCountry() != null && r.getCaseCountry().equals(caseCountry))
                .collect(Collectors.toList())
                .forEach(c -> cases.add(c.getCaseNumber()));
        return cases;
    }

    public List<String> getCasesWithCountries(List<String> caseCountry) {
        List<String> cases = new ArrayList<>();
        caseCountry.forEach(country -> cases.addAll(getCasesWithCountry(country)));
        return cases;
    }

    public List<String> getReadyForSubmissionCasesWithCountry(String caseCountry) {
        List<String> cases = new ArrayList<>();
        getReadyForSubmissionCases().stream()
                .filter(r -> r.getCaseCountry() != null && r.getCaseCountry().equals(caseCountry))
                .collect(Collectors.toList())
                .forEach(c -> cases.add(c.getCaseNumber()));
        return cases;
    }

    public List<String> getReadyForSubmissionCasesWithCountries(List<String> caseCountry) {
        List<String> cases = new ArrayList<>();
        caseCountry.forEach(country -> cases.addAll(getApprovalRequiredCasesWithCountry(country)));
        return cases;
    }

    public List<String> getApprovalRequiredCasesWithCountry(String caseCountry) {
        List<String> cases = new ArrayList<>();
        getApprovalRequiredCases().stream()
                .filter(r -> r.getCaseCountry() != null && r.getCaseCountry().equals(caseCountry))
                .collect(Collectors.toList())
                .forEach(c -> cases.add(c.getCaseNumber()));
        return cases;
    }

    public List<String> getApprovalRequiredCasesWithCountries(List<String> caseCountry) {
        List<String> cases = new ArrayList<>();
        caseCountry.forEach(country -> cases.addAll(getApprovalRequiredCasesWithCountry(country)));
        return cases;
    }

    public RecordModel getCaseWithReports(String caseId) {
        List<RecordModel> randomCasesWithReport = caseRepository.getCasesWithId(caseId);
        return randomCasesWithReport.get(faker.number().numberBetween(0, randomCasesWithReport.size() - 1));
    }

    public CaseModel getCaseByCaseId(String caseId) {
        List<RecordModel> randomCasesWithReport = caseRepository.getCasesWithId(caseId);
        return createCaseModel(randomCasesWithReport.get(0));
    }

    public CaseModel getCaseModelWithClosedCaseState() {
        List<RecordModel> closedCases = caseRepository.getClosedCases();
        return createCaseModelWithoutVersion(closedCases.get(0));
    }

    public CaseModel getCaseModelWithArchivedState() {
        List<RecordModel> archivedCases = caseRepository.getArchivedCases();
        return createCaseModelWithoutVersion(archivedCases.get(0));
    }

    public CaseModel getCaseModelWithScheduledReport() {
        return createCaseModel(scheduledRepository.createScheduledReportModel());
    }

    public CaseModel getRandomCaseModelWithScheduledReport() {
        return createCaseModel(scheduledRepository.createRandomScheduledReportModel());
    }

    public CaseModel getCaseModelWithScheduledReportWithoutDestination(String destination) {
        return createCaseModel(scheduledRepository.createScheduledReportModelWithoutDestination(destination));
    }

    public CaseModel getCaseModelWithoutDestination(String destination) {
        return createCaseModel(scheduledRepository.createScheduledCaseModelWithoutDestination(destination));
    }

    public CaseModel getCaseModelWithScheduledReportByCaseVersionAndMRDWithoutDestination(String destination, String version, String hour) {
        return createCaseModel(scheduledRepository.getScheduledReportByCaseVersionAndMRDWithoutDestination(destination, version, hour));
    }

    public CaseModel getSuspectRecordsForDataEntryCases() {
        List<String> casesWithStudy = commonRepository.getCacesIdWithStudy().stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());
        List<RecordModel> suspectProducts = caseRepository.getSuspectRecordsForDataEntryCases()
                .stream().filter(record -> casesWithStudy.contains(record.getCaseId())).distinct()
                .collect(Collectors.toList());

        RecordModel recordModel = caseRepository.getCasesWithId(getRandomRecordModel(suspectProducts).getCaseId()).get(0);
        return buildCaseModel(recordModel);
    }

    public CaseModel getCaseWithReportDueDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream().filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(test -> LocalDate.parse(test.getReportDateDue(), formatter).isAfter(LocalDate.now().plusDays(2)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }


    public CaseModel getCaseWithReportDueSoon(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> !Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(test -> LocalDate.parse(test.getReportDateDue(), formatter).isAfter(LocalDate.now()))
                .filter(test -> LocalDate.parse(test.getReportDateDue(), formatter).isBefore(LocalDate.now().plusDays(3)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportOverdue(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream().filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(test -> LocalDate.parse(test.getReportDateDue(), formatter).isBefore(LocalDate.now()))
                .filter(test -> !Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-4);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportEarly(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isBefore(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportOnTime(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isEqual(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportLate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isAfter(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportSubmissionDateEqualsToDueDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(test -> test.getAcknowledmenetRef() != null)
                .filter(test -> test.getAcknowledmenetRef().getTest().equals("01"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isEqual(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportSubmissionDateEqualsToDueDateWithNegativeACK(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> test.getAcknowledmenetRef() != null)
                .filter(test -> test.getAcknowledmenetRef().getTest().equals("02"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isEqual(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-1);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportSubmissionDateIsAfterDueDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "Submitted"))
                .filter(reportName -> reportName.getReportName().contains("E2B"))
                .filter(test -> test.getAcknowledmenetRef() != null)
                .filter(test -> test.getAcknowledmenetRef().getTest().equals("01"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isAfter(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(0);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportSubmissionDateIsAfterDueDateWithNegativeACK(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(reportName -> reportName.getReportName().contains("E2B"))
                .filter(test -> test.getAcknowledmenetRef() != null)
                .filter(test -> test.getAcknowledmenetRef().getTest().equals("02"))
                .filter(reportDueDate -> reportDueDate.getReportDateDue() != null)
                .filter(submittedDate -> submittedDate.getReportDateSubmitted() != null)
                .filter(date -> LocalDate.parse(date.getReportDateSubmitted(), formatter).isAfter(LocalDate.parse(date.getReportDateDue(), formatter)))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(
                reportCasesIds.size()-2);

        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getCaseWithReportNoSubmissionRequired(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        List<RecordModel> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .filter(test -> Objects.equals(test.getCsrReportCase().getCountryOfIncidence().getCountry(), "United States"))
                .filter(test -> Objects.equals(test.getReportStatus().getStatus(), "No Submission Required"))
                .collect(Collectors.toList());
        RecordModel recordModel = reportCasesIds.get(1);
        return createCaseModel(buildReportModel(recordModel));
    }

    public CaseModel getSuspectRecordsForSubmissionCases() {
        Random random = new Random();
        List<String> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());

     /*   List<String> patients = commonRepository.getAllPatients()
                .stream()
                .map(patient -> patient.getCaseId())
                .collect(Collectors.toList());

        List<String> reporters = commonRepository.getAllReporters()
                .stream()
                .map(patient -> patient.getCaseId())
                .collect(Collectors.toList());*/

        List<String> casesWithoutReports = caseRepository.getSuspectRecordsForSubmissionCases()
                .stream()
                .sorted(Comparator.comparing(o -> o.getCsrProductCase().getCaseNumber()))
                .filter(caseCounty -> caseCounty.getCsrProductCase().getCountryOfIncidence().getCountry().equals("United States"))
                .map(RecordModel::getCaseId)
                .filter(caseId -> !reportCasesIds.contains(caseId))
                // .filter(patients::contains)
                // .filter(reporters::contains)
                .distinct()
                .collect(Collectors.toList());

        RecordModel recordModel = caseRepository.getCasesWithId(casesWithoutReports.get(
                        casesWithoutReports.size()-2))
                .get(0);
        return buildCaseModel(recordModel);
    }

    public CaseModel getFullLoadCaseForCopy() {
        Random random = new Random();
        List<String> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());

       List<String> patients = commonRepository.getAllPatients()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> reporters = commonRepository.getAllReporters()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> products = commonRepository.getAllProducts()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> events = commonRepository.getAllEvents()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> test =  products.stream()
                .filter(patients::contains)
                .filter(reporters::contains)
                .filter(events::contains)
                .collect(Collectors.toList());

        List<RecordModel> casesWithoutReports = caseRepository.getSuspectRecordsForSubmissionCases()
                .stream()
                .filter(country -> country.getCsrProductCase().getCountryOfIncidence() != null)
                .filter(country -> country.getCsrProductCase().getCountryOfIncidence().getCountry().contains("United States"))
                .filter(caseId -> test.contains(caseId.getCaseId()))
                .distinct()
                .limit(50)
                .collect(Collectors.toList());

        RecordModel recordModel = caseRepository.getCasesWithId(getRandomRecordModelNew(casesWithoutReports).getCaseId()).get(0);
        return buildCaseModel(recordModel);
    }

    public CaseModel getFullLoadCaseForE2BCopy() {
        Random random = new Random();
        List<String> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());

        List<String> patients = commonRepository.getAllPatients()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> reporters = commonRepository.getAllReporters()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> products = commonRepository.getAllProducts()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> events = commonRepository.getAllEvents()
                .stream()
                .map(RecordModel::getCaseId)
                .collect(Collectors.toList());

        List<String> test =  products.stream()
                .filter(patients::contains)
                .filter(reporters::contains)
                .filter(events::contains)
                .collect(Collectors.toList());

        List<RecordModel> casesWithoutReports = caseRepository.getSuspectRecordsForSubmissionCases()
                .stream()
                .filter(country -> country.getCsrProductCase().getCountryOfIncidence() != null)
                .filter(country -> country.getCsrProductCase().getCountryOfIncidence().getCountry().contains("Belgium"))
                .filter(caseId -> test.contains(caseId.getCaseId()))
                .distinct()
                .limit(50)
                .collect(Collectors.toList());

        RecordModel recordModel = caseRepository.getCasesWithId(getRandomRecordModelNew(casesWithoutReports).getCaseId()).get(0);
        return buildCaseModel(recordModel);
    }

    public CaseModel getCaseForCiomsAndMedwatchReportGeneration() {
        Random random = new Random();
        List<String> reportCasesIds = scheduledRepository.getAllReportsModel()
                .stream()
                .map(RecordModel::getCaseId)
                .distinct()
                .collect(Collectors.toList());

        List<String> casesWithoutReports = caseRepository.getSuspectRecordsForSubmissionCases()
                .stream()
                .sorted(Comparator.comparing(o -> o.getCsrProductCase().getCaseNumber()))
                .filter(caseCounty -> caseCounty.getCsrProductCase().getCountryOfIncidence().getCountry().equals("United States"))
                .map(RecordModel::getCaseId)
                .filter(caseId -> !reportCasesIds.contains(caseId))
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        RecordModel recordModel = caseRepository.getCasesWithId(casesWithoutReports.get(
                        casesWithoutReports.size()-1))
                .get(0);
        return buildCaseModel(recordModel);
    }

    public CaseModel getNotSuspectCaseModelWithScheduledReport() {
        return createCaseModel(scheduledRepository.createNotSuspectScheduledReportModel());
    }

    public CaseModel getCaseModelWithScheduledReportByStatus(String status) {
        return createCaseModel(scheduledRepository.getScheduledReportModelByStatus(status));
    }

    public CaseModel getCaseModelWithDataEntryReportByStatus(String status, String outputType) {
        return createCaseModel(scheduledRepository.getDataEntryReportModelByStatus(status, outputType));
    }

    public CaseModel createReportWithCategoryReportModel(String reportCategory) {
        return createCaseModel(scheduledRepository.createReportWithCategoryReportModel(reportCategory));
    }

    public CaseModel createReportsByReportForm(String reportForm) {
        return createCaseModel(scheduledRepository.createReportsByReportForm(reportForm));
    }

    public CaseModel getCaseModelWithScheduledReportWithGenerationErrorStatus() {
        return createCaseModel(scheduledRepository.createScheduledReportModelWithGenerationErrorStatus());
    }

    public CaseModel getCaseModelWithReadyForSubmissionReport() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionReportModel());
    }

    public List<String> getCaseCountriesForReadyForSubmissionReport() {
        return readyForSubmissionReportRepository.getReadyForSubmissionCaseCountries();
    }

    public List<String> getCaseCountriesByCsrNumbers(String csrNumbers) {
        return readyForSubmissionReportRepository.getCasesCountryByCsrNumber(csrNumbers);
    }

    public List<String> getCasesStatusByCsrNumbers(String csrNumbers, String status) {
        return readyForSubmissionReportRepository.getCasesStatusByCsrNumber(csrNumbers, status);
    }

    public List<String> getCasesLocalReceiptDateByCsrNumbers(String csrNumber) {
        return readyForSubmissionReportRepository.getCasesLocalReceiptDateByCsrNumber(csrNumber);
    }

    public List<String> getCasesManufacturerReceiptDateByCsrNumbers(String csrNumbers) {
        return readyForSubmissionReportRepository.getCasesManufacturerDateByCsrNumber(csrNumbers);
    }

    public List<String> getMrdByCsrNumbers(String csrNumber) {
        return readyForSubmissionReportRepository.getMrdForCaseNumber(csrNumber);
    }

    public List<String> getCrdByCsrNumbers(String csrNumber) {
        return readyForSubmissionReportRepository.getCrdForCaseNumber(csrNumber);
    }

    public List<String> getReportDueDateByCsrNumbers(String csrNumber) {
        return readyForSubmissionReportRepository.getReportDueDateForCaseNumber(csrNumber);
    }

    public List<String> getReportNameByCsrNumbers(String csrNumber) {
        return readyForSubmissionReportRepository.getReportNamesForCaseNumber(csrNumber);
    }

    public List<String> getReportsTransmittedDateByCsrNumbers(String csrNumber, String reportName) {
        return readyForSubmissionReportRepository.getReportTransmittedDateByCsrNumber(csrNumber, reportName);
    }

    public ReportModel getReportByCsrNumber(String csrNumber) {
        return readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportByCaseCsrNumber(csrNumber).get(0));
    }

    public ReportModel getReportModelForInitialCaseByCsrNumber(String csrNumber) {
        return readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportForInitialCaseByCaseCsrNumber(csrNumber).get(0));
    }

    public ReportModel getReportModelForFollowUpCaseByCsrNumber(String csrNumber, String caseVersionNumber) {
        return readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportForFollowUpCaseByCaseCsrNumber(csrNumber, caseVersionNumber).get(0));
    }

    public List<String> getReportsCentralDateByCsrNumbers(String csrNumber, String reportName) {
        return readyForSubmissionReportRepository.getReportCentralDateByCsrNumber(csrNumber, reportName);
    }

    public CaseModel getSubmissionReportModelByReportForm(String reportForm) {
        return createCaseModel(buildReportModel(readyForSubmissionReportRepository.getSubmissionReportModelByReportForm(reportForm)));
    }

    public CaseModel getReadyForSubmissionE2BRecordWithTestReportFormNameDueDateBeforeToday(String reportForm) {
        return createCaseModel(buildReportModel(readyForSubmissionReportRepository.getReadyForSubmissionE2BRecordWithTestReportFormNameDueDateBeforeToday(reportForm)));
    }

    public CaseModel getReadyForSubmissionE2BRecordWithTestReportFormNameModelList(String reportForm) {
        return createCaseModel(buildReportModel(readyForSubmissionReportRepository.getReadyForSubmissionE2BRecordWithTestReportFormNameModelList(reportForm)));
    }

    public CaseModel getSubmissionTrackingCaseByReportFormAndTime(String reportForm, String dateType, String hour) {
        return createCaseModel(buildReportModel(submissionTrackingReportRepository.getSubmissionTrackingRecordByReportFormAndTimeModelList(reportForm, dateType, hour)));
    }

    public CaseModel getCaseWithReportWithDocumentDateAttachedModelList(String reportForm, String dateType, String hour) {
        return createCaseModel(buildDocumentModel(submissionTrackingReportRepository.getReportWithDocumentDateAttachedModelList(reportForm, dateType, hour)));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReport() {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModel());
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportWithAckStatus() {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelWithAckStatus());
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByAckCode(String ackCode) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByAckCode(ackCode));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatus(String ackCode, String reportStatus) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByAckCodeAndReportStatus(ackCode, reportStatus));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithAckDate(String ackCode, String reportStatus) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByAckCodeAndReportStatusWithAckDate(ackCode, reportStatus));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByAckCodeAndReportStatusWithDoc(
            String ackCode,
            String reportStatus) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByAckCodeAndReportStatusWithDoc(
                ackCode,
                reportStatus));
    }

    public CaseModel getCaseModelWithReadyForSubmissionReportWithDocument() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionReportWithDocument());
    }

    public CaseModel getCaseModelWithReadyForSubmissionReportWithDocumentType() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionReportWithDocumentType());
    }

    public CaseModel getCaseModelWithReadyForSubmissionAllDetailsReportModel() {
        return createCaseModel(readyForSubmissionReportRepository.getReadyForSubmissionAllDetailsReportModel());
    }

    public CaseModel getCaseModelWithReadyForSubmissionReportByDocumentType(String documentType) {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionReportByDocumentType(documentType));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByReportStatusAndForm(
            String reportStatus,
            String reportForm) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByReportStatusAndForm(
                reportStatus,
                reportForm));
    }

    public CaseModel getCaseModelWithSubmissionTrackingReportByReportStatus(String reportStatus) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByReportStatus(reportStatus));
    }

    public CaseModel getSubmissionTrackingReportModelByDocumentType(String documentType) {
        return createCaseModel(submissionTrackingReportRepository.getSubmissionTrackingReportByDocumentType(documentType));
    }

    public ReportModel getSubmissionTrackingReportModelByCaseNumber(String caseNumber) {
        return submissionTrackingReportRepository.getSubmissionTrackingReportCaseNumber(caseNumber);
    }

    public ReportModel getSubmissionTrackingReportModelByCaseNumberForEUUser(String caseNumber) {
        return submissionTrackingReportRepository.getSubmissionTrackingReportByCaseNumberForEUUser(caseNumber);
    }

    public CaseModel getCaseModelWithReadyForSubmissionReportByStatus(String reportStatus) {
        return createCaseModel(submissionTrackingReportRepository.createSubmissionTrackingReportModelByReportStatus(reportStatus));
    }

    public CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModel() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionNonE2BRecordModel());
    }

    public CaseModel getCaseModelWithReadyForSubmissionE2BRecordWithFinalDocModel() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionE2BRecordWithFinalDocModel());
    }

    public CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionNonE2BRecordModelWithTestReportFormName());
    }

    public List<CaseModel> getCaseModelWithReadyForSubmissionNonE2BRecordModelWithTestReportFormName(int reportsCount) {
        List<ReportModel> list = readyForSubmissionReportRepository.createReadyForSubmissionNonE2BRecordModelWithTestReportFormName(reportsCount);
        List<CaseModel> caseModels = new ArrayList<>();
        list.forEach(report -> caseModels.add(createCaseModel(report)));
        return caseModels;
    }

    public List<String> getDocsForInclusionInFinalReports(String caseId) {
        return  scheduledRepository.getDocsForInclusionInFinalReports(caseId);
    }

    public List<String> getReportDocs(String caseId) {
        return  scheduledRepository.getDocsForReports(caseId);
    }

    public List<String> getLicenseNamesByCode(String licenseCode) {
        return  scheduledRepository.getLicenseNamesByCode(licenseCode);
    }

    public String getCaseIdByCsrNumber(String csrNumber) {
        return caseRepository.getCaseIdByCsrNumber(csrNumber).get(0).getId();
    }

    public List<CaseModel> getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(int reportsCount) {
        List<ReportModel> list = readyForSubmissionReportRepository.createReadyForSubmissionNonE2BRecordModelWithoutAckStatusList(reportsCount);
        List<CaseModel> caseModels = new ArrayList<>();
        list.forEach(report -> caseModels.add(createCaseModel(report)));
        return caseModels;
    }

    public CaseModel getCaseModelWithReadyForSubmissionNonE2BRecordModelWithoutAckStatusList() {
        return createCaseModel(readyForSubmissionReportRepository.createReadyForSubmissionNonE2BRecordModelWithoutAckStatusList());
    }

    public CaseModel getCaseModelWithApprovalRequiredReport() {
        return createCaseModel(approvalRequiredReportRepo.createApprovalRequiredReportModel());
    }

    public CaseModel getCaseModelWithApprovalRequiredE2BReport() {
        return createCaseModel(approvalRequiredReportRepo.createApprovalRequiredE2BReportModel());
    }

    public CaseModel getScheduledCaseById(String id) {
        return createCaseModel(scheduledRepository.createReportModel(scheduledRepository.getReportByCaseId(id).get(0)));
    }

    public CaseModel getCaseById(String id) {
        return createCaseModel(readyForSubmissionReportRepository.createReportModel(approvalRequiredReportRepo.getReportByCaseId(
                id).get(0)));
    }

    public CaseModel getCaseByNumber(String number) {
        return createCaseModel(readyForSubmissionReportRepository.createReportModel(approvalRequiredReportRepo.getReportModelByCaseNumber(
                number).get(0)));
    }

    public ReportModel getReportModelByCaseId(String id){
        return readyForSubmissionReportRepository.createReportModel(approvalRequiredReportRepo.getReportByCaseId(
                id).get(0));
    }

    public ReportModel getReportModelByCaseNumber(String caseNumber){
        return readyForSubmissionReportRepository.createReportModel(approvalRequiredReportRepo.getReportModelByCaseNumber(
                caseNumber).get(0));
    }

    public CaseModel getSubmissionCaseById(String id) {
        return createCaseModel(readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportByCaseId(
                id).get(0)));
    }

    public CaseModel getSubmissionCaseByCsrNumber(String csrNumber) {
        return createCaseModel(readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportByCaseCsrNumber(
                csrNumber).get(0)));
    }
    public CaseModel getReportByCaseCsrNumberForAnyTab(String csrNumber) {
        return createCaseModel(readyForSubmissionReportRepository.createReportModel(readyForSubmissionReportRepository.getReportByCaseCsrNumberForAnyTab(
                csrNumber).get(0)));
    }

    //-----------------------REGULATORY REPORTS-----------------------------------
    public CaseModel getReportCaseByStatusAndOutputType(String status, String outputType) {
        return createCaseModel(regulatoryReportRepo.getReportByStatusAndOutputType(status, outputType));
    }
    //-----------------------REGULATORY REPORTS-----------------------------------

    private CaseModel createCaseModel(ReportModel reportModel) {
        RecordModel caseRecord = getCaseWithReports(reportModel.getCaseId());
        return new CaseModelBuilder().caseID(caseRecord.getId())
                .caseNumber(caseRecord.getCaseNumber())
                .caseCountry(caseRecord.getCountryOfIncidenceObj().getCountry())
                .version(new VersionModelBuilder().version(caseRecord.getVersion()
                        .substring(0, 1))
                        .versionName("Initial")
                        .report(reportModel).build())
                .build();
    }

    private CaseModel createCaseModel(RecordModel recordModel) {
        return new CaseModelBuilder().caseID(recordModel.getId())
                .caseNumber(recordModel.getCaseNumber())
                .caseCountry(recordModel.getCaseCountry())
                .version(new VersionModelBuilder().version(recordModel.getVersion()
                        .substring(0, 1)).build())
                .build();
    }

    private CaseModel createCaseModelWithoutVersion(RecordModel recordModel) {
        return new CaseModelBuilder().caseID(recordModel.getId())
                .caseNumber(recordModel.getCaseNumber())
                .caseCountry(recordModel.getCaseCountry())
                .build();
    }

    private <T> List<String> getCasesValues(List<T> models, Function<T, String> record) {
        return getRandomElementsFromList(models.stream().map(record).distinct().collect(Collectors.toList()), 2);
    }
}