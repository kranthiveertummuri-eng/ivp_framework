package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum HoldJustificationSnowflake implements PicklistFromSnowflake {

    MISSING_MANDATORY_FIELDS("INTAKE_JUSTIFICATION.HOLD_MAND_FIELDS_MISSING"),
    FOLLOWUP_AWAITED("INTAKE_JUSTIFICATION.HOLD_FUP_AWAITED"),
    OTHER("INTAKE_JUSTIFICATION.OTHER");
    final String code;

    HoldJustificationSnowflake(String code) {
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
