package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRReferenceFields implements SObjectFields {

    CASE_NUMBER(NAMESPACE_CORE + "__CSR__r."+NAMESPACE_CORE+"__CSR_Number__c", "Case Number"),
    CALCULATED_TYPE(NAMESPACE_CORE+"__Calculated_Type__c", "Type"),
    REFERENCE_ID(NAMESPACE_CORE+"__Reference_Id__c","Reference Id");
    private String name;
    private String label;

    public static final String CSR_REFERENCE_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Reference__c";

    CSRReferenceFields(String name, String label) {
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
