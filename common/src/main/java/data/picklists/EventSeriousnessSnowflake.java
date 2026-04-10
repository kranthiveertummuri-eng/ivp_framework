package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum EventSeriousnessSnowflake implements PicklistFromSnowflake {

    NON_SERIOUS("SERIOUSNESS.NS"),
    LIFE_THREATENING("SERIOUSNESS.LT"),
    RESULTS_IN_DEATH("SERIOUSNESS.F"),
    MEDICALLY_SIGNIFICANT("SERIOUSNESS.MS");
    final String code;

    EventSeriousnessSnowflake(String code) {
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
