package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefEventOutcomeFields implements SObjectFields {

    ID("Id", "Id"),

    EVENT_OUTCOME_EN(NAMESPACE_CORE + "__Event_Outcome_EN__c", "Outcome"),;
    public static final String REF_EVENT_OUTCOME_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Event_Outcome__c";
    private final String name;
    private final String label;

    RefEventOutcomeFields(String name, String label) {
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
