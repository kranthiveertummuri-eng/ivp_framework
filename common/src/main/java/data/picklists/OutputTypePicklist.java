package data.picklists;

public enum OutputTypePicklist {
    DRAFT("DRAFT", "DRAFT"),
    FINAL("FINAL", "FINAL");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;

    OutputTypePicklist(String text, String name) {
        this.text = text;
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
