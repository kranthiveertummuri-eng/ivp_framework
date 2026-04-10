package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;
import lombok.Getter;

public enum MDNStatusSnowflake implements PicklistFromSnowflake {

    MDN_RECEIVED("MDN_STATUS.MDN_RECEIVED", "TRANSMITTED"),
    MDN_ERROR("MDN_STATUS.MDN_ERROR", "TRANSMISSION_ERROR"),
    PENDING_MDN("MDN_STATUS.PENDING_MDN", null);
    final String code;
    @Getter
    final String computeValue;

    MDNStatusSnowflake(String code, String computeValue) {
        this.code = code;
        this.computeValue = computeValue;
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
