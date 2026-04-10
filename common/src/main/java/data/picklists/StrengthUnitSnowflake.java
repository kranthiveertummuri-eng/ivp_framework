package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

import java.util.Arrays;
import java.util.List;

public enum StrengthUnitSnowflake implements PicklistFromSnowflake {

    MG("STRENGTH_UNIT.16"),
    IU("STRENGTH_UNIT.7"),
    KIU("STRENGTH_UNIT.8");
    String code;

    StrengthUnitSnowflake(String code) {
        this.code = code;
    }

    public static StrengthUnitSnowflake getByValueKey(String valueKey) {
        return Arrays.stream(values()).filter(el -> el.code.contains(valueKey)).findFirst().get();
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    public static List<String> getAllValues() {
        return VwRefPicklistValueQueries.getAllLabelsByCodePrefix("STRENGTH_UNIT.");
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