package data.enums.caseintake;

public enum MarketedDevice {

    WONDER_DEVICE_WORLDWIDE("Wonder Device Worldwide"),
    WONDER_DEVICE("Wonder Device"),
    WONDER_DEV_FR_COMBO("Wonder Dev FR Combo"),
    ALCOHOL_PAD("Alcohol Pad"),
    WONDER_FLOSSER_US("Wonder Flosser US"),
    WONDER_FLOSSER_UK("Wonder Flosser UK"),
    WONDER_FLOSSER("Wonder Flosser"),
    PREFILLED_SYRINGE("Prefilled Syringe"),
    SOLOSTAR_300("Solostar 300"),
    PLS_DEVICE_UPDATE("PLS Device Update");
    private final String item;

    MarketedDevice(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}
