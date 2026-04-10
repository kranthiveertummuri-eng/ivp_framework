package data.picklists;

public enum ReportTypePicklist {
    EXPEDITED("Expedited", "EXPEDITED"),
    NON_EXPEDITED("Non-Expedited", "NON_EXPEDITED");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;

    ReportTypePicklist(String text, String name) {
        this.text = text;
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
