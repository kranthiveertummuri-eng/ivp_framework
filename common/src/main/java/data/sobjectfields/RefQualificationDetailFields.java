package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefQualificationDetailFields implements SObjectFields {

    ID("Id", "Id"),
    QUALIFICATION_NAME_JA(NAMESPACE_CORE + "__Qualification_Name_JA__c", "Qualification Name");

    public static final String QUALIFICATION_DETAIL_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Qualification_Detail__c";
    private final String name;
    private final String label;

    RefQualificationDetailFields(String name, String label) {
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

