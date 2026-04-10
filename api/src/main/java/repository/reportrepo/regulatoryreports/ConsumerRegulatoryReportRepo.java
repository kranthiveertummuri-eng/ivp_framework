package repository.reportrepo.regulatoryreports;

import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.facadebuilders.CaseFacadeBuilder;
import data.models.sfobjects.CsrCase;
import data.models.sfobjects.RecordModel;
import repository.caserepo.CaseRepository;
import repository.caserepo.ConsumerCaseRecordRepo;
import repository.caserepo.ICaseDataRepo;
import repository.reportrepo.CommonReportRepository;
import repository.reportrepo.IDataHelper;
import repository.reportrepo.ITemplateCommonReportRepo;

import java.util.List;
import java.util.stream.Collectors;

public class ConsumerRegulatoryReportRepo implements IDataHelper {

    private final RegulatoryReportDataRepo repository
            = RegulatoryReportRepository.getRegulatoryReportRepository();
    private final ITemplateCommonReportRepo commonRepository = CommonReportRepository.getReportRepository();
    private final ICaseDataRepo caseRepository = CaseRepository.getCaseTemplateReposirory();

    public CaseModel getCaseWithNotSuspectedProducts() {
        List<String> reportCasesId = repository.getCasesIdWithNotSuspectedProducts().stream()
                .map(RecordModel::getCsrProductCase)
                .collect(Collectors.toList())
                .stream()
                .map(CsrCase::getCaseId)
                .collect(Collectors.toList());

        List<String> suspectedCasesId = repository.getCasesIdWithSuspectedProducts().stream()
                .map(RecordModel::getCsrProductCase)
                .collect(Collectors.toList())
                .stream()
                .map(CsrCase::getCaseId)
                .collect(Collectors.toList());
        reportCasesId.removeAll(suspectedCasesId);
        String id = reportCasesId.get(faker.number().numberBetween(0, reportCasesId.size() - 1));
        return new ConsumerCaseRecordRepo().getCaseByCaseId(id);
    }

    public CaseModel getCaseWithSuspectedProducts() {
        List<String> suspectedCasesId = repository.getCasesIdWithSuspectedProducts().stream()
                .map(RecordModel::getCsrProductCase)
                .collect(Collectors.toList())
                .stream()
                .map(CsrCase::getCaseId)
                .distinct()
                .collect(Collectors.toList());
        String id = suspectedCasesId.get(faker.number().numberBetween(0, suspectedCasesId.size() - 1));
        return new ConsumerCaseRecordRepo().getCaseByCaseId(id);
    }

    public CaseModel getProductLicenseByCaseId() {
        CaseModel caseModel = getCaseWithSuspectedProducts();
        List<RecordModel> licensesList = repository.getProductLicenseByCaseId(caseModel.getCaseID());
        RecordModel license = getRandomRecordModel(licensesList);

        CaseFacadeBuilder builder = new CaseFacadeBuilder(caseModel.getCaseNumber());
        return builder
                .addVersion()
                .addLicense()
                .concentration(license.getConcentrationStrength().split("\\.")[0] + license.getConcentrationUnit().getUnit())
                .drugAuthorizationCountryRegion(license.getLicenseCountryName())
                .licenseNumber(license.getProductLicenseNumber())
                .licenseType(license.getProductLicenseNumberType().getLicenseCodeType())
                .buildLicense()
                .buildVersion()
                .build();
    }

    public ReportModel getReportByStatusAndOutputType(String status, String outputType) {
        List<RecordModel> reports = repository.getReportsByStatusAndOutputType(status, outputType);
        List<String> reportsWithDocuments = repository.getReportsIdWithDocumentByReportStatus(status)
                .stream()
                .map(RecordModel::getCsrReportId)
                .distinct()
                .collect(Collectors.toList());
        List<RecordModel> filteredReports = reports.stream().filter(recordModel -> !reportsWithDocuments.contains(recordModel.getId())).collect(Collectors.toList());

        return buildReportModel(getRandomRecordModel(filteredReports));
    }
}