package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProductIndicatorSnowflake implements PicklistFromSnowflake {

    DRUG("PRODUCT_INDICATOR.DRUG"),
    DEVICE("PRODUCT_INDICATOR.DEVICE"),
    VACCINE("PRODUCT_INDICATOR.VACCINE");

    private final String code;

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return null;
    }
}
