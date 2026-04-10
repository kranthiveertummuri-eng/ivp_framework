package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRReactionFields implements SObjectFields {
    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    CSR(NAMESPACE_CORE + "__CSR__c", "Case"),
    CODING_METHOD(NAMESPACE_CORE + "__Coding_Method__c", "Coding Method"),
    CODING_STATUS(NAMESPACE_CORE + "__Coding_Status__c", "Coding Status"),
    COUNTRY(NAMESPACE_CORE + "__Country__c", "Country"),
    DEATH(NAMESPACE_CORE + "__Death__c", "Death"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date"),
    HOSPITALIZATION(NAMESPACE_CORE + "__Hospitalization__c", "Hospitalization"),
    LIFE_THREATENING(NAMESPACE_CORE + "__Life_Threatening__c", "Life Threatening"),
    MEDICALLY_SIGNIFICANT(NAMESPACE_CORE + "__Medically_Significant__c", "Medically Significant"),
    RECORD_IDENTIFIER(NAMESPACE_CORE + "__Record_Identifier__c", "Record Identifier"),
    OUTCOME_ID(NAMESPACE_CORE + "__Outcome_v1__c", "Outcome"),
    MEDDRA_REF_ID(NAMESPACE_CORE + "__Meddra_Ref_Id__c", "MedDRA Ref Id"),
    REPORTED_TERM_TRANSLATED_EN(NAMESPACE_CORE + "__Reported_Term_Translated_EN__c", "Event As Reported"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    ;

    public static final String CSR_REACTION_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Reaction__c";
    private final String name;
    private final String label;

    CSRReactionFields(String name, String label) {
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

