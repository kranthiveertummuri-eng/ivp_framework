package data.enums.casesubmission;

public enum AcknowledgmentCode {
    ACK_MDN_AWAITED_CODE("03"),
    POSITIVE_ACK_CODE("01"),
    NEGATIVE_ACK_CODE("02");

    private final String acknowledgmentCode;

    AcknowledgmentCode(String acknowledgmentCode) {
        this.acknowledgmentCode = acknowledgmentCode;
    }

    public String getCode() {
        return acknowledgmentCode;
    }
}
