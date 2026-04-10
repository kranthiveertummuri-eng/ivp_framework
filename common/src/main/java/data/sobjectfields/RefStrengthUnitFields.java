package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefStrengthUnitFields implements SObjectFields {

    ID("Id", "Id"),
    UNIT_EN(NAMESPACE_CORE + "__Unit_EN__c", "Unit");
    public static final String REF_STRENGTH_UNIT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Strength_Unit__c";
    private final String name;
    private final String label;

    RefStrengthUnitFields(String name, String label) {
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
