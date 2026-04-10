package data.sobjectfields;

import data.SystemProperties;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefAgeUnitFields implements SObjectFields {

    ID("Id", "Id"),
    AGE_UNIT_JP(SystemProperties.NAMESPACE_CORE + "__Age_Unit_JP__c", ""),
    AGE_UNIT_EN(SystemProperties.NAMESPACE_CORE + "__Age_Unit_EN__c", "");
    private String name;
    private String label;

    public static final String REF_AGE_UNIT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Age_Unit__c";

    RefAgeUnitFields(String name, String label) {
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
