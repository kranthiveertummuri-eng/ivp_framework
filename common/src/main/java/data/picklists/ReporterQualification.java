package data.picklists;

public enum ReporterQualification {
    NURSE("Nurse");

    public String getText() {
        return text;
    }

    private final String text;

    ReporterQualification(String text) {
        this.text = text;
    }
}
