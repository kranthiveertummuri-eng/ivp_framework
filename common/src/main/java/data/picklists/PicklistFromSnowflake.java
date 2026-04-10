package data.picklists;

public interface PicklistFromSnowflake {
    String getCode();
    default String getValueKey() {
        return getCode();
    }
    String getLabelLocalized();
    String getRecordId();
}
