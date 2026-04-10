package repository.caserepo;

import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;


public class TemplateCSRecordRepo implements ICaseDataRepo {

    private String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();
    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();

    @Override
    public List<RecordModel> getScheduledCases() {
        return SalesforceController.executeQuery(
          "SELECT Id, CaseNumber, " + coreNamespace + "__CSR_Number__c, Status, " + coreNamespace + "__Business_Unit_Code__c, " + coreNamespace + "__Business_Unit__c, " + coreNamespace + "__Case_Owner_Name__c, " + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c, " +
                coreNamespace + "__Type__r." + coreNamespace + "__Case_Type_EN__c, " + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c, " + coreNamespace + "__Calculated_Country__c" +
                " FROM Case where " + coreNamespace + "__CSR_Number__c !='' and " + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c = 'Submission' and " + coreNamespace + "__Business_Unit_Code__c='BU_US_GBL'"
        ).getRecords();
    }

    @Override
    @Step("Get suspect records for Data Entry Cases")
    public List<RecordModel> getSuspectRecordsForDataEntryCases() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR__c, Id, " + coreNamespace + "__Drug_Type__c FROM " + coreNamespace +
                        "__CSR_Product__c where " + coreNamespace + "__Product_Variation__c != '' AND " +
                        coreNamespace + "__Drug_Type__c='S' AND " + coreNamespace +  "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                        "__State_EN__c='Data Entry' AND " + coreNamespace + "__CSR__r." + coreNamespace + "__Record_Type_Value__c = 'CSR' AND " + coreNamespace +
                        "__Product_Name_As_Reported_EN__c != null AND " + coreNamespace + "__Study_Product_Group__c != null").getRecords();
    }

    @Override
    @Step("Get suspect records for Submission Cases")
    public List<RecordModel> getSuspectRecordsForSubmissionCases() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR__c, Id, "+ coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c, " + coreNamespace + "__Drug_Type__c, "+ coreNamespace + "__CSR__r." + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c FROM " + coreNamespace +
                        "__CSR_Product__c where " + coreNamespace + "__Product_Variation__c != '' AND " +
                        coreNamespace + "__Drug_Type__c='S' AND " + coreNamespace +  "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace +
                        "__State_EN__c='Submission' AND ( NOT " + coreNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c IN(1,2,3)) ORDER BY CreatedDate DESC LIMIT 20").getRecords();
    }

    @Override
    @Step("Get suspect records for Submission Cases")
    public List<RecordModel> getSubmissionCases() {
      return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c, Id FROM Case where " + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission' AND " + coreNamespace + "__CSR_Number__c LIKE '%25DUB-2020IVP-202211%25'").getRecords();
    }

    @Override
    @Step("Get suspect records for Closed Cases")
    public List<RecordModel> getClosedCases() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c, Id FROM Case where " + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Closed' " +
                        "AND "+coreNamespace+"__Country_Of_Incidence__r."+coreNamespace+"__Country_Name_EN__c = 'United States' " +
                        "AND "+coreNamespace+"__Archived__c=false AND "+coreNamespace+"__Version_Number__c=0 ORDER BY createdDate DESC").getRecords();
    }

    @Override
    @Step("Get suspect records for Archived Cases")
    public List<RecordModel> getArchivedCases() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c, Id FROM Case where " + coreNamespace +"__Archived__c = true " +
                        "AND "+coreNamespace+"__Country_Of_Incidence__r."+coreNamespace+"__Country_Name_EN__c = 'United States' " +
                        "AND "+coreNamespace+"__Version_Number__c=0 ORDER BY createdDate DESC").getRecords();
    }

    @Override
    public List<RecordModel> getReadyForSubmissionCases() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR_Number__c, " + coreNamespace + "__Version_Number__c, " +
                        coreNamespace + "__Calculated_Country__c FROM Case WHERE " + coreNamespace +
                        "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Submission'").getRecords();
    }

    @Override
    public List<RecordModel> getCasesWithId(String id) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR_Number__c, " + coreNamespace + "__Version_Number__c, " + coreNamespace + "__Country_Of_Incidence__r." + coreNamespace + "__Country_Name_EN__c, "+
                        coreNamespace + "__Calculated_Country__c FROM Case WHERE Id ='" + id + "'")
                .getRecords();
    }

    @Override
    public List<RecordModel> getCaseCsrNumberById(String id) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR_Number__c FROM Case WHERE Id ='" + id + "'").getRecords();
    }

    @Override
    public List<RecordModel> getCaseIdByCsrNumber(String csrNumber) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR_Number__c FROM Case WHERE " + coreNamespace + "__CSR_Number__c ='" + csrNumber + "'").getRecords();
    }

    @Override
    public List<RecordModel> getCSRCases() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR_Number__c, " + coreNamespace + "__Version_Number__c, " + coreNamespace +
                        "__Calculated_Country__c, " + coreNamespace + "__Record_Type_Value__c FROM Case " +
                        "WHERE " + coreNamespace + "__Calculated_Country__c !='' " +
                        "AND " + coreNamespace + "__CSR_Number__c !='' " +
                        "AND " + coreNamespace + "__Record_Type_Value__c !='' " +
                        "AND " + coreNamespace + "__Record_Type_Value__c = 'CSR' ORDER BY CreatedDate DESC")
                .getRecords();
    }
}