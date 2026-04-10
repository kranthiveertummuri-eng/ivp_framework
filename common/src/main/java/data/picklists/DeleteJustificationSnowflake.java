package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum DeleteJustificationSnowflake implements PicklistFromSnowflake {
    OTHER("DELETE_ATTACH_JUSTIFICATION.2"),
    NOT_REQUIRED("DELETE_ATTACH_JUSTIFICATION.1"),
    ADDED_ACCIDENTALLY("DELETE_ATTACH_JUSTIFICATION.3");
    String code;

    DeleteJustificationSnowflake(String code) {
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