package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRPatientCauseOfDeathFields implements SObjectFields {

    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", "Case Number"),
    CAUSE_TEXT_EN(NAMESPACE_CORE + "__Cause_Text_EN__c", "Cause Text"),
    CODING_METHOD(NAMESPACE_CORE + "__Coding_Method__c", "Coding Method"),
    CODING_STATUS(NAMESPACE_CORE + "__Coding_Status__c", "Coding Status"),
    EVALUATION_TYPE(NAMESPACE_CORE + "__Evaluation_Type__c", "Evaluation Type"),
    ID("Id", "Id"),
    MEDDRA_REF_ID(NAMESPACE_CORE + "__Meddra_Ref_Id__c", "MedDRA Ref Id"),
    PATIENT_ID(NAMESPACE_CORE + "__Patient__c", "Patient"),
    RECORD_TYPE_ID( "RecordTypeId", "RecordTypeId");
    private String name;
    private String label;

    public static final String CSR_PATIENT_CAUSE_OF_DEATH_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Patient_Death_Cause__c";

    CSRPatientCauseOfDeathFields(String name, String label) {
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
