package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefStudyPhaseFields implements SObjectFields {

    ID("Id", "Id"),
    STUDY_PHASE_EN(NAMESPACE_CORE + "__Study_Phase_EN__c", "Study Type EN");
    public static final String REF_STUDY_PHASE_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Study_Phase__c";
    private final String name;
    private final String label;

    RefStudyPhaseFields(String name, String label) {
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
