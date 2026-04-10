package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefFormulationFields implements SObjectFields {

    ID("Id", "Id"),
    FORMULATION_EN(NAMESPACE_CORE + "__Formulation_EN__c", "Formulation");
    public static final String REF_FORMULATION_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Formulation__c";
    private final String name;
    private final String label;

    RefFormulationFields(String name, String label) {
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
