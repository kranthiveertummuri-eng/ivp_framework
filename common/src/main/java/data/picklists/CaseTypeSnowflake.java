package data.picklists;

import db.queries.picklists.VwRefCaseTypeQueries;

public enum CaseTypeSnowflake implements PicklistFromSnowflake {
    SOLICITED("SOL"),
    UNSOLICITED("UNSOL");
    String code;

    CaseTypeSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefCaseTypeQueries.getCaseTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefCaseTypeQueries.getCaseTypeByCode(code).getRecordId();
    }
}
