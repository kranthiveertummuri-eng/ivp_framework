package repository.reportrepo;

import data.models.sfobjects.RecordModel;
import io.qameta.allure.Step;

import java.util.List;


public interface ITemplateCommonReportRepo {

    void changeReportStatusToGenerationError(String reportId);

    void changeReportStatusToTransmissionError(String reportId);

    void changeCaseAutoScheduleStatus(String caseId);

    void changeReportStatusToValidationError(String reportId);

    String getReportFormNameById(String id);

    List<RecordModel> getAllReports();

    List<RecordModel> getAllPatients();

    List<RecordModel> getAllReporters();

    @Step("Get All Reporters")
    List<RecordModel> getAllProducts();

    @Step("Get All Reporters")
    List<RecordModel> getAllEvents();

    String getReportStatusNameById(String id);

    String getReportDestinationById(String destinationId);

    String getReportDestinationIdByName(String destination);

    List<String> getReportDestinationIdsByNamePattern(String destination);

    List<RecordModel> getNotSuspectRecords();

    List<RecordModel> getCaseProductsRecordsByCaseId(String caseId);

    String getAckCodeByAckId(String ackId);

    List<RecordModel> getRefReportFormRecords();

    List<RecordModel> getRefProductsRecords();

    List<RecordModel> getReportWithDocument();

    List<RecordModel> getReportWithDocumentType();

    List<RecordModel> getReportByDocumentType(String documentType);

    List<RecordModel> getDocumentTypeByRecordId(String reportId);

    List<RecordModel> getDocumentByRecordIdAndType(String reportId, String documentType);

    String getLicenseCodeType(String licenseNumberTypeId);

    List<RecordModel> getCacesIdWithStudy();

    List<RecordModel> getRecordProduct();

    List<RecordModel> getCountriesById(List<String> id);

    List<RecordModel> getCasesCountryByCsrNumber(String csrNumber);

    List<RecordModel> getCasesStatusByCsrNumber(String csrNumber, String status);

    List<RecordModel> getLocalReceiptDateByCsrNumber(String csrNumber);

    List<RecordModel> getCentralReceiptDateByCsrNumber(String csrNumber);

    List<RecordModel> getCasesDateByCsrNumber(String csrNumber);

    List<RecordModel> getReportDueDateByCsrNumber(String csrNumber);

    List<RecordModel> getReportNameByCsrNumber(String csrNumber);

    List<RecordModel> getReportsTransmittedDateByCSRNumber(String csrNumber, String reportName);
}