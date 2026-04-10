package data.picklists;


public enum TimeBetweenDoseSnowflake {

    YEAR("Year"),
    MONTH("Month"),
    WEEK("Week"),
    DAY("Day"),
    HOUR("Hour"),
    MINUTE("Minute"),
    SECOND("Second");


     String value;

    TimeBetweenDoseSnowflake(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
