package data.picklists;

import db.queries.picklists.VwRefActionTakenQueries;

public enum ActionTakenSnowflake implements PicklistFromSnowflake {

    NOT_CHANGED("1"),
    REDUCED("2"),
    INCREASED("3"),
    WITHDRAWN("4"),
    UNKNOWN("5"),
    NOT_APPLICABLE("6"),
    NON_DRUG_THERAPY("7"),
    CONCOMITANT_DRUG_CHANGE("8"),
    TEMPORARILY_WITHHELD("9"),
    DEVIATION("10");
    final String code;

    ActionTakenSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefActionTakenQueries.getActionTakenByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefActionTakenQueries.getActionTakenByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }
}
