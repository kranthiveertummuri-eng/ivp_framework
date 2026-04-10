package data.sobjectfields;

import data.SystemProperties;

public enum QueryLetterFields implements SObjectFields {

    ID("Id", "Id"),
    NAME("Name", "Name"),
    PARENT_ID(SystemProperties.NAMESPACE_CORE + "__Parent_Id__c", "Parent ID"),
    SENDER(SystemProperties.NAMESPACE_CORE + "__Sender__c", "Sender"),
    DATE_SENT(SystemProperties.NAMESPACE_CORE + "__Date_Sent__c", "Timestamp"),
    STATUS(SystemProperties.NAMESPACE_CORE + "__Status__c", "Status");

    public static final String QUERY_LETTER_OBJECT_NAME = SystemProperties.NAMESPACE_CORE + "__Query_Letter__c";
    private String name;
    private String label;

    QueryLetterFields(String name, String label) {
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