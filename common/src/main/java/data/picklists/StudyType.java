package data.picklists;

public enum StudyType {
    PATIENT_SUPPORT_PROGRAM("Patient Support Program");

    public String getText() {
        return text;
    }

    private final String text;

    StudyType(String text) {
        this.text = text;
    }
}
