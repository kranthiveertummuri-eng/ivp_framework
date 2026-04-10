package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRProdIndicationFields implements SObjectFields {
    INDICATION_AS_REPORTED_EN(NAMESPACE_CORE + "__Indication_Reported_EN__c", "Indication As Reported"),
    ;

    public static final String CSR_PROD_INDICATION_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Prod_Indication__c";
    private final String name;
    private final String label;

    CSRProdIndicationFields(String name, String label) {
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

