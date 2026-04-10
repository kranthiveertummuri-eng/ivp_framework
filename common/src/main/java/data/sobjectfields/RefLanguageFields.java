package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefLanguageFields implements SObjectFields {

    ID("Id", "Id"),
    LANGUAGE_NAME_EN(NAMESPACE_CORE + "__Language_Name_EN__c", "Language Name En");
    public static final String REF_LANGUAGE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Language__c";
    private final String name;
    private final String label;

    RefLanguageFields(String name, String label) {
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
