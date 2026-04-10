package data.picklists;

import db.queries.picklists.VwRefPartyQueries;

public enum PartySnowflake implements PicklistFromSnowflake {
    PTY_322("PTY-322"),
    PTY_212("PTY-212"),
    PTY_003("PTY-003");
    String code;

    PartySnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefPartyQueries.getPartyByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefPartyQueries.getPartyByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
