package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefStudyFields implements SObjectFields {

    ID("Id", "Id"),
    PROTOCOL_NUM(NAMESPACE_CORE + "__Protocol_Num__c", "Protocol Number");
    public static final String REF_STUDY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Study__c";
    private final String name;
    private final String label;

    RefStudyFields(String name, String label) {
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
