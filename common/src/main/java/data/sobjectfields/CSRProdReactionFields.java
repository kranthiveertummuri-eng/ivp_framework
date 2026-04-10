package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRProdReactionFields implements SObjectFields {
    COMPANY_CAUSALITY(NAMESPACE_CORE + "__Company_Causality_v1__c", "Company Causality"),
    CSR(NAMESPACE_CORE + "__CSR__c", "Case Id"),
    EVENT_PT(NAMESPACE_CORE + "__Event_PT__c", "Event PT"),
    ID("Id", "Id"),
    REPORTER_CAUSALITY(NAMESPACE_CORE + "__Reporter_Causality_v1__c", "Reporter Causality"),
    PRODUCT_NAME(NAMESPACE_CORE + "__Product_Name__c", "Product Name"),
    COMPANY_CAUSALITY_SOURCE(NAMESPACE_CORE + "__Company_Causality_Source_v1__c", "Company Causality Source"),
    REPORTER_CAUSALITY_SOURCE(NAMESPACE_CORE + "__Reporter_Causality_Source_v1__c", "Reporter Causality Source"),

    ;

    public static final String CSR_PROD_REACTION_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Prod_Reaction__c";
    private final String name;
    private final String label;

    CSRProdReactionFields(String name, String label) {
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

