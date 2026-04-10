package data.picklists;

public enum Gender {
    MALE("Male"),
    FEMALE("Female");

    public String getText() {
        return text;
    }

    private final String text;

    Gender(String text) {
        this.text = text;
    }
}
