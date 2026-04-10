package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

import java.util.Arrays;

public enum GenderIdentificationSnowflake implements PicklistFromSnowflake {


    CISGENDER_MAN_BOY(getCodePrefix() + "1"),
    CISGENDER_WOMAN_GIRL(getCodePrefix() + "2"),
    TRANSGENDER_MAN_TRANS_MAN_FEMALE_TO_MALE(getCodePrefix() + "3"),
    TRANSGENDER_WOMAN_TRANS_WOMAN_MALE_TO_FEMALE(getCodePrefix() + "4"),
    OTHER_GENDER_CATEGORY_PLEASE_SPECIFY(getCodePrefix() + "5"),
    DECLINE_TO_ANSWER(getCodePrefix() + "6");

    final String code;
    private static String getCodePrefix() {
        return "GENDER_IDENTIFICATION.";
    }

    GenderIdentificationSnowflake(String code) {
        this.code = code;
    }

    public static GenderIdentificationSnowflake getByLabel(String label) {
        String code = VwRefPicklistValueQueries.getCodeByLabelAndCodePrefix(label, getCodePrefix());
        return Arrays.stream(values()).filter(el -> el.code.equals(code)).findFirst().get();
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
    @Override
    public String getValueKey() {
        return VwRefPicklistValueQueries.getValueByCode(code).getValueKey();
    }
}
