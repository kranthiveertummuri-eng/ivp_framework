package data.picklists;

public enum SchedulingMethodPicklist {
    MANUAL("Manual", "MANUAL"),
    REP_RULE("Reporting Rule", "REP_RULE");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;

    SchedulingMethodPicklist(String text, String name) {
        this.text = text;
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
