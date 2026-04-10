package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum EventHospitalizationsFields implements SObjectFields {
    HOSPITALIZATION_START_DATE(NAMESPACE_CORE + "__Start_Date_Actual__c-text-3", "Hospitalization Start Date"),
    HOSPITALIZATION_END_DATE(NAMESPACE_CORE + "__End_Date_Actual__c-text-4", "Hospitalization End Date");
    public static final String EVENT_HOSPITALIZATION_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Reaction_Hospitalization__c";
    private final String name;
    private final String label;

    EventHospitalizationsFields(String name, String label) {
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


