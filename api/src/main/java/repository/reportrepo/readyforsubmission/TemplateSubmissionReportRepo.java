package repository.reportrepo.readyforsubmission;

import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;


public class TemplateSubmissionReportRepo implements ISubmissionReportDataRepo {

    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    private String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();

    @Override
    @Step("Get all reports")
    public List<RecordModel> getReports() {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                                + csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__License_Number__c," + csNamespace + "__Central_Receipt_Date_v1__c, "  +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " +  csNamespace + "__Initial_Followup__c," +
                                csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " + csNamespace + "__CSR_Report__c where " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Ready For Submission' AND " + csNamespace + "__CSR__c!='' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU'AND "  + csNamespace + "__Destination__c !=null")
                .getRecords();
    }

    @Override
    @Step("Get report by caseId: {caseId}")
    public List<RecordModel> getReportByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__License_Number__c FROM " +
                        csNamespace + "__CSR_Report__c where (" + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' OR "
                        + csNamespace + "__Status__r." +  coreNamespace + "__Report_Status_EN__c = 'ACK Awaited')  AND " + csNamespace + "__CSR__c='" + caseId +
                        "'").getRecords();
    }

    @Override
    @Step("Get report by csrNumber: {csrNumber}")
    public List<RecordModel> getReportByCaseCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, "
                        + csNamespace + "__License_Number__c, " + csNamespace + "__Initial_Followup__c,"
                        + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, "
                        + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where ("
                        + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' OR  "
                        + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Awaited' )"
                        + "AND " + csNamespace + "__CSR__r." + coreNamespace+"__CSR_Number__c='" + csrNumber + "'").getRecords();

    }

    @Override
    @Step("Get report by csrNumber: {csrNumber}")
    public List<RecordModel> getReportForInitialCaseByCaseCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT Id, "+csNamespace+"__Initial_Followup__c, "+csNamespace+"__CSR_Version_Number__c, "+csNamespace+"__CSR__c, " +
                        csNamespace+"__Report_Name_EN__c, " +
                        csNamespace+"__Report_Form__c, "+csNamespace+"__Destination__c, "+csNamespace+"__Product_Name__c, " +
                        csNamespace+"__Status__c, " +
                        csNamespace+"__License_Name__c, "+csNamespace+"__License_Number_Type__c, "+csNamespace+"__Protect_Confidentiality__c, " +
                        csNamespace+"__Protect_Study_Information__c, "+csNamespace+"__Submit_Notes__c, "+csNamespace+"__License_Number__c, " +
                        csNamespace+"__License_v1__r."+coreNamespace+"__Region__r."+coreNamespace+"__Region_Name_EN__c, "+csNamespace+"__License_v1__r." +
                        coreNamespace+"__Country__r."+coreNamespace+"__Code__c, "+csNamespace+"__License_v1__r."+coreNamespace+"__License_Type__r." +
                        coreNamespace+"__License_Category_v1__c FROM "+csNamespace+"__CSR_Report__c where "+csNamespace+"__CSR__r." +
                        coreNamespace+"__CSR_Number__c='"+csrNumber+"' AND "+csNamespace+"__CSR_Version_Number__c=0 " +
                        "AND "+csNamespace+"__Scheduling_Method__c!='REP_RULE'").getRecords();
    }

    @Override
    public List<RecordModel> getReportForFollowUpCaseByCaseCsrNumber(String csrNumber, String caseVersionNumber) {
        return SalesforceController.executeQuery(
                "SELECT Id, "+csNamespace+"__Initial_Followup__c, "+csNamespace+"__CSR_Version_Number__c, "+csNamespace+"__CSR__c, " +
                        csNamespace+"__Report_Name_EN__c, " +
                        csNamespace+"__Report_Form__c, "+csNamespace+"__Destination__c, "+csNamespace+"__Product_Name__c, " +
                        csNamespace+"__Status__c, " +
                        csNamespace+"__License_Name__c, "+csNamespace+"__License_Number_Type__c, "+csNamespace+"__Protect_Confidentiality__c, " +
                        csNamespace+"__Protect_Study_Information__c, "+csNamespace+"__Submit_Notes__c, "+csNamespace+"__License_Number__c, " +
                        csNamespace+"__License_v1__r."+coreNamespace+"__Region__r."+coreNamespace+"__Region_Name_EN__c, "+csNamespace+"__License_v1__r." +
                        coreNamespace+"__Country__r."+coreNamespace+"__Code__c, "+csNamespace+"__License_v1__r."+coreNamespace+"__License_Type__r." +
                        coreNamespace+"__License_Category_v1__c FROM "+csNamespace+"__CSR_Report__c where "+csNamespace+"__CSR__r." +
                        coreNamespace+"__CSR_Number__c='"+csrNumber+"' AND "+csNamespace+"__CSR_Version_Number__c="+caseVersionNumber + " AND "
                        +csNamespace+"__Scheduling_Method__c!='REP_RULE'").getRecords();
    }

    @Override
    @Step("Get report by csrNumber: {csrNumber}")
    public List<RecordModel> getReportByCaseCsrNumberForAnyTab(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, "
                        + csNamespace + "__License_Number__c, " + csNamespace + "__Initial_Followup__c,"
                        + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, "
                        + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where " + csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c='" + csrNumber + "' AND "+csNamespace+"__Scheduling_Method__c !='REP_RULE'").getRecords();
    }

    @Override
    @Step("Get 'Ready for Submission' reports")
    public List<RecordModel> getReadyForSubmissionReports() {
        return SalesforceController.executeQuery(  "SELECT Id, "+ csNamespace + "__CSR__c, "+ csNamespace + "__Report_Name_EN__c, "+ csNamespace + "__Report_Form__c, "+ csNamespace + "__Destination__c, " +
                csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " +
                csNamespace + "__Product_Name__c, "+ csNamespace + "__Status__c, "+ csNamespace + "__License_Name__c, "+ csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__c, " +
                csNamespace + "__License_Number_Type__c, "+ csNamespace + "__Protect_Confidentiality__c, " +
                csNamespace + "__Protect_Study_Information__c, "+ csNamespace + "__Submit_Notes__c, "+ csNamespace + "__Report_Type__c," + csNamespace + "__Initial_Followup__c," +
                csNamespace + "__License_Number__c,"+ csNamespace + "__Central_Receipt_Date_v1__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                " FROM "+ csNamespace + "__CSR_Report__c where " +
                csNamespace + "__CSR__c!='' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission' AND (" +
                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' OR "+  csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Awaited') AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU' AND ( NOT " + csNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c IN(1,2,3))").getRecords();
    }

    @Override
    @Step("Get 'Ready for Submission' reports")
    public List<RecordModel> getAllReadyForSubmissionReports() {
        return SalesforceController.executeQuery("SELECT Id, "+ csNamespace + "__CSR__c, "+ csNamespace + "__Report_Name_EN__c, "+ csNamespace + "__Report_Form__c, "+ csNamespace + "__Destination__c, " +
                        csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " +
                        csNamespace + "__Date_Due__c, " + csNamespace + "__Initial_Followup__c," +
                        csNamespace + "__Product_Name__c, "+ csNamespace + "__Status__r."+ coreNamespace + "__Report_Status_EN__c, "+ csNamespace + "__License_Name__c, " +
                        csNamespace + "__License_Number_Type__c, "+ csNamespace + "__Protect_Confidentiality__c, " +
                        csNamespace + "__Protect_Study_Information__c, "+ csNamespace + "__Submit_Notes__c, "+ csNamespace + "__Report_Type__c," +
                        csNamespace + "__License_Number__c,"+ csNamespace + "__Central_Receipt_Date_v1__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" + " FROM "+ csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__CSR__c!='' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission' AND (" +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' OR ("+ csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'ACK Awaited'" +
                        " AND (NOT "+ csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25E2B%25')))  AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU'AND "  + csNamespace + "__Destination__c !=null"
                        + " AND ( NOT " + csNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c IN(1,2,3)) ORDER BY CreatedDate DESC LIMIT 1000")
                .getRecords();

    }

    @Override
    @Step("Get 'Ready for Submission' E2B reports")
    public List<RecordModel> getReadyForSubmissionE2BReports() {
        return SalesforceController.executeQuery("SELECT Id," + csNamespace + "__Report_Name_EN__c,"+ csNamespace + "__CSR__c, " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c,  " +
                csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c,  " +
                csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " +
                csNamespace + "__Report_Form__c, "+ csNamespace + "__Destination__c, "  + csNamespace + "__Initial_Followup__c," +
                csNamespace + "__Product_Name__c, "+ csNamespace + "__Status__c, "+ csNamespace + "__License_Name__c, " +
                csNamespace + "__License_Number_Type__c, "+ csNamespace + "__Protect_Confidentiality__c, " +
                csNamespace + "__Protect_Study_Information__c, "+ csNamespace + "__Submit_Notes__c, "+ csNamespace + "__Report_Type__c," +
                csNamespace + "__License_Number__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                " FROM " + csNamespace + "__CSR_Report__c " +
                "where  " + csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' and " + csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25E2B%25'" +
                "AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c = 'Submission' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU'").getRecords();
    }

    @Override
    @Step("Get 'Ready for Submission' reports with whole data")
    public List<RecordModel> getReadyForSubmissionAllDetailsReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace  + csNamespace + "__Initial_Followup__c," +
                        "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__License_Number__c," + csNamespace + "__Central_Receipt_Date_v1__c, " + csNamespace +"__Date_Submitted__c, " + csNamespace +"__Acknowledgement_Status__c, " +
                        csNamespace +"__Date_Scheduled__c, " + csNamespace + "__Date_Due__c, " + csNamespace + "__Date_Approved__c, " + csNamespace + "__Date_Transmitted__c, " + csNamespace + "__Date_Generated__c, " + csNamespace + "__Date_Acknowledged__c, " +
                        csNamespace + "__Non_Submission_Reason_Text_EN__c, " + csNamespace + "__Justification__c, " + csNamespace + "__Justification_Text_EN__c, " + csNamespace + "__Protect_Confidentiality__c, " +
                        csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Approval_Justification__c, " + csNamespace + "__Time_Frame__c, " + csNamespace + "__Submit_Notes__c, " +
                        csNamespace + "__Report_Type__c, " + csNamespace + "__MDN_Received_Date__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready For Submission' AND " +
                        csNamespace + "__CSR__c!=''  AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU'").getRecords();
    }

    @Override
    @Step("Get report from id by report form name: {reportForm}")
    public List<RecordModel> getReportFormIdByReportFormName(String reportForm){
        return SalesforceController.executeQuery("SELECT Id, " + coreNamespace + "__Form_Name_EN__c FROM " + coreNamespace + "__Ref_Report_Form__c where " + coreNamespace + "__Form_Name_EN__c  LIKE '%25" + reportForm + "%25'").getRecords();
    }
}