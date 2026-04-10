package data.sobjectfields;

import utils.TestContext;

import static data.SystemProperties.NAMESPACE_CI;
import static data.SystemProperties.NAMESPACE_CORE;

public enum CaseFields implements SObjectFields {
    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    CASE_OWNER_ID("OwnerId", "Case Owner"),
    CSR_NUMBER(NAMESPACE_CORE + "__CSR_Number__c", "Case Number"),
    CASE_NUMBER("CaseNumber", "Case Number"),
    INTAKE_ID(NAMESPACE_CI + "__Intake__c", "Intake"),
    INTAKE_NAME(NAMESPACE_CI + "__Intake_Name__c", null),
    STATUS("Status", "Status"),
    MANUFACTURER_RECEIPT_DATE(NAMESPACE_CORE + "__Manufacturer_Receipt_Date_v1__c", "Manufacturer Receipt Date"),
    MRD_JUSTIFICATION_OTHER_LOCALIZED(NAMESPACE_CORE + "__Mrd_Justification_Other_LOCALIZED__c", "Manufacturer Receipt Date"),
    CASE_TYPE("Type", "Case Type"),
    CASE_CATEGORY(NAMESPACE_CORE + "__Category__c", "Case Category"),
    CASE_LISTEDNESS(NAMESPACE_CORE + "__Case_Listedness__c", "Case Listedness"),
    CASE_VALIDITY(NAMESPACE_CORE + "__Case_Validity__c", "Case Validity"),
    COUNTRY_OF_INCIDENCE_ID(NAMESPACE_CORE + "__Country_Of_Incidence__c", "Country Of Incidence"),
    PERIODIC_REPORTING_CASE_TYPE(NAMESPACE_CORE + "__AR_Case_Type__c", "Periodic Reporting Case Type"),
    RECORD_TYPE_VALUE(NAMESPACE_CORE + "__Record_Type_Value__c", "Record Type Value"),
    BUSINESS_UNIT(NAMESPACE_CORE+"__Business_Unit__c","Business Unit"),
    BUSINESS_UNIT_CODE(NAMESPACE_CORE + "__Business_Unit_Code__c", null),
    VERSION_NUMBER(NAMESPACE_CORE+"__Version_Number__c",null),
    INTERVENTION_REQUIRED(NAMESPACE_CORE + "__Intervention_Required__c",null),
    OVERRIDE_CASE_SERIOUSNESS(NAMESPACE_CORE + "__Override_Case_Seriousness__c",null),
    FIRST_DUE_DATE(NAMESPACE_CORE + "__First_Due_Date_v1__c", "First Due Date");

    public static final String CASE_SOBJECT_NAME = "Case";
    private String name;
    private String label;

    CaseFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name.replace("_LOCALIZED", TestContext.getLocalizationPrefix().toUpperCase());
    }

    @Override
    public String getLabel() {
        return label;
    }

}
