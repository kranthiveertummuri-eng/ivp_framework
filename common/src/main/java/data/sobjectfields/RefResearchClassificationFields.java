package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefResearchClassificationFields implements SObjectFields {
    ID("Id", "Id"),
    RESEARCH_CLASS_EN(NAMESPACE_CORE + "__Research_Class_EN__c", "Research Class");
    public static final String REF_RESEARCH_CLASSIFICATION_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Research_Classification__c";
    private final String name;
    private final String label;

    RefResearchClassificationFields(String name, String label) {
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
