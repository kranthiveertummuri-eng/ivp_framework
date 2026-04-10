package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CI;

public enum InboxFields implements SObjectFields {
    ID("Id", "Id"),
    NAME("Name", "Name"),
    OWNER_ID("OwnerId", "Case Owner"),
    STATUS(NAMESPACE_CI + "__Status__c", "Inbox Status"),
    DATE_RECEIVED(NAMESPACE_CI + "__Date_Time_Received__c", "Date Received"),
    CHANNEL(NAMESPACE_CI + "__Channel__c", "Channel"),
    EMAIL_SUBJECT_EN(NAMESPACE_CI + "__Email_Subject_en__c", "Email Subject"),
    AS2_MESSAGE_NUMBER(NAMESPACE_CI + "__AS2_Message_Number__c", "Message Number"),
    AS2_BATCH_NUMBER(NAMESPACE_CI + "__AS2_Batch_Number__c", "Batch Number");

    public static final String INBOX_SOBJECT_NAME = NAMESPACE_CI + "__Inbox__c";
    private String name;
    private String label;

    InboxFields(String name, String label) {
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
