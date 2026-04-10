package data.picklists;

public enum Listedness {
    SELECT_AN_OPTION("Select an Option"),
    LISTED("Listed"),
    UNLISTED("Unlisted"),
    UNASSESSED("Unassessed");

    private final String item;

    Listedness(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}
