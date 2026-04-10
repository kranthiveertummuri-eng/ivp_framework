package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;


public enum DoseSequenceSnowflake implements PicklistFromSnowflake {

    PRIMARY("DOSE_SEQUENCE.Primary"),
    BOOSTER("DOSE_SEQUENCE.Booster");

    final String code;

    DoseSequenceSnowflake(String code) {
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
