package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRLocalFields implements SObjectFields {
    ID("Id", "Id");

    public static final String CSR_LOCAL_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Local__c";
    private final String name;
    private final String label;

    CSRLocalFields(String name, String label) {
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

