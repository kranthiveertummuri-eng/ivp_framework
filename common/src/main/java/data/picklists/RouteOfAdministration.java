package data.picklists;

public enum RouteOfAdministration {

    CUTANEOUS("Cutaneous"),
    OTHER("Other");

    public String getText() {
        return text;
    }

    private final String text;

    RouteOfAdministration(String text) {
        this.text = text;
    }
}
