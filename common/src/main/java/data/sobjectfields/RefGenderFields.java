package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefGenderFields implements SObjectFields {

    ID("Id", "Id"),

    GENDER_EN(NAMESPACE_CORE + "__Gender_EN__c", ""),
    GENDER_JA(NAMESPACE_CORE + "__Gender_JA__c", "");
    public static final String REF_GENDER_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Gender__c";
    private final String name;
    private final String label;

    RefGenderFields(String name, String label) {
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
