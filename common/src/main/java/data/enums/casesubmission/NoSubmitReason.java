package data.enums.casesubmission;

public enum  NoSubmitReason {

    REASON_1("Reason 1"),
    REASON_2("Reason 2"),
    NOT_APPLICABLE("Not Applicable"),
    DUPLICATE_REPORT("Duplicate Report"),
    OTHER("Other"),
    REASON_3("Reason 3");

    private final String reason;

    NoSubmitReason(String reason) {
        this.reason = reason;
    }

    public String getReason(){
        return reason;
    }
}
