package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum InvestigatorTypeSnowflake implements PicklistFromSnowflake {
    IMPORTER("INVESTIGATOR_TYPE.Importer"),
    DEVICE_MANUFACTURER("INVESTIGATOR_TYPE.Manufacturer"),
    USER_FACILITY("INVESTIGATOR_TYPE.User Facility");
    String code;

    InvestigatorTypeSnowflake(String code) {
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