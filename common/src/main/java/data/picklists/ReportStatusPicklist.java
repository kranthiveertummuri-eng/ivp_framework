package data.picklists;

public enum ReportStatusPicklist {
    SCHEDULED("Scheduled", "SCHEDULED"),
    IN_PROGRESS("In Progress","IN_PROGRESS"),
    VALID_ERROR("Validation Error","VALID_ERROR"),
    GENERATION_ERROR("Generation Error","GENERATION_ERROR"),
    READY_FOR_REVIEW("Ready for Review","READY_FOR_REVIEW"),
    READY_FOR_SUBMISSION("Ready for Submission","READY_FOR_SUBMISSION"),
    REJECTED("Rejected","REJECTED"),
    NO_SUBMIT("No Submission Required","NO_SUBMIT"),
    TRANSMITTED("Transmitted","TRANSMITTED"),
    ACK_AWAITED("ACK Awaited","ACK_AWAITED"),
    NEGATIVE_ACK("NACK Received","NEGATIVE_ACK"),
    SUBMITTED("Submitted","SUBMITTED"),
    TRANSMISSION_ERROR("Transmission Error","TRANSMISSION_ERROR"),
    TRANSMISSION_IN_PROGRESS("Transmission in Progress","TRANSMISSION_IN_PROGRESS"),
    TRANSMITTED_MDN_RECEIVED("MDN Received","TRANSMITTED_MDN_RECEIVED"),
    MDN_ERROR("MDN Error","MDN_ERROR"),
    ACK_ERROR("ACK Error", "ACK_ERROR");

    public String getText() {
        return text;
    }

    private final String text;
    private final String name;

    ReportStatusPicklist(String text, String name) {
        this.text = text;
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
