package data.picklists;


public enum GestationPeriodExposureUnit {

    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    TRIMESTER("Trimester");


     String value;

    GestationPeriodExposureUnit(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
