package data.picklists;

public enum IntakeJustificationType {
    MARK_VALID("VALID_JUSTIFICATION");
    private final String justificationType;

    IntakeJustificationType(String justificationType) {
        this.justificationType = justificationType;
    }

    public String getValue() {
        return justificationType;
    }
}
