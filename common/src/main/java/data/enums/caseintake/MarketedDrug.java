package data.enums.caseintake;

public enum MarketedDrug {
    WONDER_DRUG("Wonder Drug"),
    WONDER_DRUG_US("Wonder Drug US"),
    WONDER_DRUG_US_WITH_DASH("Wonder Drug - US"),
    WONDER_DRUG_US_COMBO("Wonder Drug US Combo"),
    WONDER_DEVICE_WORLDWIDE("Wonder Device Worldwide");
    private final String item;

    MarketedDrug(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}