package data.sobjectfields;

import data.sobjectfields.SObjectFields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefBusinessUnitFields implements SObjectFields {
    ID("Id", "Id"),
    CODE_V1(NAMESPACE_CORE + "__Code_v1__c", "Code"),
    NAME_EN(NAMESPACE_CORE+"__Name_EN__c","Name");
    public static final String REF_BUSINESS_UNIT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Business_Unit__c";
    private final String name;
    private final String label;

    RefBusinessUnitFields(String name, String label) {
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
