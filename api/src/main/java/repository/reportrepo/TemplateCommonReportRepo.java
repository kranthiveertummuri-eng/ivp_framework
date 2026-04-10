package repository.reportrepo;

import data.models.AutoScheduleErrorModelRequest;
import data.models.ErrorReportModelRequest;
import data.models.TransmissionErrorReportModelRequest;
import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;
import java.util.stream.Collectors;


public class TemplateCommonReportRepo implements ITemplateCommonReportRepo {

    String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();
    String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    String ci_namespace = EnvironmentHelper.ENV.getCINameSpace();

    @Override
    public void changeReportStatusToGenerationError(String reportId) {
        ErrorReportModelRequest.ErrorDetail errorDetail = ErrorReportModelRequest.ErrorDetail.builder()
                .errorCode("ERR_INT_20012")
                .errorMessage("API Runtime - Internal Default Error (TEST FROM API)")
                .errorId("123456")
                .build();

        ErrorReportModelRequest.UserContext userContext = ErrorReportModelRequest.UserContext.builder()
                .timezone("America/Los_Angeles")
                .locale("en_US")
                .build();

        ErrorReportModelRequest errorReportModelRequest = ErrorReportModelRequest.builder()
                .report_instance_id(reportId)
                .file_id("934104464578")
                .generation_status("Generation Error")
                .report_type("report")
                .errorDetails(List.of(errorDetail))
                .output_type("DRAFT")
                    .user_context(userContext)
                .build();

        SalesforceController.changeReportStatus(errorReportModelRequest);
    }

    @Override
    public void changeReportStatusToTransmissionError(String reportId) {
        TransmissionErrorReportModelRequest.ErrorDetail errorDetail = TransmissionErrorReportModelRequest.ErrorDetail.builder()
                .errorCode("ERR_INT_20012")
                .errorMessage("API Runtime - Internal Default Error (TEST FROM API)")
                .errorId("123456")
                .build();


        TransmissionErrorReportModelRequest errorReportModelRequest = TransmissionErrorReportModelRequest.builder()
                .report_instance_id(reportId)
                .date_time("2023-07-14 11:26:22")
                .report_status("TRANSMISSION_ERROR")
                .errorDetails(List.of(errorDetail))
                .build();

        SalesforceController.changeReportStatusToTransmissionError(errorReportModelRequest);
    }

    @Override
    public void changeCaseAutoScheduleStatus(String caseId) {
        AutoScheduleErrorModelRequest.ErrorDetails errorDetail = AutoScheduleErrorModelRequest.ErrorDetails.builder()
                .errorCode("ERR_DB_30156")
                .errorMessage("Error getting")
                .errorId("a6dc4fd0-3970-11edddddsd-8f9d-1222fa4262b")
                .build();

        AutoScheduleErrorModelRequest errorReportModelRequest = AutoScheduleErrorModelRequest.builder()
                .case_id(caseId)
                .case_status("Error")
                .errorDetails(List.of(errorDetail))
                .build();

        SalesforceController.changeCaseAutoScheduleStatus(errorReportModelRequest);
    }

    @Override
    public void changeReportStatusToValidationError(String reportId) {

        ErrorReportModelRequest.UserContext userContext = ErrorReportModelRequest.UserContext.builder()
                .timezone("America/Los_Angeles")
                .locale("en_US")
                .build();

        ErrorReportModelRequest errorReportModelRequest = ErrorReportModelRequest.builder()
                .report_instance_id(reportId)
                .file_id("934104464578")
                .generation_status("Validation Errors")
                .report_type("Validation Report")
                .output_type("DRAFT")
                .user_context(userContext)
                .build();

        SalesforceController.changeReportStatus(errorReportModelRequest);
    }

    @Override
    public String getReportFormNameById(String id) {
        return SalesforceController.executeQuery("SELECT " + coreNamespace + "__Form_Name_EN__c FROM " + coreNamespace +
                "__Ref_Report_Form__c WHERE Id ='" + id + "'").getRecords().get(0).getReportFormName();
    }

