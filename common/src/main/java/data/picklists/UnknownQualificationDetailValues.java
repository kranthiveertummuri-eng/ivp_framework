package data.picklists;

public enum UnknownQualificationDetailValues {


    UNKNOWN("Unknown");

    String value;

    UnknownQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}