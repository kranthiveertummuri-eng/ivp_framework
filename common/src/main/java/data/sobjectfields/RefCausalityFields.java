package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefCausalityFields implements SObjectFields {

    ID("Id", "Id"),

    CAUSALITY_EN(NAMESPACE_CORE + "__Causality_EN__c", "Causality");
    public static final String REF_CAUSALITY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Causality__c";
    private final String name;
    private final String label;

    RefCausalityFields(String name, String label) {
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
