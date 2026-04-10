package data.picklists;

public enum BusinessUnit {

    BU_US_GBL("US Global BU", "BU_US_GBL"),
    JP_GBL_BU("JP Global BU", "JP_GBL_BU"),
    BU_NS_CASES("Non Serious Cases BU", "BU_NS_CASES"),
    BU_EU_GBL("EU Global BU", "BU_EU_GBL"),
    BU_ONCOLOGY("Oncology BU", "BU_ONCOLOGY"),
    BU_SAFETY_REVIEW("Safety Review BU", "BU_SAFETY_REVIEW");


    private final String code;
    private final String name;

    BusinessUnit(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
