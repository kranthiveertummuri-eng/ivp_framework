package data.sobjectfields;

import data.SystemProperties;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRVersionFields implements SObjectFields {

    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    MANUFACTURER_RECEIPT_DATE(SystemProperties.NAMESPACE_CORE + "__Manufacturer_Receipt_Date_v1__c", "Manufacturer Receipt Date"),
    LOCAL_RECEIPT_DATE(SystemProperties.NAMESPACE_CORE + "__Local_Receipt_Date_v1__c", "Local Receipt Date"),
    CENTRAL_RECEIPT_DATE(SystemProperties.NAMESPACE_CORE + "__Central_Receipt_Date_v1__c", "Central Receipt Date"),
    INITAL_PARTNER_RECEIPT_DATE(SystemProperties.NAMESPACE_CORE + "__Partner_Receipt_Date_Initial__c", "Initial Partner Receipt Date"),
    LATEST_PARTNER_RECEIPT_DATE(SystemProperties.NAMESPACE_CORE + "__Partner_Receipt_Date_Followup__c", "Latest Partner Receipt Date"),
    INITIAL_FOLLOW_UP_NUMBER(SystemProperties.NAMESPACE_CORE + "__Follow_Up_Number__c", "Initial / Follow Up Number"),
    INITIAL_FOLLOW_UP(SystemProperties.NAMESPACE_CORE + "__Initial_FollowUp__c", "Initial / Follow Up"),
    VERSION_NUMBER(SystemProperties.NAMESPACE_CORE + "__Version_Number__c", "Version Number"),
    INITIAL_FOLLOW_UP_NUMBER_TEXT(SystemProperties.NAMESPACE_CORE + "__Follow_Up_Number_Text__c", "Initial / Follow Up Number text"),
    CHANGE_SUMMARY_EN(SystemProperties.NAMESPACE_CORE + "__Change_Summary_EN__c", "Case Version Change Summary"),
    CASE_ID(SystemProperties.NAMESPACE_CORE + "__CSR__c", "Case");

    public static final String S_OBJECT_NAME = SystemProperties.NAMESPACE_CORE + "__CSR_Version__c";
    private String name;
    private String label;

    CSRVersionFields(String name, String label) {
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
