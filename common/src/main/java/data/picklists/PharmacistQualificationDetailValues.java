package data.picklists;

public enum PharmacistQualificationDetailValues {

    PHARMACIST("Pharmacist");

    String value;

    PharmacistQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}