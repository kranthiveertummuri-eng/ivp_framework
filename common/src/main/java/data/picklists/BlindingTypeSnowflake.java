package data.picklists;

import db.queries.picklists.VwRefBlindingTypeQueries;

public enum BlindingTypeSnowflake implements PicklistFromSnowflake {
    OPEN_LABEL("1"),
    SINGLE_BLINDED("2"),
    DOUBLE_BLINDED("3");

    String code;

    BlindingTypeSnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefBlindingTypeQueries.getBlindingTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefBlindingTypeQueries.getBlindingTypeByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
