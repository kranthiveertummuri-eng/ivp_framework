package data.picklists;

public enum ActivityIndicator {
    N("N"),
    Y("Y");

    private final String text;

    ActivityIndicator(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
