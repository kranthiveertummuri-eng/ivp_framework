package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefStudyTypeFields implements SObjectFields {

    ID("Id", "Id"),
    STUDY_TYPE_EN(NAMESPACE_CORE + "__Study_Type_EN__c", "Study Type EN");
    public static final String REF_STUDY_TYPE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Study_Type__c";
    private final String name;
    private final String label;

    RefStudyTypeFields(String name, String label) {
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
