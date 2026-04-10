package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum TransmissionACKSnowflake implements PicklistFromSnowflake {

    PARSING_ERROR("TRANSMISSION_ACK.03"),
    ALL_ICSR_LOADED("TRANSMISSION_ACK.01"),
    PARTIAL_ACCEPTANCE("TRANSMISSION_ACK.02");
    final String code;

    TransmissionACKSnowflake(String code) {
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
