package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum MedicallyConfirmedSnowflake implements PicklistFromSnowflake {
    NOT_APPLICABLE("YES_NO_NA.NA"),
    UNKNOWN("YES_NO_UNK.U"),
    NO("YES_NO.N"),
    YES("YES_NO.Y");
    String code;

    MedicallyConfirmedSnowflake(String code) {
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