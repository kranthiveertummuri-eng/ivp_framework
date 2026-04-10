package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum StudyArmFields implements SObjectFields {
    ID("Id", "Id"),
    OWNER_ID("OwnerId", "Case Owner"),
    STUDY_ARM_NAME_EN(NAMESPACE_CORE + "__Arm_Name_EN__c", "Study Arm Name"),
    STUDY_ARM_STAGE(NAMESPACE_CORE + "__Arm_Stage__c", "Study Arm Stage"),
    STUDY_ARM_PHASE(NAMESPACE_CORE + "__Arm_Phase__c", "Study Arm Phase"),
    BLINDING_TYPE(NAMESPACE_CORE + "__Arm_Blinding_Type__c", "Blinding Type"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date"),
    ACTIVE(NAMESPACE_CORE + "__Active__c", "Active"),
    CODED(NAMESPACE_CORE + "__Coded_v1__c", "Coded"),
    UNBLINDING_DATE(NAMESPACE_CORE + "__Blind_Broken_Date__c-text-5", "Unblinding Date");

    private String name;
    private String label;

    StudyArmFields(String name, String label) {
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

