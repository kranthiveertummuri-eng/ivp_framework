package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum PatientPriorVaccineFields implements SObjectFields {
    ID("Id", "Id"),
    AE_AS_REPORTED_JA(NAMESPACE_CORE + "__Reaction_Reported_JA__c", "AE as Reported");
    private final String name;
    private final String label;

    PatientPriorVaccineFields(String name, String label) {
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

