package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRReactionTreatmentFields implements SObjectFields {
    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", "Case Number"),
    PRODUCT_ID(NAMESPACE_CORE + "__Product__c", "Product"),
    REACTION_ID(NAMESPACE_CORE + "__Reaction__c", "Event"),
    RECORD_IDENTIFIER(NAMESPACE_CORE + "__Record_Identifier__c", "Record Identifier"),


    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date"),
    ;

    public static final String CSR_REACTION_TREATMENT_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Reaction_Treatment__c";
    private final String name;
    private final String label;

    CSRReactionTreatmentFields(String name, String label) {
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

