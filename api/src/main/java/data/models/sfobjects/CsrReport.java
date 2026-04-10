package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CsrReport {
    @JsonProperty("Id")
    private String id;
    @JsonProperty("DIVPCSM__CSR__c")
    @JsonAlias("IVPCSM__CSR__c")
    private String csr;
    @JsonProperty("DIVPCSM__Report_Name_EN__c")
    @JsonAlias("IVPCSM__Report_Name_EN__c")
    private String reportName;
    @JsonProperty("DIVPCSM__Report_Form__c")
    @JsonAlias("IVPCSM__Report_Form__c")
    private String reportForm;
    @JsonProperty("DIVPCSM__Destination__c")
    @JsonAlias("IVPCSM__Destination__c")
    private String reportDestination;
    @JsonProperty("DIVPCSM__Product_Name__c")
    @JsonAlias("IVPCSM__Product_Name__c")
    private String reportProductName;
    @JsonProperty("DIVPCSM__Status__c")
    @JsonAlias("IVPCSM__Status__c")
    private String reportStatus;
    @JsonProperty("DIVPCSM__License_Name__c")
    @JsonAlias("IVPCSM__License_Name__c")
    private String reportLicenseName;
    @JsonProperty("DIVPCSM__License_Number_Type__c")
    @JsonAlias("IVPCSM__License_Number_Type__c")
    private String licenseNumberType;
    @JsonProperty("DIVPCSM__Protect_Confidentiality__c")
    @JsonAlias("IVPCSM__Protect_Confidentiality__c")
    private Boolean protectConfidentiality;
    @JsonProperty("DIVPCSM__Protect_Study_Information__c")
    @JsonAlias("IVPCSM__Protect_Study_Information__c")
    private Boolean protectStudyInformation;
    @JsonProperty("DIVPCSM__Submit_Notes__c")
    @JsonAlias("IVPCSM__Submit_Notes__c")
    private String submitNotes;
    @JsonProperty("DIVPCSM__Report_Type__c")
    @JsonAlias("IVPCSM__Report_Type__c")
    private String reportType;
    @JsonProperty("DIVPCSM__License_Number__c")
    @JsonAlias("IVPCSM__License_Number__c")
    private String licenseNumber;
    @JsonProperty("DIVPCSM__Central_Receipt_Date__c")
    @JsonAlias("IVPCSM__Central_Receipt_Date__c")
    private String centralReceiptDate;
    @JsonProperty("DIVPCSM__CSR__r")
    @JsonAlias("IVPCSM__CSR__r")
    private CsrCase csrCase;
    @JsonProperty("DIVPCSM__Destination__r")
    @JsonAlias("IVPCSM__Destination__r")
    private CsrReportValues destination_R;
    @JsonProperty("DIVPCSM__Report_Form__r")
    @JsonAlias("IVPCSM__Report_Form__r")
    private CsrReportValues reportForm_R;
}