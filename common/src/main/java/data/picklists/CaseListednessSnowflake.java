package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum CaseListednessSnowflake implements PicklistFromSnowflake {

    UNASSESSED("LISTEDNESS.0"),
    LISTED("LISTEDNESS.1"),
    UNLISTED("LISTEDNESS.2"),
    NOT_APPLICABLE("LISTEDNESS.4");
    String code;

    CaseListednessSnowflake(String code) {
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