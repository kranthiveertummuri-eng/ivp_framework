package data.enums.casesubmission;

public enum Status {
    MANUALLY_SUBMITTED("Manually Submitted"),
    NO_SUBMIT("No Submit"),
    NO_SUBMISSION_REQUIRED("No Submission Required"),
    SUBMITTED("Submitted"),
    SCHEDULER("Scheduled"),
    GENERATION_ERROR("Generation Error"),
    VALIDATION_ERROR("Validation Error"),
    SUBMISSION_ERROR("Submission Error"),
    GENERATION_IN_PROGRESS("In Progress"),
    GENERATED("Generated"),
    IN_PROGRESS("In Progress"),
    APPROVED("Approved"),
    MDN_ERROR("MDN Error"),
    TRANSMITTED("Transmitted"),
    TRANSMISSION_IN_PROGRESS("Transmission in Progress"),
    REJECTED("Rejected"),
    COMPLETE("Complete"),
    ACK_RECEIVED("ACK Received"),
    NACK_RECEIVED("NACK Received"),
    NO_MDN_RECEIVED("No MDN Received"),
    MDN_RECEIVED("MDN Received"),
    ACK_AWAITED("ACK Awaited"),
    ACK_ERROR("ACK Error"),
    NEGATIVE_ACK("Negative ACK"),
    POSITIVE_ACK("Positive ACK"),
    TRANSMISSION_ERROR("Transmission Error"),
    READY_FOR_REVIEW("Ready for Review"),
    READY_FOR_SUBMISSION("Ready for Submission"),
    REVIEWED("Reviewed"),
    EMPTY_STATUS("");

    private final String status;

    Status(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}