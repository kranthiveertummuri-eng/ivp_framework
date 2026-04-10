package repository.reportrepo.submissiontracking;


import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;


public class TemplateSubmissionTrackingReportRepo implements ISubmissionTrackingReportDataRepo {

    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    private String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();

    @Override
    @Step("Get submission Tracking reports")
    public List<RecordModel> getSubmissionTrackingReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__r."+ coreNamespace +"__CSR_Number__c, " + csNamespace + "__CaseNumber__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                        "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__License_Number__c, "
                        + csNamespace + "__CSR__c,"
                        + csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c,"
                        + csNamespace + "__Initial_Followup__c,"
                        + csNamespace + "__Date_Submission_Initiated__c, "
                        + csNamespace + "__Date_Transmitted_by_Sender_Gateway__c, "
                        + csNamespace + "__MDN_Received_Date__c, "
                        + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, "
                        + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c,"
                        + csNamespace + "__Time_Frame__c, "+csNamespace + "__Protect_Confidentiality__c, "
                        + csNamespace + "__Protect_Study_Information__c, "+ csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "+
                        csNamespace + "__Acknowledgement_Status__c," + csNamespace + "__Date_Acknowledged__c FROM " + csNamespace + "__CSR_Report__c where (" +
                        "(" + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Awaited' AND "+ csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25E2B%25')" + "OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Rejected' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission Error' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission In Progress' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmitted' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'NACK Received'" + " OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'MDN Received'" + " OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'MDN Error'" + " OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Error'" + " OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'No Submission Required' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Submitted') " + " AND " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__Report_Name_EN__c != '' AND Id != '' AND "+
                        csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                        "__State_EN__c='Submission' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU' " +
                        " AND "  + csNamespace + "__Destination__c !=null ORDER BY CreatedDate DESC")
                .getRecords();
    }

    @Override
    @Step("Get submission Tracking reports For EU User")
    public List<RecordModel> getSubmissionTrackingReportsForEUUser() {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__r."+ coreNamespace +"__CSR_Number__c, " + csNamespace + "__CaseNumber__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                                + csNamespace + "__License_Number__c, "
                                + csNamespace + "__CSR__c,"
                                + csNamespace + "__Date_Submission_Initiated__c, "
                                + csNamespace + "__Date_Transmitted_by_Sender_Gateway__c, "
                                + csNamespace + "__MDN_Received_Date__c, "
                                + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, "
                                + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c,"
                                + csNamespace + "__Time_Frame__c, "+csNamespace + "__Protect_Confidentiality__c, "
                                + csNamespace + "__Protect_Study_Information__c, "+ csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "+
                                csNamespace + "__Acknowledgement_Status__c," + csNamespace + "__Date_Acknowledged__c FROM " + csNamespace + "__CSR_Report__c where (" +
                                "(" + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Awaited' AND "+ csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25E2B%25')" + "OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Rejected' OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission Error' OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission In Progress' OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmitted' OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'NACK Received'" + " OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'MDN Received'" + " OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'MDN Error'" + " OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Error'" + " OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'No Submission Required' OR " +
                                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Submitted') " + " AND " +
                                csNamespace + "__CSR__c!='' AND " + csNamespace + "__Report_Name_EN__c != '' AND Id != '' AND "+
                                csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                                "__State_EN__c='Submission' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c = 'EU Global BU' " +
                                " AND "  + csNamespace + "__Destination__c !=null")
                .getRecords();
    }

    @Override
    @Step("Get report status id by Status Name")
    public String getReportStatusIdByStatusName(String statusName) {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__Report_Status_EN__c, Id FROM " + coreNamespace +
                        "__Ref_Report_Status__c WHERE " + coreNamespace + "__Report_Status_EN__c = '" + statusName +
                        "'").getRecords().get(0).getId();
    }

    @Override
    @Step("Get ack id by ack code: {ackCode}")
    public String getAckIdByAckCode(String ackCode) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__Code__c FROM " + coreNamespace + "__Ref_Transmission_Ack__c where " +
                        coreNamespace + "__Code__c = '" + ackCode + "'").getRecords().get(0).getId();
    }

    @Override
    @Step("Get reportFromId by name: {reportFormName}")
    public List<RecordModel> getReportFormIdByName(String reportFormName) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__Form_Name_EN__c FROM " + coreNamespace +
                        "__Ref_Report_Form__c where " + coreNamespace + "__Form_Name_EN__c  LIKE '%25" +
                        reportFormName + "%25'").getRecords();
    }

    @Override
    @Step("Get report with ack document")
    public List<RecordModel> getReportWithAckDocument() {
        return SalesforceController.executeQuery(
                "SELECT  Id, " + csNamespace + "__CSR_Report__c, " + csNamespace + "__File_Name__c, " + csNamespace +
                        "__Output_Type__c, " + csNamespace + "__Report_Document_Type__c FROM " + csNamespace +
                        "__CSR_Report_Document__c where " + csNamespace +
                        "__Report_Document_Type__c = 'ACK_DECODED_VIEWER'").getRecords();
    }


    @Override
    @Step("Get 'Submission Tracking' reports with ReportForm={reportForm} and Date type={dateType}" )
    public List<RecordModel> getSubmissionTrackingReportsWithReportFormAndTime(String reportForm, String dateType, String hour) {
        return SalesforceController.executeQuery("SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " +
                        csNamespace + "__Report_Name_EN__c, " + csNamespace + "__Report_Form__c, " + csNamespace + "__Destination__c, " +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c, " +
                        csNamespace + "__License_Number__c, "
                        + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, "
                        + csNamespace + "__License_Number_Type__c, " + csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__MDN_Received_Date__c, " +
                        csNamespace + "__Date_Scheduled__c, " + csNamespace + "__Date_Approved__c, " + csNamespace + "__Date_Submitted__c, " + csNamespace + "__Date_Submission_Initiated__c, " + csNamespace + "__Date_Transmitted_by_Sender_Gateway__c, " +
                        csNamespace + "__Date_Acknowledged__c  "
                        + "FROM " + csNamespace + "__CSR_Report__c "
                        + "where " + csNamespace + "__CSR__c!='' "
                        + "AND HOUR_IN_DAY(" + csNamespace + dateType + ") < " + hour + " AND "
                        + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c IN('Submitted', 'Transmitted', 'Transmission in Progress', 'No Submission Required') AND " +
                        csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25" + reportForm + "%25' AND IsDeleted != true AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c = 'US Global BU'" +
                        "AND (NOT " + csNamespace + "__Report_Name_EN__c LIKE '%25FU%25') AND ( NOT " + csNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c IN(1,2,3)) AND " + csNamespace + "__Destination__c !=null")
                .getRecords();
    }

    @Override
    @Step("Get 'Ready for Submission' reports")
    public List<RecordModel> getRecordsWithDocumentDateAttached(String reportForm, String dateType, String hour) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " +  csNamespace + "__File_Name__c, " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__CSR__r.id, " +  csNamespace + "__Output_Type__c, " +  csNamespace + "__CSR_Report__r.Id, " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c," +
                                csNamespace + "__Report_Document_Type__c, " +  csNamespace + "__Date_Added__c, " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__Destination__r." + coreNamespace + "__Name_EN__c, " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c " +
                                "FROM " +  csNamespace + "__CSR_Report_Document__c"+
                                " where HOUR_IN_DAY(" + csNamespace +  dateType +" ) < " + hour + " and  " +
                                csNamespace + "__CSR_Report__r." +  csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c IN('Submitted', 'Transmitted', 'Transmission in Progress', 'No Submission Required')" +
                                "AND " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25" + reportForm + "%25' AND " +  csNamespace + "__CSR_Report__r." +  csNamespace + "__Destination__r." + coreNamespace + "__Name_EN__c != null")
                .getRecords();
    }
}
