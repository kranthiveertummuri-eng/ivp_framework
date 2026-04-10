package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum ProductCategorySnowflake implements PicklistFromSnowflake {



    COMBINATION("PRODUCT_CATEGORY.COMBINATION"),
    STANDALONE("PRODUCT_CATEGORY.STANDALONE");
    final String code;

    ProductCategorySnowflake(String code) {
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
