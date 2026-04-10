package repository.reportrepo.scheduled;

import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;

public class TemplateScheduledReportRepo implements IReportScheduledDataRepo {

    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    private String coreNamespace = EnvironmentHelper.ENV.getCSNameSpace();

    @Override
    @Step("Get Reports")
    public List<RecordModel> getReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c," + csNamespace + "__Output_Type__c," +
                        csNamespace + "__License_Name__c, " + csNamespace + "__Time_Frame__c, "+ csNamespace + "__License_Number_Type__c, " +
                        csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, " +
                        csNamespace + "__License_Number__c FROM " + csNamespace + "__CSR_Report__c where " + csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                        coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__Destination__c !='' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU'")
                .getRecords();
    }

    @Override
    @Step("Get Scheduled Reports")
    public List<RecordModel> getSchedulerReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                        "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c, " +
                        csNamespace + "__Version_Type__c, " +
                        csNamespace + "__Initial_Followup__c, " +
                        csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c," +
                        csNamespace + "__License_Number_Type__r." +coreNamespace + "__License_Code_Type_EN__c, " +
                         csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " + csNamespace + "__Version_Type__r." + coreNamespace + "__Version_Type_EN__c, " +
                        csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, "
                        + csNamespace + "__CSR__r." + coreNamespace + "__Manufacturer_Receipt_Date_v1__c," +
                        csNamespace + "__License_Name__c, " + csNamespace + "__Time_Frame__c, "+ csNamespace + "__License_Number_Type__c, " +
                        csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, " +
                        csNamespace + "__License_Number__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where (" +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Scheduled' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'In Progress' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Generation Error' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission Error' OR "  +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Submitted' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Transmission In Progress' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Validation Error') AND " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                        coreNamespace + "__State_EN__c='Submission' AND "+ csNamespace + "__Country__c !='' AND "  + csNamespace + "__Destination__c !='' AND "+ csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU' ORDER BY CreatedDate DESC LIMIT 2000")
                .getRecords();
    }

    @Override
    @Step("Get Reports with destination: {destination}")
    public List<RecordModel> getReportsWithDestination(String destination) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " +  csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " + csNamespace +
                        "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c," + csNamespace + "__Initial_Followup__c," +
                        csNamespace + "__Version_Type__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__Time_Frame__c, "+ csNamespace + "__License_Number_Type__c, " +
                        csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, " +
                        csNamespace + "__License_Number__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                        coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__Destination__c !=''  AND " + csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c != 'EU Global BU' ORDER BY createdDate DESC")
                .getRecords();
    }

    @Override
    @Step("Get scheduled reports with generation error")
    public List<RecordModel> getSchedulerReportsByStatus(String status) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c," +
                        csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " + csNamespace + "__Protect_Confidentiality__c, "
                        + csNamespace + "__License_Number__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = '" + status + "' AND " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace +
                        "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission'  AND " + csNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c = 0 AND " + csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c = 'US Global BU' ORDER BY createdDate DESC").getRecords();
    }

    @Override
    @Step("Get Data Entry reports with generation error")
    public List<RecordModel> getDataEntryReportsByStatus(String status) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " +
                        csNamespace +"__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c," +
                        csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " + csNamespace + "__Protect_Confidentiality__c, "
                        + csNamespace + "__License_Number__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = '" + status + "' AND " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Business_Unit__r." + coreNamespace + "__Name_EN__c = 'US Global BU'  AND " + csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c = 'United States'").getRecords();
    }

    @Override
    @Step("Get Data Entry reports with generation error")
    public List<RecordModel> getDataEntryReportsByCaseNumber(String caseNumber) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " +  csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c, "  + csNamespace + "__License_Name__c, "
                                + csNamespace + "__Time_Frame__c, "+  csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " +
                                csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "
                                + csNamespace + "__License_Number_Type__c, " + csNamespace + "__License_Number__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " + csNamespace + "__CSR_Report__c where (" + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Scheduled' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'In Progress' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Generation Error' OR " + csNamespace + "__Status__r." +
                                coreNamespace + "__Report_Status_EN__c = 'Validation Error') AND " + csNamespace +
                                "__CSR__r."+coreNamespace+"__CSR_Number__c!='' AND  " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c='" + caseNumber + "' AND " + csNamespace + "__Destination__c != ''")
                .getRecords();
    }

    @Override
    @Step("Get reports with generation error data")
    public List<RecordModel> getReportsWithGenerationErrorStatus() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__Error_Message__c, " + csNamespace + "__Report__c, " + csNamespace + "__Calculated_CSR_Id__c FROM " + csNamespace + "__CSR_Report_Validation_Error__c").getRecords();
    }

    @Override
    @Step("Get reports with scheduled status")
    public List<RecordModel> getReportsWithScheduledStatus() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace +
                        "__CSR_Report__c where " + csNamespace + "__Status__r." + coreNamespace +
                        "__Report_Status_EN__c = 'Scheduled' AND " + csNamespace + "__CSR__c!='' AND " + csNamespace +
                        "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                        "__State_EN__c='Submission'").getRecords();
    }

    @Override
    @Step("Get scheduler report by caseId: {caseId}")
    public List<RecordModel> getSchedulerReportsByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " +
                                csNamespace +"__Product_Name__c, " + csNamespace + "__Status__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " + csNamespace +
                                "__CSR_Report__c where (" + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Scheduled' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'In Progress' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Generation Error' OR " + csNamespace + "__Status__r." +
                                coreNamespace + "__Report_Status_EN__c = 'Validation Error') AND " + csNamespace +
                                "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                                coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__CSR__c ='" + caseId + "'")
                .getRecords();
    }

    @Override
    @Step("Get report by caseId: {caseId}")
    public List<RecordModel> getReportByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " +  csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__Status__c, " + csNamespace + "__Output_Type__c, "  + csNamespace + "__License_Name__c, "
                                + csNamespace + "__Time_Frame__c, "+  csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " +
                                csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "
                                + csNamespace + "__License_Number_Type__c, " + csNamespace + "__License_Number__c, "  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " + csNamespace + "__CSR_Report__c where (" + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Scheduled' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'In Progress' OR " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Generation Error' OR " + csNamespace + "__Status__r." +
                                coreNamespace + "__Report_Status_EN__c = 'Validation Error') AND " + csNamespace +
                                "__CSR__r."+coreNamespace+"__CSR_Number__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                                coreNamespace + "__State_EN__c='Submission' AND  " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c='" + caseId + "' AND " + csNamespace + "__Destination__c != ''")
                .getRecords();
    }

    @Override
    @Step("Get Scheduled Reports by Case Version: {initialOrFu},  and MRD Date hour: {hour}")
    public List<RecordModel> getSchedulerReportsByCaseMrdAndVersion(String initialOrFu, String hour) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                        "__Product_Name__c,"
                        + csNamespace + "__Status__c, "
                        + csNamespace + "__Output_Type__c,"
                        + csNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c,"
                        + csNamespace + "__CSR__r." + coreNamespace + "__Seriousness_Text__c, "
                        + csNamespace + "__License_Name__c, "
                        + csNamespace + "__Time_Frame__c, "
                        + csNamespace + "__License_Number_Type__c, "
                        + csNamespace + "__Initial_Followup__c,"
                        + csNamespace + "__Protect_Confidentiality__c, "
                        + csNamespace + "__Protect_Study_Information__c, "
                        + csNamespace + "__Submit_Notes__c, "
                        + csNamespace + "__Report_Type__c, "
                        + csNamespace + "__License_Number__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace + "__CSR_Report__c where (" +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Scheduled' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'In Progress' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Generation Error' OR " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Validation Error') AND " +
                        csNamespace + "__CSR__c!='' AND " + csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." +
                        coreNamespace + "__State_EN__c='Submission' AND " + csNamespace + "__Destination__c !=''" +
                        "AND " + csNamespace + "__CSR__r." + coreNamespace + "__Initial_FU__c = '" + initialOrFu + "'")
                .getRecords();
    }


    @Override
    @Step("get Docs For Inclusion In Final Report")
    public List<RecordModel> getDocsForInclusionInFinalReport(String caseId) {
        return SalesforceController.executeQuery(
        "SELECT Id, "+ csNamespace + "__Report_Name_EN__c, "+ csNamespace + "__Output_Type__c, " + csNamespace + "__Date_Due__c, " + csNamespace + "__Status__c, "
                + csNamespace + "__docs_for_inclusion_in_final_report__c" +
                " FROM "+ csNamespace + "__CSR_Report__c" + " where "+ csNamespace + "__CSR__c in ('" + caseId + "')").getRecords();
    }

    @Override
    @Step("get Docs Report")
    public List<RecordModel> getDocsForReport(String caseId) {
        return SalesforceController.executeQuery(
                "SELECT Id, "+ coreNamespace + "__Original_File_Name__c FROM " + coreNamespace + "__CSR_Document__c WHERE " + coreNamespace + "__CSR__c = '"+caseId+"' AND " + coreNamespace + "__Deleted__c != true").getRecords();
    }

    @Override
    @Step("Get Licenses name by code: {licenseCode}")
    public List<RecordModel> getLicenseNamesByCode(String licenseCode) {
        return SalesforceController.executeQuery("SELECT " + coreNamespace + "__License__r." + coreNamespace + "__License_Name_v1__c  FROM "
                + coreNamespace + "__Ref_License_Code_License__c WHERE " + coreNamespace + "__License_Code_Type__r." + coreNamespace + "__License_Code_Type_EN__c ='" + licenseCode + "'").getRecords();
    }
}
