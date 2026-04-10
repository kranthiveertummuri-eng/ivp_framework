package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum CaseValiditySnowflake implements PicklistFromSnowflake {

    VALID_CASE("CASE_VALIDITY.1"),
    INVALID_CASE("CASE_VALIDITY.2"),
    PASS_THROUGH_CASE("CASE_VALIDITY.3"),
    NON_CASE("CASE_VALIDITY.4");
    String code;

    CaseValiditySnowflake(String code) {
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