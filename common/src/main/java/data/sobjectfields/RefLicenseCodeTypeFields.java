package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefLicenseCodeTypeFields implements SObjectFields {

    ID("Id", "Id"),
    LICENSE_CODE_TYPE_EN(NAMESPACE_CORE + "__License_Code_Type_EN__c", "License Code Type");
    public static final String REF_LICENSE_CODE_TYPE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_License_Code_Type__c";
    private final String name;
    private final String label;

    RefLicenseCodeTypeFields(String name, String label) {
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
