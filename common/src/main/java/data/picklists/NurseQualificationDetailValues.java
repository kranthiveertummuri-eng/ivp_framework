package data.picklists;

public enum NurseQualificationDetailValues {


    Home_Health_Aid("Home Health Aid"),
    NURSE("Nurse"),
    NURSE_PRACTITIONER("Nurse Practitioner"),
    NURSING_ASSISTANT("Nursing Assistant"),
    OTHER_OR_UNKNOWN_NURSE("Other or unknown Nurse");

    String value;

    NurseQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}