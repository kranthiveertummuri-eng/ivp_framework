package data.picklists;

public enum AgeUnit {
    YEARS("Years");

    public String getText() {
        return text;
    }

    private final String text;

    AgeUnit(String text) {
        this.text = text;
    }
}
