package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum RaceSnowflake implements PicklistFromSnowflake {
    NATIVE_HAWAIIAN_OR_OTHER_PACIFIC_ISLANDER("RACE.7"),
    AFRICAN_AMERICAN("RACE.5"),
    CAUCASIAN("RACE.1"),
    OTHER("RACE.4"),
    WHITE("RACE.8"),
    UNKNOWN("RACE.9"),
    ABORIGINAL("RACE.10"),
    BLACK("RACE.2"),
    TORRES_STRAIT_ISLANDER("RACE.11"),
    ASIAN("RACE.3"),
    AMERICAN_INDIAN_OR_ALASKA_NATIVE("RACE.6");
    final String code;

    RaceSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefPicklistValueQueries.getValueByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
