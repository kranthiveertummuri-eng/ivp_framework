package data.enums.casesubmission;

public enum AcknowledgmentStatus {
    EMPTY(""),
    ACK_MDN_AWAITED("ACK/MDN Awaited"),
    POSITIVE_ACK("Positive ACK"),
    NEGATIVE_ACK("Negative ACK");


    private final String acknowledgmentStatus;

    AcknowledgmentStatus(String acknowledgmentStatus) {
        this.acknowledgmentStatus = acknowledgmentStatus;
    }

    public String getStatus() {
        return acknowledgmentStatus;
    }
}
