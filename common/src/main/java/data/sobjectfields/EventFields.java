
package data.sobjectfields;

public enum EventFields implements SObjectFields {

    ID("Id", "Id");

    public static final String EVENT_OBJECT_NAME = "CSR_Reaction";
    private String name;
    private String label;

    EventFields(String name, String label) {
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