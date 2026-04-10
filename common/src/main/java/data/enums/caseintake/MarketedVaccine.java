package data.enums.caseintake;

public enum MarketedVaccine {

    WONDER_VACC_JP_COMBO("Wonder Vacc JP Combo");
    private final String item;

    MarketedVaccine(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}