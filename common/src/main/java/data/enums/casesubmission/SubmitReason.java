package data.enums.casesubmission;

public enum SubmitReason {
    NO_COMPANY_PRODUCT("No Company Product administered"),
    REASON_2("Processing Delay"),
    ON_TIME_REPORT("On-time Report"),
    MANUALY_SCHEDULED_ABSENCE("Manually scheduled due to absence of Reporting Rule"),
    MANUALY_SCHEDULED_ERROR("Manually scheduled due to error in Reporting Rule");

    private final String reason;

    SubmitReason(String reason) {
        this.reason = reason;
    }

    public String getReason(){
        return reason;
    }
}
