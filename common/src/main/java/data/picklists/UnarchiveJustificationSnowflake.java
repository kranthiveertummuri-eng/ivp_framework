package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum UnarchiveJustificationSnowflake implements PicklistFromSnowflake {

    FOLLOWUP_INFORMATION_RECEIVED("INTAKE_JUSTIFICATION.UNARCH_1"),
    OTHER("INTAKE_JUSTIFICATION.OTHER");
    final String code;

    UnarchiveJustificationSnowflake(String code) {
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
