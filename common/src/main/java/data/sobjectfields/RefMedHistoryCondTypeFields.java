package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefMedHistoryCondTypeFields implements SObjectFields {

    ID("Id", "Id"),
    CONDITION_TYPE_EN(NAMESPACE_CORE + "__Condition_Type_EN__c", "Condition Type");
    public static final String REF_MED_HISTORY_COND_TYPE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Med_Hist_Cond_Type__c";
    private final String name;
    private final String label;

    RefMedHistoryCondTypeFields(String name, String label) {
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
