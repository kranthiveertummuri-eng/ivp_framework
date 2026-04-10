package repository.reportrepo.regulatoryreports;

import data.models.sfobjects.RecordModel;
import helpers.EnvironmentHelper;
import io.qameta.allure.Step;
import salesforce.SalesforceController;

import java.util.List;

public class TemplateRegulatoryReportRepo implements RegulatoryReportDataRepo {

    private String csNamespace = EnvironmentHelper.ENV.getCSNameSpace();
    private String coreNamespace = EnvironmentHelper.ENV.getCoreNameSpace();

    @Override
    @Step("Get Cases Id from Product table for Not Suspected Drug Type")
    public List<RecordModel> getCasesIdWithNotSuspectedProducts() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR__r.Id FROM " + coreNamespace + "__CSR_Product__c" +
                        " where " + coreNamespace + "__Drug_Type__c NOT IN('S', '') and " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c !='' and " + coreNamespace + "__CSR__r.CreatedDate = LAST_N_DAYS:30 " +
                        "and " + coreNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c = 'Data Entry' and " + coreNamespace + "__CSR__r." + coreNamespace + "__Initial_FU__c ='Initial' and " + coreNamespace + "__CSR__r." + coreNamespace + "__FU_Received__c=''").getRecords();
    }

    @Override
    @Step("Get Cases Id from Product table for Suspected Drug Type")
    public List<RecordModel> getCasesIdWithSuspectedProducts() {
        return SalesforceController.executeQuery(
                "SELECT " + coreNamespace + "__CSR__r.Id FROM " + coreNamespace + "__CSR_Product__c" +
                        " where " + coreNamespace + "__CSR__r." + coreNamespace + "__CSR_Number__c !='' and " + coreNamespace + "__Drug_Type__c IN('S') and " + coreNamespace + "__CSR__r.CreatedDate = LAST_N_DAYS:15 " +
                        " and " + coreNamespace + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c = 'Data Entry' and " + coreNamespace + "__CSR__r." + coreNamespace + "__Country__c!=''" +
                        " and " + coreNamespace + "__License_Type__c !='' and " + coreNamespace + "__License_Number__c !='' and " + coreNamespace + "__License_Number_Type__c !='' and " + coreNamespace + "__License_Name__c !=''").getRecords();
    }

    @Override
    @Step("Get Reports By Status And Output Type")
    public List<RecordModel> getReportsByStatusAndOutputType(String status, String outputType) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace  + "__CSR__c, " + csNamespace  + "__Report_Name_EN__c, " + csNamespace  + "__Report_Form__c," +
                        csNamespace  + "__Destination__c, " + csNamespace  + "__Product_Name__c, " + csNamespace  + "__Status__c," +
                        csNamespace  + "__Output_Type__c, " + csNamespace  + "__Version_Type__c, " + csNamespace  + "__License_Name__c," +
                        csNamespace  + "__License_Number_Type__c, " + csNamespace  + "__Protect_Confidentiality__c, " + csNamespace  + "__License_Number__c," +
                         csNamespace  + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c,"  + csNamespace + "__License_v1__r." + coreNamespace + "__Region__r." + coreNamespace + "__Region_Name_EN__c, " +
                        csNamespace + "__License_v1__r." + coreNamespace + "__Country__r." + coreNamespace + "__Code__c, " + csNamespace + "__License_v1__r." + coreNamespace + "__License_Type__r." + coreNamespace + "__License_Category_v1__c" +
                        " FROM " + csNamespace  + "__CSR_Report__c" +
                        " where " + csNamespace  + "__Status__r." + coreNamespace + "__Report_Status_EN__c = '" + status + "' AND " + csNamespace  + "__CSR__c!=''" +
                        " AND " + csNamespace  + "__CSR__r." + coreNamespace + "__Workflow_Status__r." + coreNamespace + "__State_EN__c='Data Entry'" +
                        " AND " + csNamespace  + "__Output_Type__c = '" + outputType + "' AND CreatedDate = LAST_N_DAYS:30").getRecords();
    }

    @Override
    @Step("Get Reports Id With Document By Report Status")
    public List<RecordModel> getReportsIdWithDocumentByReportStatus(String status) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace  + "__CSR_Report__c FROM " + csNamespace  + "__CSR_Report_Document__c" +
                        " where " + csNamespace  + "__CSR_Report__r." + csNamespace  + "__Status__r." + coreNamespace + "__Report_Status_EN__c = '" + status + "' and " + csNamespace  + "__Is_Deleted__c = false").getRecords();
    }

    @Override
    @Step("Get reports")
    public List<RecordModel> getReports() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + csNamespace + "__CSR__c FROM " + csNamespace + "__CSR_Report__c").getRecords();
    }

    @Override
    @Step("Get Cases")
    public List<RecordModel> getCases() {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR_Number__c, " + coreNamespace + "__Country__c FROM Case " +
                        " where " + coreNamespace + "__CSR_Number__c != '' and " + coreNamespace + "__Country__c !=''  and " + coreNamespace + "__Version_Number__c = 0 and " + coreNamespace + "__FU_Received__c = '' and CreatedDate = LAST_N_DAYS:30").getRecords();
    }

    @Override
    @Step("Get Product License By CaseId: {caseId}")
    public List<RecordModel> getProductLicenseByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c, " + coreNamespace + "__License_Country_Name__c, " + coreNamespace + "__License_Number_Type__r." + coreNamespace + "__License_Code_Type_EN__c, " +
                        coreNamespace + "__Concentration_Strength__c, " + coreNamespace + "__Concentration_Strength_Unit__r." + coreNamespace + "__Unit_EN__c, " +
                        coreNamespace + "__Formulation__r." + coreNamespace + "__Formulation_EN__c, " + coreNamespace + "__Product_Name_As_Reported_EN__c , " + coreNamespace + "__License_Number__c " +
                        " FROM " + coreNamespace + "__CSR_Product__c " +
                        " WHERE " + coreNamespace + "__CSR__r.Id = '" + caseId + "'").getRecords();
    }

    @Override
    @Step("Get Product By CaseId: {caseId}")
    public List<RecordModel> getProductByCaseId(String caseId) {
        return SalesforceController.executeQuery(
                "SELECT Id, " + coreNamespace + "__CSR__r." + coreNamespace + "__Version_Number__c, " + coreNamespace + "__License_Country_Name__c, " + coreNamespace + "__License_Number_Type__r." + coreNamespace + "__License_Code_Type_EN__c, " +
                        coreNamespace + "__Concentration_Strength__c, " + coreNamespace + "__Concentration_Strength_Unit__r." + coreNamespace + "__Unit_EN__c, " +
                        coreNamespace + "__Formulation__r." + coreNamespace + "__Formulation_EN__c, " + coreNamespace + "__Product_Name_As_Reported_EN__c , " + coreNamespace + "__License_Number__c FROM " + coreNamespace + "__CSR_Product__c " +
                        " WHERE " + coreNamespace + "__CSR__r.Id = '" + caseId + "'").getRecords();
    }
}
