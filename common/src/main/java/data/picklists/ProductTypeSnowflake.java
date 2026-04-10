package data.picklists;

import db.queries.picklists.VwPckCpDrugTypeQueries;

public enum ProductTypeSnowflake implements PicklistFromSnowflake {
    COMPANY_SUSPECT("S"),
    NON_COMPANY_SUSPECT("NCS"),
    TREATMENT("T"),
    CONCOMITANT("C");
    String code;

    ProductTypeSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getLabelLocalized() {
        return VwPckCpDrugTypeQueries.getProductTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwPckCpDrugTypeQueries.getProductTypeByCode(code).getRecordId();
    }
}
