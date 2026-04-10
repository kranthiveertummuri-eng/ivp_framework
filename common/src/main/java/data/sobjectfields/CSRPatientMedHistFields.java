package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRPatientMedHistFields implements SObjectFields {

    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", "Case Number"),
    CODING_METHOD(NAMESPACE_CORE + "__Coding_Method__c", "Coding Method"),
    CODING_STATUS(NAMESPACE_CORE + "__Coding_Status__c", "Coding Status"),
    CONDITION_TYPE_ID(NAMESPACE_CORE + "__Condition_Type__c", "Condition Type"),
    CONTINUING(NAMESPACE_CORE + "__Continuing__c", "Continuing"),
    ITEM_REPORTED_EN(NAMESPACE_CORE + "__Item_Reported_EN__c", "Condition As Reported"),
    MEDDRA_REF_ID(NAMESPACE_CORE + "__MedDRA_Ref_Id__c", "MedDRA Ref Id"),
    PATIENT_ID(NAMESPACE_CORE + "__Patient__c", "Patient"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date"),

    RECORD_TYPE_ID( "RecordTypeId", "RecordTypeId");
    private String name;
    private String label;

    public static final String CSR_PATIENT_MED_HISTORY_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Patient_Med_Hist__c";

    CSRPatientMedHistFields(String name, String label) {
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
