package data.picklists;

public enum EPAListednessDataSheet {
    WONDER_DRUG_CORE("Wonder Drug Core"),
    WONDER_DRUG_INVESTIGATIVE("Wonder Drug Investigative"),
    WONDER_DRUG_MARKETED("Wonder Drug Marketed"),
    WONDER_DRUG_LOCAL_DATASHEET_FRANCE("Wonder Drug Local Datasheet - France"),
    WONDER_DRUG_LOCAL_DATASHEET_CANADIAN_MONOGRAPH("Wonder Drug Local Datasheet - Canadian Monograph"),
    WONDER_DRUG_LOCAL_DATASHEET_SPAIN("Wonder Drug Local Datasheet - Spain");

    private final String item;

    EPAListednessDataSheet(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}
