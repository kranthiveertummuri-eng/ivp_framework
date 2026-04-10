package data.sobjectfields;

import data.SystemProperties;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefLabTestUnitFields implements SObjectFields {

    ID("Id", "Id"),
    LAB_TEST_UNIT_EN(SystemProperties.NAMESPACE_CORE + "__Lab_Test_Unit_EN__c", "");
    private String name;
    private String label;

    public static final String REF_LAB_TEST_UNIT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Lab_Test_Unit__c";

    RefLabTestUnitFields(String name, String label) {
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
