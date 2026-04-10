package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefLicenseTypeFields implements SObjectFields {

    ID("Id", "Id"),
    LICENSE_TYPE_EN(NAMESPACE_CORE + "__License_Type_EN__c", "License Type");
    public static final String REF_LICENSE_TYPE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_License_Type__c";
    private final String name;
    private final String label;

    RefLicenseTypeFields(String name, String label) {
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