    @Override
    @Step("Get Scheduled Reports")
    public List<RecordModel> getAllReports() {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c," +
                                csNamespace + "__License_Name__c, " + csNamespace + "__Time_Frame__c, " + csNamespace + "__License_Number_Type__c, " +
                                csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "
                                + csNamespace + "__License_Number__c, "
                                + csNamespace + "__Date_Due__c, "
                                + csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c,"
                                + csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c,"
                                + csNamespace + "__Acknowledgement_Status__r." + coreNamespace + "__E2B_R2__c, "
                                + csNamespace + "__Date_Submitted__c, "
                                + csNamespace + "__Date_Acknowledged__c, "
                                + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c, "
                                + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c FROM " + csNamespace + "__CSR_Report__c where " +
                                csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                                coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__Destination__c !='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU' ORDER BY LastModifiedDate DESC ")
                .getRecords();
    }

    @Override
    @Step("Get All Patients")
    public List<RecordModel> getAllPatients() {
        return SalesforceController.executeQuery(
                        "SELECT " + coreNamespace + "__CSR__c From " + coreNamespace + "__CSR_Patient__c ORDER BY CreatedDate DESC LIMIT 1000")
                .getRecords();
    }

    @Override
    @Step("Get All Reporters")
    public List<RecordModel> getAllReporters() {
        return SalesforceController.executeQuery(
                        "SELECT " + coreNamespace + "__CSR__c From " + coreNamespace + "__CSR_Reporter__c ORDER BY CreatedDate DESC LIMIT 1000")
                .getRecords();
    }

    @Override
    @Step("Get All Reporters")
    public List<RecordModel> getAllProducts() {
        return SalesforceController.executeQuery(
                        "SELECT " + coreNamespace + "__CSR__c From " + coreNamespace + "__CSR_Product__c ORDER BY CreatedDate DESC LIMIT 1000")
                .getRecords();
    }

    @Override
    @Step("Get All Reporters")
    public List<RecordModel> getAllEvents() {
        return SalesforceController.executeQuery(
                        "SELECT " + coreNamespace + "__CSR__c From " + coreNamespace + "__CSR_Reaction__c ORDER BY CreatedDate DESC LIMIT 1000")
                .getRecords();
    }

