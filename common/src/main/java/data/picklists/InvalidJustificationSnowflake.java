package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum InvalidJustificationSnowflake implements PicklistFromSnowflake {
    NO_DEVICE_VAR_LICENSED("INVALID_JUSTIFICATION.12"),
    NO_LIT_META_ANALYSIS("INVALID_JUSTIFICATION.9"),
    COMPOUNDED_NON_VALID("INVALID_JUSTIFICATION.13"),
    OTHER("INVALID_JUSTIFICATION.5"),
    NO_COMPANY_PRODUCT_SIGNAL("INVALID_JUSTIFICATION.11"),
    NO_AE_W_SPECIAL_SITUATION("INVALID_JUSTIFICATION.10"),
    NO_PATIENT("INVALID_JUSTIFICATION.7"),
    NOT_VALID_AE_INFORMATION("INVALID_JUSTIFICATION.14"),
    REPORTER_INFORMATION_MISSING("INVALID_JUSTIFICATION.2"),
    SUSPECT_PRODUCT_INFORMATION_MISSING("INVALID_JUSTIFICATION.4"),
    EVENT_INFORMATION_MISSING("INVALID_JUSTIFICATION.3"),
    NO_AUTHOR_LIT_ONLY("INVALID_JUSTIFICATION.8"),
    PATIENT_INFORMATION_MISSING("INVALID_JUSTIFICATION.1"),
    NO_REPORTER("INVALID_JUSTIFICATION.6");
    String code;

    InvalidJustificationSnowflake(String code) {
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