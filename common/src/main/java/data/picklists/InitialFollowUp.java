package data.picklists;

public enum InitialFollowUp {
    INITIAL("Initial", "I", "0"),
    FOLLOW_UP("Follow Up", "F", "1"),
    EMPTY_STRING("", "", "");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;
    private final String number;

    InitialFollowUp(String text, String name, String number) {
        this.text = text;
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }
}