    @Override
    public String getReportStatusNameById(String id) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Report_Status_EN__c, Id FROM " + coreNamespace +
                        "__Ref_Report_Status__c WHERE Id ='" + id + "'").getRecords().get(0).getReportStatusName();
    }

    @Override
    public String getReportDestinationById(String destinationId) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Name_EN__c FROM " + coreNamespace + "__Ref_Party__c WHERE id = '" +
                        destinationId + "'").getRecords().get(0).getNameDestination();
    }

    @Override
    public String getReportDestinationIdByName(String destination) {
        return SalesforceController.executeQuery(
                "SELECT id FROM " + coreNamespace + "__Ref_Party__c WHERE " + coreNamespace + "__Name_EN__c LIKE '%25" + destination + "%25'").getRecords().get(0).getId();
    }

    @Override
    public List<String> getReportDestinationIdsByNamePattern(String destination) {
        return SalesforceController.executeQuery(
                        "SELECT id FROM " + coreNamespace + "__Ref_Party__c WHERE " + coreNamespace + "__Name_EN__c LIKE '%25" + destination + "%25'").getRecords()
                .stream()
                .map(RecordModel::getId)
                .collect(Collectors.toList());
    }

    @Override
    public List<RecordModel> getNotSuspectRecords() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CaseNumber__c, Id, " + coreNamespace + "__Code__c, " + coreNamespace +
                        "__CSR__c, " + coreNamespace + "__Drug_Type__c, " + coreNamespace +
                        "__Product_Variation__c FROM " + coreNamespace + "__CSR_Product__c  where " + coreNamespace +
                        "__CSR__c !='' AND " + coreNamespace + "__Product_Variation__c != '' AND " + coreNamespace +
                        "__Drug_Type__c = 'S'").getRecords();
    }

    @Override
    public List<RecordModel> getCaseProductsRecordsByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CaseNumber__c, Id, " + coreNamespace + "__Code__c, " + coreNamespace +
                        "__CSR__c, " + coreNamespace + "__Drug_Type__c, " + coreNamespace +
                        "__Product_Variation__c FROM " + coreNamespace + "__CSR_Product__c  where " + coreNamespace +
                        "__CSR__c ='" + caseId + "'").getRecords();
    }

    @Override
    public String getAckCodeByAckId(String ackId) {
        return SalesforceController.executeQuery("SELECT Id, " + coreNamespace + "__Code__c FROM " + coreNamespace +
                "__Ref_Transmission_Ack__c where Id = '" + ackId + "'").getRecords().get(0).getAckCode();
    }

    @Override
    public List<RecordModel> getRefReportFormRecords() {
        return SalesforceController.executeQuery("SELECT Id, " + coreNamespace + "__Form_Name_EN__c, " + coreNamespace + "__Display__c FROM " + coreNamespace + "__Ref_Report_Form__c where " + coreNamespace + "__Display__c = true").getRecords();
    }

    @Override
    public List<RecordModel> getRefProductsRecords() {
        return SalesforceController.executeQuery("SELECT Id, " + coreNamespace + "__Product_Name_EN__c FROM " + coreNamespace + "__Ref_Product__c").getRecords();
    }

    @Override
    @Step("Get report with document")
    public List<RecordModel> getReportWithDocument() {
        return SalesforceController.executeQuery(
                "SELECT  Id, " + csNamespace + "__CSR_Report__c, " + csNamespace + "__File_Name__c, " + csNamespace +
                        "__Output_Type__c, " + csNamespace + "__Report_Document_Type__c FROM " + csNamespace +
                        "__CSR_Report_Document__c where " + csNamespace +
                        "__Output_Type__c IN('DRAFT', 'FINAL')").getRecords();
    }

    @Override
    @Step("Get report with SUBMISSION, INVESTIGATION, OTHER document type")
    public List<RecordModel> getReportWithDocumentType() {
        return SalesforceController.executeQuery(
                "SELECT  Id, " + csNamespace + "__CSR_Report__c, " + csNamespace + "__File_Name__c, " + csNamespace +
                        "__Output_Type__c, " + csNamespace + "__Report_Document_Type__c FROM " + csNamespace +
                        "__CSR_Report_Document__c where " + csNamespace +
                        "__Report_Document_Type__c IN('SUBMISSION', 'INVESTIGATION', 'OTHER') AND " + csNamespace + "__Is_Deleted__c = false").getRecords();
    }

    @Override
    @Step("Get report by document type")
    public List<RecordModel> getReportByDocumentType(String documentType) {
        return SalesforceController.executeQuery(
                "SELECT  Id, " + csNamespace + "__CSR_Report__c, " + csNamespace + "__CSR_Report__r." + csNamespace + "__Destination__c, " + csNamespace + "__File_Name__c, " + csNamespace +
                        "__Output_Type__c, " + csNamespace + "__Report_Document_Type__c FROM " + csNamespace +
                        "__CSR_Report_Document__c where " + csNamespace +
                        "__Report_Document_Type__c = '" + documentType + "' and IsDeleted != true").getRecords();
    }

    @Override
    @Step("Get document type by report Id")
    public List<RecordModel> getDocumentTypeByRecordId(String reportId) {
        return SalesforceController.executeQuery(
                "SELECT  Id, " + csNamespace + "__CSR_Report__c, " + csNamespace + "__File_Name__c, " + csNamespace +
                        "__Output_Type__c, toLabel(" + csNamespace + "__Report_Document_Type__c) FROM " + csNamespace +
                        "__CSR_Report_Document__c where " + csNamespace +
                        "__CSR_Report__c = '" + reportId + "' AND " + csNamespace +
                        "__Report_Document_Type__c IN('SUBMISSION', 'INVESTIGATION', 'OTHER')").getRecords();
    }

    @Override
    @Step("Get document by report Id and document type")
    public List<RecordModel> getDocumentByRecordIdAndType(String reportId, String documentType) {
        return SalesforceController.executeQuery(
                "SELECT " + csNamespace + "__Date_Added__c, " + csNamespace + "__File_Name__c, " + csNamespace + "__Report_Document_Type__c  FROM " + csNamespace + "__CSR_Report_Document__c" +
                        " where " + csNamespace + "__CSR_Report__c='" + reportId + "' and " + csNamespace + "__Report_Document_Type__c = '" + documentType + "'").getRecords();
    }

    @Override
    @Step("Get License Code Type")
    public String getLicenseCodeType(String licenseNumberTypeId) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__License_Code_Type_EN__c, Id FROM " + coreNamespace + "__Ref_License_Code_Type__c where id='" + licenseNumberTypeId + "'").getRecords().get(0).getLicenseCodeType();
    }

    @Override
    @Step("Get Case Id with study")
    public List<RecordModel> getCacesIdWithStudy() {
        return SalesforceController.executeQuery("SELECT Id, " + coreNamespace + "__CSR__c FROM " + coreNamespace + "__CSR_Study__c").getRecords();
    }

    @Override
    @Step("Get report from id by report form name: {reportForm}")
    public List<RecordModel> getRecordProduct() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR__c, Id, OwnerId, " + coreNamespace + "__Company_Drug_Code__c, Name " +
                        "FROM " + coreNamespace + "__CSR_Product__c where " + coreNamespace + "__Product_Variation__c !=null  and " +
                        coreNamespace + "__Drug_Type__c = 'S'").getRecords();
    }

    @Override
    @Step("Get country by id")
    public List<RecordModel> getCountriesById(List<String> id) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Country_Name_EN__c, Id FROM " + coreNamespace + "__Ref_Country__c where Id IN (" + id + ")").getRecords();
    }

    @Override
    @Step("Get Case Country by CSR Numbers")
    public List<RecordModel> getCasesCountryByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c," + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c  FROM Case where " + coreNamespace + "__CSR_Number__c IN (" + csrNumber + ")").getRecords();
    }

    @Override
    @Step("Get Cases Status by CSR Numbers")
    public List<RecordModel> getCasesStatusByCsrNumber(String csrNumber, String status) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c," + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c  FROM Case where " + coreNamespace + "__CSR_Number__c IN (" + csrNumber + ") AND " + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='" + status + "'").getRecords();
    }

    @Override
    @Step("Get Local Receipt Date by CSR Numbers")
    public List<RecordModel> getLocalReceiptDateByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Local_Receipt_Date_v1__c, " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c FROM " + coreNamespace + "__CSR_Version__c where " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c IN (" + csrNumber + ")").getRecords();
    }

    @Override
    public List<RecordModel> getCentralReceiptDateByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Central_Receipt_Date_v1__c, " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c FROM " + coreNamespace + "__CSR_Version__c where " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c IN ('" + csrNumber + "')").getRecords();
    }

    @Override
    @Step("Get Cases Date by CSR Numbers")
    public List<RecordModel> getCasesDateByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " +coreNamespace+"__Manufacturer_Receipt_Date_v1__c FROM Case where " +coreNamespace+"__CSR_Number__c IN ('" + csrNumber +  "')").getRecords();
    }

    @Override
    @Step("Get Cases Date by CSR Numbers")
    public List<RecordModel> getReportDueDateByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " + csNamespace + "__Date_Due__c   FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c='" + csrNumber + "'").getRecords();
    }

    @Override
    @Step("Get Cases Name by CSR Numbers")
    public List<RecordModel> getReportNameByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT " + csNamespace + "__Report_Name_EN__c   FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c='" + csrNumber + "'").getRecords();
    }

    @Override
    @Step("Get report with document")
    public List<RecordModel> getReportsTransmittedDateByCSRNumber(String csrNumber, String reportName) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__Date_Transmitted__c, " +
                        csNamespace + "__Central_Receipt_Date_v1__c, " +
                        csNamespace + "__Report_Name_EN__c, " +
                        csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c FROM " +
                        csNamespace + "__CSR_Report__c where " + csNamespace + "__Report_Name_EN__c IN(" + reportName + ") ORDER BY createdDate DESC").getRecords();
    }
}