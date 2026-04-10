package data.sobjectfields;

public enum RecordTypeFields implements SObjectFields {

    ID("Id", "Id"),

    NAME("Name", "Name"),
    S_OBJECT_TYPE("SobjectType", "SobjectType");
    public static final String RECORD_TYPE_SOBJECT_NAME = "RecordType";
    private final String name;
    private final String label;

    RecordTypeFields(String name, String label) {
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
