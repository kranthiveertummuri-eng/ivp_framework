package data.picklists;

public enum MilitaryFlag{

    YES("Yes"),
    NO("No");

    final String value;

    MilitaryFlag(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
