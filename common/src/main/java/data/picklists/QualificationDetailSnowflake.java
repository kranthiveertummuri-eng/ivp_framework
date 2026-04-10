package data.picklists;

import db.queries.picklists.VwRefQualificationDetailQueries;

public enum QualificationDetailSnowflake implements PicklistFromSnowflake{

    UNKNOWN("49");

    String code;

    QualificationDetailSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefQualificationDetailQueries.getQualificationDetailByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefQualificationDetailQueries.getQualificationDetailByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
