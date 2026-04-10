package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CI;

public enum SourceDocumentFields implements SObjectFields {
    ID("Id", "Id"),
    CREATED_DATE("CreatedDate", "Created Date"),
    FILE_NAME(NAMESPACE_CI + "__File_Name__c", null),
    INBOX_ID(NAMESPACE_CI + "__Inbox__c", null),
    INTAKE_ID(NAMESPACE_CI + "__Intake__c", "Intake");

    public static final String SOURCE_DOCUMENT_SOBJECT_NAME = NAMESPACE_CI + "__Source_Document__c";
    private String name;
    private String label;

    SourceDocumentFields(String name, String label) {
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
