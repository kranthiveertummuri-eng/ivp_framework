package data.picklists;

import db.queries.picklists.VwRefVersionTypeQueries;

public enum VersionTypeSnowflake implements PicklistFromSnowflake {
    DOWNGRADE("DOW"),
    AMENDMENT("AMD"),
    CORRECTION("COR"),
    NULLIFICATION("NUL");

    String code;

    VersionTypeSnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefVersionTypeQueries.getBlindingTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefVersionTypeQueries.getBlindingTypeByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
