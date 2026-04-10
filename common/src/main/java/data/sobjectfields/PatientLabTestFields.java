package data.sobjectfields;

public enum PatientLabTestFields implements SObjectFields {

    ID("Id", "Id"),
    LAB_TEST_REPORTED("Lab Test Reported", "Lab Test Reported");
    private final String name;
    private final String label;

    PatientLabTestFields(String name, String label) {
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

