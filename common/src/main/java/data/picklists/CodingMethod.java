package data.picklists;

public enum CodingMethod {
    MANUAL("MANUAL");

    public String getText() {
        return text;
    }

    private final String text;

    CodingMethod(String text) {
        this.text = text;
    }
}
