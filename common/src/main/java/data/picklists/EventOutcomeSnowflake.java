package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

import java.util.Arrays;

public enum EventOutcomeSnowflake implements PicklistFromSnowflake {


    FATAL(getCodePrefix() + "1"),
    RECOVERED_RESOLVED(getCodePrefix() + "2"),
    NOT_RECOVERED_NOT_RESOLVED_ONGOING(getCodePrefix() + "3"),
    STABILIZED(getCodePrefix() + "4"),
    RECOVERING_RESOLVING(getCodePrefix() + "5"),
    UNKNOWN(getCodePrefix() + "6"),
    RECOVERED_RESOLVED_WITH_SEQUELAE(getCodePrefix() + "7"),
    NOT_APPLICABLE(getCodePrefix() + "8"),
    NOT_REPORTED(getCodePrefix() + "9");

    final String code;
    private static String getCodePrefix() {
        return "EVENT_OUTCOME.";
    }

    EventOutcomeSnowflake(String code) {
        this.code = code;
    }

    public static EventOutcomeSnowflake getByLabel(String label) {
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
