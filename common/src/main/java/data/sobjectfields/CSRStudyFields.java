package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRStudyFields implements SObjectFields {

    CODING_METHOD(NAMESPACE_CORE + "__Coding_Method__c", "Coding Method"),
    CODING_STATUS(NAMESPACE_CORE + "__Coding_Status__c", "Coding Status"),
    CSR(NAMESPACE_CORE + "__CSR__c", "Case"),
    ENCODING(NAMESPACE_CORE + "__Encoding__c", "Encoding"),
    IS_CODED(NAMESPACE_CORE + "__Is_Coded__c", "Is Coded"),
    PHASE(NAMESPACE_CORE + "__Phase__c", "Phase"),
    PROJECT_ID(NAMESPACE_CORE + "__Project_Id__c", "Project Id"),
    RECORD_IDENTIFIER(NAMESPACE_CORE + "__Record_Identifier__c", "Identifier"),
    STUDY_NAME_EN(NAMESPACE_CORE + "__Study_Name_EN__c", "Study Name"),
    STUDY_NUMBER(NAMESPACE_CORE + "__Study_Number__c", "Study Number"),
    STUDY_TITLE_EN(NAMESPACE_CORE + "__Study_Title_EN__c", "Study Title"),
    STUDY_TYPE_ID(NAMESPACE_CORE + "__Study_Type__c", "Study Type"),
    STUDY(NAMESPACE_CORE + "__Study__c", "Study"),
    RECORD_TYPE_ID("RecordTypeId", "Record Type Id"),




    ID("Id", "Id");

    public static final String CSR_STUDY_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Study__c";
    private final String name;
    private final String label;

    CSRStudyFields(String name, String label) {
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

