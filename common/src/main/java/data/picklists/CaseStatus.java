package data.picklists;

public enum CaseStatus {

    DATA_ENTRY("DATA_ENTRY"),
    REVIEW("REVIEW"),
    SUBMISSION("SUBMISSION"),
    FINALIZATION("FINALIZATION"),
    CASE_CLOSED("CASE_CLOSED"),
    CLOSED("CLOSED");

    public String getText() {
        return text;
    }

    private final String text;

    CaseStatus(String text) {
        this.text = text;
    }
}
