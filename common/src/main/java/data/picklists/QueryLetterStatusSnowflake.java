package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum QueryLetterStatusSnowflake implements PicklistFromSnowflake {

    SENT("LETTER_STATUS.Sent"),
    DRAFT("LETTER_STATUS.Draft");
    String code;

    QueryLetterStatusSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return null;
    }

    @Override
    public String getCode() {
        return code;
    }

}
