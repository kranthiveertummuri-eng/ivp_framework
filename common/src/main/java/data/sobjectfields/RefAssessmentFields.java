package data.sobjectfields;

import data.SystemProperties;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefAssessmentFields implements SObjectFields {

    ID("Id", "Id"),
    ASSESSMENT_NAME_EN(SystemProperties.NAMESPACE_CORE + "__Assessment_Name_EN__c", "");
    private String name;
    private String label;

    public static final String REF_ASSESSMENT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Assessment__c";

    RefAssessmentFields(String name, String label) {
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
