package data.picklists;

public enum LawyerQualificationDetailValues {


    ATTORNEY("Attorney");

    String value;

    LawyerQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}