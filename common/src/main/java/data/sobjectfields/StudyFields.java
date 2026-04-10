package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CI;
import static data.SystemProperties.NAMESPACE_CORE;

public enum StudyFields implements SObjectFields {
    ID("Id", "Id"),
    OWNER_ID("OwnerId", "Case Owner"),
    PROTOCOL_ID(NAMESPACE_CORE + "__Study_Number__c", "Protocol ID"),
    NOTIFICATION_NUMBER(NAMESPACE_CORE + "__Notification_Number__c", "Notification Number"),
    TARGET_DISEASE_JA(NAMESPACE_CORE + "__Target_Disease_JA__c", "Target Disease"),
    DEVELOPMENT_PHASE(NAMESPACE_CORE + "__Phase__c", "Development Phase"),
    ARE_ANY_SUBJECTS_GIVEN_THIS_INVESTIGATIONAL_DRUG(NAMESPACE_CORE + "__Any_Subject_Given_Inv_Drug__c", "Are any subjects given this investigational drug?");

    public static final String INBOX_SOBJECT_NAME = NAMESPACE_CI + "__Inbox__c";
    private String name;
    private String label;

    StudyFields(String name, String label) {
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
