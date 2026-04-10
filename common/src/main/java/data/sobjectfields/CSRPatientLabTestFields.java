package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRPatientLabTestFields implements SObjectFields {

    ASSESSMENT_ID(NAMESPACE_CORE + "__Assessment__c", "Evaluation"),
    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", "Case Number"),
    CODING_METHOD(NAMESPACE_CORE + "__Coding_Method__c", "Coding Method"),
    CODING_STATUS(NAMESPACE_CORE + "__Coding_Status__c", "Coding Status"),
    MEDDRA_REF_ID(NAMESPACE_CORE + "__MedDRA_Ref_Id__c", "MedDRA Ref Id"),
    NORMAL_HIGH(NAMESPACE_CORE + "__Normal_High__c", "Normal Range (High)"),
    NORMAL_LOW(NAMESPACE_CORE + "__Normal_Low__c", "Normal Range (Low)"),
    NOTES_EN(NAMESPACE_CORE + "__Notes_EN__c", "Result Notes"),
    PATIENT_ID(NAMESPACE_CORE + "__Patient__c", "Patient"),
    RESULT_UNIT_ID(NAMESPACE_CORE + "__Result_Unit__c", "Result Unit"),
    RESULT(NAMESPACE_CORE + "__Result__c", "Result"),
    TEST_CODED(NAMESPACE_CORE + "__Test_Coded__c", "Test Coded"),
    TEST_DATE(NAMESPACE_CORE + "__Test_Date__c", "Lab Test Date"),
    TEST_NAME_EN(NAMESPACE_CORE + "__Test_Name_EN__c", "Lab Test Reported"),
    RECORD_TYPE_ID( "RecordTypeId", "RecordTypeId");
    private String name;
    private String label;

    public static final String CSR_PATIENT_LAB_TEST_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Patient_Lab_Test__c";

    CSRPatientLabTestFields(String name, String label) {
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
