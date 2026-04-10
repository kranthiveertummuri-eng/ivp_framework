package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CS;

public enum CSRReportFields implements SObjectFields {
    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    CSR(NAMESPACE_CS + "__CSR__c", "Case"),
    CSR_VERSION_NUMBER(NAMESPACE_CS+"__CSR_Version_Number__c","CSR Version Number"),
    INITIAL_FOLLOWUP(NAMESPACE_CS+"__Initial_Followup__c","Initial Follow Up"),
    INITIAL_FOLLOWUP_LABEL(NAMESPACE_CS+"__Initial_Follow_Up_Label__c","Initial Followup Label"),
    REPORT_SEQUENCE_NUMBER(NAMESPACE_CS+"__Report_Sequence_Number__c","Report Sequence Number"),
    REPORT_FORM(NAMESPACE_CS+"__Report_Form__c","Report Form"),
    REPORT_TYPE(NAMESPACE_CS+"__Report_Type__c", "Report Type"),
    REPORT_NAME(NAMESPACE_CS+"__Report_Name_EN__c", "Report Name"),
    OUTPUT_TYPE(NAMESPACE_CS+"__Output_Type__c","Output Type"),
    STATUS(NAMESPACE_CS+"__Status_v1__c","Status"),
    BUSINESS_UNIT_CODE(NAMESPACE_CS+"__Business_Unit_Code__c","Business Unit Code"),
    CENTRAL_RECEIPT_DATE(NAMESPACE_CS+"__Central_Receipt_Date_v1__c","Central Receipt Date"),
    DESTINATION(NAMESPACE_CS+"__Destination__c","Destination"),
    LANGUAGE(NAMESPACE_CS+"__Language__c","Language"),
    PRODUCT_NAME(NAMESPACE_CS+"__Product_Name__c","Product Name"),
    PRODUCT(NAMESPACE_CS+"__Product__c","Product"),
    LICENSE_NAME(NAMESPACE_CS+"__License_Name__c","License Name"),
    LICENSE_NUMBER(NAMESPACE_CS+"__License_Number__c","License Number"),
    LICENSE_NUMBER_TYPE(NAMESPACE_CS+"__License_Number_Type__c","License Number Type"),
    PROTECT_CONFIDENTIALITY(NAMESPACE_CS+"__Protect_Confidentiality__c","Protect Confidentiality"),
    SCHEDULING_METHOD(NAMESPACE_CS+"__Scheduling_Method__c","Scheduling Method"),
    TIME_FRAME(NAMESPACE_CS+"__Time_Frame__c","Time Frame"),
    DATE_DUE(NAMESPACE_CS+"__Date_Due__c","Date Due"),
    DATE_GENERATED(NAMESPACE_CS+"__Date_Generated__c","Date Generated"),
    DATE_SCHEDULED(NAMESPACE_CS+"__Date_Scheduled__c","Date Scheduled"),
    IS_DELETED(NAMESPACE_CS+"__Is_Deleted__c","Is Deleted"),
    PERIODIC_REPORT(NAMESPACE_CS+"__Periodic_Report__c","Periodic Report"),
    WORKFLOW_STAGE(NAMESPACE_CS+"__Workflow_Stage__c","Workflow Stage"),
    MANUFACTURING_RECEIPT_DATE(NAMESPACE_CS+"__Manufacturer_Receipt_Date_v1__c	","Manufacturing Receipt Date"),
    SOURCE(NAMESPACE_CS+"__Source__c","Source"),
    CASE_BUSINESS_UNIT_CODE(NAMESPACE_CS+"__yyCase_Business_Unit_Code__c","Case Business Unit Code");

    public static final String CSR_REPORT_SOBJECT_NAME = NAMESPACE_CS + "__CSR_Report__c";
    private final String name;
    private final String label;

    CSRReportFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getLabel() {
        return label;
    }

}

