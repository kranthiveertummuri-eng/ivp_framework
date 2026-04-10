package data.picklists;

public enum YesNoUnknownNotApplicable {
    YES("Yes", "Y"),
    NO("No", "N"),
    UNKNOWN("Unknown", "U"),
    NOT_APPLICABLE("Not Applicable", "NA");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;

    YesNoUnknownNotApplicable(String text, String name) {
        this.text = text;
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
