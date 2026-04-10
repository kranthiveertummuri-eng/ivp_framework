package data.picklists;

import db.queries.picklists.VwRefReferenceTypeQueries;

public enum ReferenceTypeSnowflake implements PicklistFromSnowflake {
    ADDITIONAL_STUDY_ID("19"),
    GP_MEDICAL_NUMBER("6");
    String code;

    ReferenceTypeSnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefReferenceTypeQueries.getReferenceIdByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefReferenceTypeQueries.getReferenceIdByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
