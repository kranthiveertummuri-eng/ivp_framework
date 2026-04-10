package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProductIdentifierSnowflake implements PicklistFromSnowflake {
    STUDY_PRODUCT("PRODUCT_IDENTIFIER.SP"),
    NON_STUDY_PRODUCT("PRODUCT_IDENTIFIER.NSP");
    private String code;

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
        return VwRefPicklistValueQueries.getValueByCode(code).getRecordId();
    }
}
