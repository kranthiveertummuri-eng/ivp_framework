package repository.reportrepo.approvalrequired;

import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;


public class TemplateApprovalRequiredReportRepo implements IApprovalRequiredReportDataRepo {

    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    private String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();

    @Override
    @Step("Get approval required reports")
    public List<RecordModel> getApprovalRequiredReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__Version_Type__r." + coreNamespace + "__Version_Type_EN__c, " +
                        csNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c, " +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " +
                        csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " +
                        csNamespace + "__Report_Type__c, " 
                        + csNamespace + "__License_Number__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " +
                        csNamespace + "__CSR_Report__c where " +
                        csNamespace + "__Status__r." + coreNamespace + "__Report_Status_EN__c = 'Ready for Review'  AND " + csNamespace + "__CSR__c!='' AND " +
                        csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission'").getRecords();
    }

    @Override
    @Step("Get approval E2B required reports")
    public List<RecordModel> getApprovalRequiredE2BReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c, " + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                        "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace + "__Initial_Followup__c," + csNamespace + "__Version_Type__r." + coreNamespace + "__Version_Type_EN__c, " +
                        csNamespace + "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " +
                        csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, "
                        + csNamespace + "__License_Number__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " +
                        csNamespace + "__CSR_Report__c where " + csNamespace + "__Status__r." + coreNamespace +
                        "__Report_Status_EN__c = 'Ready for Review'  AND " + csNamespace + "__CSR__c!='' AND " +
                        csNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                        "__State_EN__c='Submission' AND " + csNamespace + "__Report_Form__r." + coreNamespace + "__Form_Name_EN__c LIKE '%25E2B%25'"   ).getRecords();
    }

    @Override
    @Step("Get reports by case id: {caseId}")
    public List<RecordModel> getReportByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c, "+csNamespace+"__CSR__c," + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " +
                                csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, " +
                                csNamespace + "__License_Number__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " +
                                csNamespace + "__CSR_Report__c where " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Ready For Review' AND " +csNamespace +"__CSR__c='" + caseId + "'")
                .getRecords();
    }

    @Override
    @Step("Get reports by case number: {caseNumber}")
    public List<RecordModel> getReportByCaseNumber(String caseNumber) {
        return SalesforceController.executeQuery(
                        "SELECT Id, " + csNamespace + "__CSR__r."+coreNamespace+"__CSR_Number__c, "+csNamespace+"__CSR__c," + csNamespace + "__Report_Name_EN__c, " + csNamespace +
                                "__Report_Form__c, " + csNamespace + "__Destination__c, " + csNamespace +
                                "__Product_Name__c, " + csNamespace + "__Status__c, " + csNamespace + "__License_Name__c, " + csNamespace + "__License_Number_Type__c, " +
                                csNamespace + "__Protect_Confidentiality__c, " + csNamespace + "__Protect_Study_Information__c, " + csNamespace + "__Submit_Notes__c, " + csNamespace + "__Report_Type__c, " +
                                csNamespace + "__License_Number__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                                csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                                " FROM " +
                                csNamespace + "__CSR_Report__c where " + csNamespace + "__Status__r." + coreNamespace +
                                "__Report_Status_EN__c = 'Ready For Review' AND "+csNamespace+"__CSR__r."+coreNamespace+"__CSR_Number__c='" + caseNumber + "'")
                .getRecords();
    }
}
