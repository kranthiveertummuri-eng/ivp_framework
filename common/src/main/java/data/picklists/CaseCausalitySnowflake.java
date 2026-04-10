package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum CaseCausalitySnowflake implements PicklistFromSnowflake {
    PROBABLY_LIKELY("CAUSALITY.7"),
    RELATED("CAUSALITY.3"),
    NA("CAUSALITY.2"),
    CERTAIN("CAUSALITY.6"),
    UNLIKELY("CAUSALITY.9"),
    POSSIBLE("CAUSALITY.8"),
    UNKNOWN("CAUSALITY.1"),
    NOT_CLEARLY_ATTRIBUTABLE("CAUSALITY.11"),
    EXCLUDED("CAUSALITY.12"),

    UNASSESSABLE_UNCLASSIFIABLE("CAUSALITY.5"),
    CONDITIONAL_UNCLASSIFIED("CAUSALITY.10"),
    NOT_RELATED("CAUSALITY.4"),
    NO("CAUSALITY.CUST-002"),
    YES("CAUSALITY.CUST-001");
    String code;

    CaseCausalitySnowflake(String code) {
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
    @Override
    public String getValueKey() {
        return VwRefPicklistValueQueries.getValueByCode(code).getValueKey();
    }

}