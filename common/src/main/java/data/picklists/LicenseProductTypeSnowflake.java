package data.picklists;

import db.queries.picklists.VwRefCountryQueries;
import db.queries.picklists.VwRefPicklistValueQueries;

public enum LicenseProductTypeSnowflake implements PicklistFromSnowflake {
    COMBINATION("LICENSE_PRODUCT_TYPE.COMBINATION"),
    COSMETIC("LICENSE_PRODUCT_TYPE.COSMETIC"),
    DEVICE("LICENSE_PRODUCT_TYPE.DEVICE"),
    DRUG("LICENSE_PRODUCT_TYPE.DRUG"),
    QUASI_DRUG("LICENSE_PRODUCT_TYPE.QUASI_DRUG"),
    VACCINE("LICENSE_PRODUCT_TYPE.VACCINE");
    String code;

    LicenseProductTypeSnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefCountryQueries.getCountryByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
